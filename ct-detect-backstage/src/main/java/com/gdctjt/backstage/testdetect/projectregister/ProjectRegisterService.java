package com.gdctjt.backstage.testdetect.projectregister;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.projectregisterdept.IProjectRegisterDeptService;
import com.gdctjt.backstage.testdetect.projectregisterdept.ProjectRegisterDept;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * app项目登记接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ProjectRegisterService extends BackService<ProjectRegister> implements IProjectRegisterService
{

	private final ProjectRegisterRepository projectRegisterRepository;
	private final IProjectRegisterDeptService taskRegisterDeptService;
	private final IDeptService deptService;
	private final IDeptAuthorityService deptAuthorityService;

	@Override
	public Page<ProjectRegister> listJson(String search, String projectName, String trustDept, String searchDeptIds,
										  String trustDateStart, String trustDateEnd, String createBy, List<String> rangDeptIdList, Pageable pageable)
	{
		//生成查询条件
		String condition = generateCondition(projectName, trustDept, searchDeptIds, trustDateStart, trustDateEnd, createBy, rangDeptIdList);
		Page<ProjectRegister> page = fuzzySearch(search, pageable, condition, null, null);
		//处理分页数据
		processPage(page.getContent());
		return page;
	}

	@Override
	public Page<ProjectRegister> listProjectRegister(String search, List<String> rangDeptIdList, Pageable pageable) {

		StringBuilder condition = new StringBuilder();
		String projectRegisterIdStr = getProjectRegisterIdStrByDeptIds(rangDeptIdList);
		//查询条件：用户所能看到的部门的任务登记Id
		condition.append("id IN ").append(projectRegisterIdStr).append(" and ");

		Page<ProjectRegister> page = fuzzySearch(search, pageable, condition.toString(), null, null);
		return page;
	}

	//处理分页数据
	void processPage(List<ProjectRegister> projectRegisterList)
	{
		//获取分页数据中的任务登记Id列表
		List<String> taskRegisterIdList = projectRegisterList.stream().map(ProjectRegister::getId).collect(Collectors.toList());
		//获取任务登记Id和对应任务登记所属机构的Map
		Map<String, List<ProjectRegisterDept>> map = taskRegisterDeptService.getProjectRegisterIdEntityList(taskRegisterIdList);
		//处理每条数据填充上所属结构Ids和名称
		for(ProjectRegister projectRegister : projectRegisterList)
		{
			if(Util.blank.isNotBlank(map.get(projectRegister.getId())))
			{
				List<ProjectRegisterDept> projectRegisterDeptList = map.get(projectRegister.getId());
				String deptIds = projectRegisterDeptList.stream().map(ProjectRegisterDept::getDeptId).collect(Collectors.joining(Util.str.COMMA));
				String deptNames = projectRegisterDeptList.stream().map(ProjectRegisterDept::getDeptName).collect(Collectors.joining(Util.str.COMMA));
				projectRegister.setDeptIds(deptIds);
				projectRegister.setDeptNames(deptNames);
			}
		}
	}

	//生成查询条件
	private String generateCondition(String projectName, String trustDept, String searchDeptIds,
									 String trustDateStart, String trustDateEnd, String createBy, List<String> rangDeptIdList)
	{
		StringBuilder condition = new StringBuilder();
		//查询条件：用户所能看到的部门的任务登记Id
		String taskRegisterIdStr = getProjectRegisterIdStrByDeptIds(rangDeptIdList);
		condition.append("id in ").append(taskRegisterIdStr).append(" and ");
		//查询条件：工程名称
		if (Util.blank.isNotBlank(projectName))
		{
			condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
		}
		//查询条件：委托单位
		if (Util.blank.isNotBlank(trustDept))
		{
			condition.append("trustDept like '%").append(trustDept.trim()).append("%' and ");
		}
		//查询条件：委托日期-开始
		if (Util.blank.isNotBlank(trustDateStart))
		{
			condition.append("trustDate >= '").append(trustDateStart + " 00:00:00").append("' and ");
		}
		//查询条件：委托日期-结束
		if (Util.blank.isNotBlank(trustDateEnd))
		{
			condition.append("trustDate <= '").append(trustDateEnd+ " 23:59:59").append("' and ");
		}
		//查询条件：所属机构（会与用户能看到的部门的任务登记取交集）
		if (Util.blank.isNotBlank(searchDeptIds))
		{
			List<String> searchDeptIdList = Arrays.asList(searchDeptIds.split(Util.str.COMMA));
			//获取高级搜索所属机构Id对应的任务登记Id
			List<String> searchTaskRegisterIdList = taskRegisterDeptService.findByDeptIdIn(searchDeptIdList);
			String searchTaskRegisterIdStr = listConvertToString(searchTaskRegisterIdList);
			//高级搜索所属机构对应的任务登记Id
			condition.append("id IN ").append(searchTaskRegisterIdStr).append(" and ");
		}
		//查询条件：创建人
		if (Util.blank.isNotBlank(createBy))
		{
			condition.append("createBy like '%").append(createBy.trim()).append("%' and ");
		}
		return condition.toString();
	}

	@Override
	public String getProjectRegisterIdStrByDeptIds(List<String> deptIds) {
		//获取用户可以查看的（下属）机构Id
		List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(deptIds);
		//加入本身的所在机构Id
		rangDeptIdOriginList.addAll(deptIds);
		//去重
		List<String> rangDeptIdProcessedList = rangDeptIdOriginList.stream().distinct().collect(Collectors.toList());
		//获取机构Id对应的任务登记Id
		List<String> taskRegisterIdList = taskRegisterDeptService.findByDeptIdIn(rangDeptIdProcessedList);
		return listConvertToString(taskRegisterIdList);
	}

	//集合平铺
	private String listConvertToString(List<String> list)
	{
		//每个字符串前后补”’“
		List<String> tmp = list.stream().map(s-> "'" + s + "'").collect(Collectors.toList());
		//把集合平铺前后补圆括号(如若为空返回空集合)
		String res = Util.blank.isNotBlank(tmp) ? tmp.stream().collect(Collectors.joining(",", "(", ")")) : "('')";
		return res;
	}

	@Override
	public Page<ProjectRegister> listJson(String projectName, String trustDept, String trustDate, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		//查询条件：工程名称
		if (StrUtil.isNotBlank(projectName))
		{
			condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
		}
		//查询条件：委托单位
		if (StrUtil.isNotBlank(trustDept))
		{
			condition.append("trustDept like '%").append(trustDept.trim()).append("%' and ");
		}
		//查询条件：委托日期
		if (ObjectUtil.isNotNull(trustDate))
		{
			condition.append("trustDate = '").append(trustDate).append("' and ");
		}
		return fuzzySearch("", pageable, condition.toString(), null, null);
	}

	@Override
	public List<ProjectRegister> findByIds(List<String> ids)
	{
		return projectRegisterRepository.findByIds(ids);
	}

	@Override
	@Transactional
	public void save(ProjectRegister projectRegister)
	{
		String deptIds = projectRegister.getDeptIds();
		projectRegister = saveOrUpdate(projectRegister);
		String taskRegisterId = projectRegister.getId();
		//先删除旧的任务登记所属机构信息
		taskRegisterDeptService.removeByProjectId(taskRegisterId);
		//所属机构Id不为空
		if(Util.blank.isNotBlank(deptIds))
		{
			//形成新的任务登记所属机构信息
			String[] deptIdArr = deptIds.split(Util.str.COMMA);
			List<ProjectRegisterDept> projectRegisterDeptList = new ArrayList<>();
			Map<String, String> deptIdNameMap = deptService.getDeptIdAndNameMap(Arrays.asList(deptIdArr));
			for(String deptId : deptIdArr)
			{
				ProjectRegisterDept projectRegisterDept = new ProjectRegisterDept();
				projectRegisterDept.setProjectId(taskRegisterId);
				projectRegisterDept.setDeptId(deptId);
				projectRegisterDept.setDeptName(deptIdNameMap.get(deptId));
				projectRegisterDeptList.add(projectRegisterDept);
			}
			taskRegisterDeptService.saveAll(projectRegisterDeptList);
		}
	}

	@Override
	public List<String> searchTrustDept(String trustDept)
	{
		String trustDeptStr = "%" + trustDept.trim() + "%";
		return projectRegisterRepository.searchTrustDept(trustDeptStr, Constant.operate.YES);
	}

	@Override
	@Transactional
	public void removeByTaskRegisterIds(String ids)
	{
		String[] idArr = ids.split(Util.str.COMMA);
		List<String> idList = Arrays.asList(idArr);
		//删除任务登记数据
		projectRegisterRepository.removeByIdIn(idList);
		//删除任务登记所属机构数据
		taskRegisterDeptService.removeByProjectRegisterIdIn(idList);
	}

	@Override
	public List<ProjectRegister> findAllByRangDeptIdList(List<String> rangDeptIdList)
	{
		//获取用户可以查看的（下属）机构Id
		List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(rangDeptIdList);
		//加入本身的所在机构Id
		rangDeptIdOriginList.addAll(rangDeptIdList);
		//去重
		List<String> rangDeptIdProcessedList = rangDeptIdOriginList.stream().distinct().collect(Collectors.toList());
		//获取机构Id对应的项目登记Id
		List<String> projectRegisterIdList = taskRegisterDeptService.findByDeptIdIn(rangDeptIdProcessedList);
		List<ProjectRegister> projectRegisterList = this.findByIds(projectRegisterIdList);
		return projectRegisterList;
	}

	@Override
	public String getNameById(String id) {
		return projectRegisterRepository.getNameById(id);
	}

	@Override
	public List<ProjectRegister> findByYear(String year)
	{
		String yearStart = year+"-01-01 00:00:00";
		String yearEnd = year+"-12-31 23:59:59";
		return this.projectRegisterRepository.findByTaskDateStartAndDelFlag(yearStart,yearEnd,Constant.operate.YES);
	}
}
