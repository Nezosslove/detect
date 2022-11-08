package com.gdctjt.backstage.sys.bs.role;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.sys.bs.permission.IPermissionService;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.PermitDetail;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 角色service
 * 
 * @author chenguang
 * @date 2019-06-25 14:25:43
 */
@Service
public class RoleService extends BaseService<Role> implements IRoleService
{

	@Autowired
	private RoleRepository roleRepository;
	@Autowired
	private SecurityResourceInit securityResourceInit;
	@Lazy
	@Autowired
	private IPermissionService permissionService;
	@Autowired
	private IUserRoleService userRoleService;

	@Override
	public Map<String, Object> getTree() throws Exception
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("list", roleRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES));
		return map;
	}

	@Override
	public Boolean validateName(String name, String id)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{ // 新增
			count = roleRepository.countByNameAndDelFlag(name, Constant.operate.YES);
		}
		else
		{ // 更新
			count = roleRepository.countByNameAndIdNotAndDelFlag(name, id, Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public Boolean validateCode(String code, String id)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{ // 新增
			count = roleRepository.countByCodeAndDelFlag(code, Constant.operate.YES);
		}
		else
		{ // 更新
			count = roleRepository.countByCodeAndIdNotAndDelFlag(code, id, Constant.operate.YES);
		}
		return count == 0;
	}

	@Transactional
	@Override
	public void removeById(List<String> roleIds)
	{
		for(String roleId : roleIds)
		{
			securityResourceInit.removeRolePermit(roleId);
		}
		roleRepository.removeByIdIn(roleIds);
	}

	@Override
	public int countByDeptIdIn(Set<String> allDeptIds)
	{
		// return roleRepository.countByDelFlagAndDeptIdIn(Constant.YES,allDeptIds);
		return 1;
	}

	@Override
	public List<Role> listRole()
	{
		return roleRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
	}

	@Override
	public List<Role> getAllRoleByNameAsc()
	{
		return roleRepository.findByDelFlagOrderByNameAsc(Constant.operate.YES);
	}

	@Override
	public Page<Role> listJson(String search, String name, String createBy, String sort, String direction, Pageable pageable)
	{
		//生成SQL（因要支持中文排序故使用此方法）
		List<String> sqls = generateSQL(search, name, createBy, sort, direction);
		//执行SQL获取结果
		Page<Object[]> objects = executeSqlForPage(sqls.get(0), sqls.get(1), pageable);
		//转为相应实体
		List<Role> resultList = convertToRole(objects.getContent());
		return new PageImpl<>(resultList, pageable, objects.getTotalElements());
	}

	//生成模糊搜索条件
	private String generateFuzzySearchCondition(String search) {
		StringBuilder condition = new StringBuilder();
		if (Util.blank.isNotBlank(search))
		{
			String[] arr = search.split(" ");
			//拼接模糊搜索条件
			for (String str : arr) {
				//角色名称
				condition.append(" `name` LIKE '%");
				condition.append(str);
				condition.append("%' OR ");
				//创建人名称
				condition.append(" create_by LIKE '%");
				condition.append(str);
				condition.append("%' OR ");
			}
		}
		String tmp = condition.toString();
		String result = tmp.length() > 0 ? tmp.substring(0, tmp.length() - 3) : tmp;
		return result;
	}

	//生成高级搜索条件
	private String generateAdvancedSearchCondition(String name, String createBy)
	{
		StringBuilder stringBuilder = new StringBuilder();
		if (Util.blank.isNotBlank(name))
		{
			stringBuilder.append("`name` LIKE '%");
			stringBuilder.append(name.trim());
			stringBuilder.append("%' AND ");
		}
		if (Util.blank.isNotBlank(createBy))
		{
			stringBuilder.append("create_by LIKE '%");
			stringBuilder.append(createBy.trim());
			stringBuilder.append("%' AND ");
		}
		String tmp = stringBuilder.toString();
		String result = tmp.length() > 0 ? tmp.substring(0, tmp.length() - 4) : tmp;
		return result;
	}

	//生成排序条件
	private String generateSortCondition(String sort, String direction)
	{
		StringBuilder condition = new StringBuilder();
		condition.append(" ORDER BY ");
		if(Util.blank.isBlank(sort))
		{
			condition.append("create_date DESC ");
		}
		else
		{
			if("name".equals(sort))
			{
				condition.append("CONVERT(`name` USING GBK)");
			}
			else
			{
				//驼峰转下划线
				String sortStr = Util.str.toUnderlineCase(sort);
				condition.append(sortStr);
			}
			condition.append(" ");
			condition.append(direction);
		}
		return condition.toString();
	}

	//生成SQL
	private List<String> generateSQL(String search, String name, String createBy, String sort, String direction)
	{
		//生成SQL过程：SELECT/SELECT COUNT(*) + FROM表名 + 模糊搜索条件 + 高级搜索条件 + 排序条件
		StringBuilder condition = new StringBuilder(" FROM ct_sys_role WHERE ");
		//模糊搜索条件
		String fuzzySearchCondition = generateFuzzySearchCondition(search);
		condition.append(fuzzySearchCondition);
		if(fuzzySearchCondition.length() > 0)
		{
			condition.append(" AND ");
		}
		//高级搜索条件
		String advancedSearchCondition = generateAdvancedSearchCondition(name, createBy);
		condition.append(advancedSearchCondition);
		if(advancedSearchCondition.length() > 0)
		{
			condition.append(" AND ");
		}
		condition.append(" del_flag = '1' ");
		//排序条件
		String sortCondition = generateSortCondition(sort, direction);
		//结果查询sql
		String querySql = "SELECT *" + condition.toString() + sortCondition;
		//总数查询sql
		String countSql = "SELECT COUNT(*) " + condition.toString();
		List<String> result = new ArrayList<>();
		result.add(querySql);
		result.add(countSql);
		return result;
	}

	//转为实体
	List<Role> convertToRole(List<Object[]> list)
	{
		List<Role> resultList = new ArrayList<>();
		String format = "yyyy-MM-dd HH:mm:ss";
		for(Object[] objects : list)
		{
			Role role = new Role();
			//Id
			role.setId(objects[0].toString());
			//创建时间
			role.setCreateDate(DateTime.of(objects[1].toString(), format));
			//删除标识
			role.setDelFlag(objects[2].toString());
			//更新时间
			role.setUpdateDate(DateTime.of(objects[3].toString(), format));
			//排序字段
			if(Util.blank.isNotBlank(objects[4]))
			{
				role.setSortOrder(Long.parseLong(objects[4].toString()));
			}
			//编码
			if(Util.blank.isNotBlank(objects[5]))
			{
				role.setCode(objects[5].toString());
			}
			//名称
			if(Util.blank.isNotBlank(objects[6]))
			{
				role.setName(objects[6].toString());
			}
			//描述
			if(Util.blank.isNotBlank(objects[7]))
			{
				role.setDescription(objects[7].toString());
			}
			//创建人
			if(Util.blank.isNotBlank(objects[8]))
			{
				role.setCreateBy(objects[8].toString());
			}
			//更新人
			if(Util.blank.isNotBlank(objects[9]))
			{
				role.setUpdateBy(objects[9].toString());
			}
			resultList.add(role);
		}
		return resultList;
	}

	@Override
	public List<Role> findByRoleIds(List<String> roleIdList)
	{
		return this.roleRepository.findByIdInAndDelFlag(roleIdList, Constant.operate.YES);
	}

	@Override
	public Map<String, String> getRoleIdAndNameMap(List<String> roleIdList)
	{
		List<Role> roleList = roleRepository.findByIdInAndDelFlag(roleIdList, Constant.operate.YES);
		Map<String, String> map = roleList.stream().filter(r -> Util.blank.isNotBlank(r.getName())).collect(Collectors.toMap(Role::getId, Role::getName));
		return map;
	}

	@Override
	public List<Role> getSearchData(String search, String condition, String extraCondition, String extraConditionDateName, String orderBy, List<String> columnName)
	{
		return this.fuzzyQuerySearch(search, condition, extraCondition, extraConditionDateName, orderBy, columnName);
	}

	@Override
	public Role save(Role role)
	{
		List<PermitDetail> permitDetails = role.getPermitDetailList();
		String userIds = role.getUserIds();
		Role save = this.saveOrUpdate(role);
		//移除redis中的角色权限数据
		this.securityResourceInit.removeRolePermit(role.getId());
		if (Util.blank.isNotBlank(permitDetails))
		{
			// 保存新角色权限
			permissionService.save(role.getId(), permitDetails);
		}
		if (StrUtil.isNotBlank(userIds))
		{
			List<String> userIdList = StrUtil.split(userIds, StrUtil.COMMA);
			//删除角色用户
			this.userRoleService.removeByRoleId(save.getId());
			UserRole userRole;
			List<UserRole> userRoles = new ArrayList<>();
			for (String userId : userIdList)
			{
				userRole = new UserRole();
				userRole.setUserId(userId);
				userRole.setRoleId(save.getId());
				userRoles.add(userRole);
				// 删除redis中的用户角色
				this.securityResourceInit.removeRoleUser(userId);
			}
			// 保存用户角色信息
			this.userRoleService.saveList(userRoles);
			Map<String, List<String>> map = this.userRoleService.getUserIdRoleIdsMap(userIdList);
			for (Map.Entry<String, List<String>> entry : map.entrySet()) {
				List<Object> roleIds = entry.getValue().stream().map(String::trim).collect(Collectors.toList());
				// 保存用户角色到redis
				this.securityResourceInit.addRoleUser(entry.getKey(), roleIds);
			}
		}
		else
		{
			// 角色用户ids
			List<String> userIdList = this.userRoleService.findByRoleId(save.getId()).stream().map(UserRole::getUserId).collect(Collectors.toList());
			if(CollectionUtil.isNotEmpty(userIdList))
			{
				// 删除角色用户
				this.userRoleService.removeByRoleId(save.getId());
				for (String userId : userIdList)
				{
					// 删除redis中的用户角色
					this.securityResourceInit.removeRoleUser(userId);
				}
				// 重新获取用户角色
				Map<String, List<String>> map = this.userRoleService.getUserIdRoleIdsMap(userIdList);
				for (Map.Entry<String, List<String>> entry : map.entrySet()) {
					List<Object> roleIds = entry.getValue().stream().map(String::trim).collect(Collectors.toList());
					// 保存用户角色到redis
					this.securityResourceInit.addRoleUser(entry.getKey(), roleIds);
				}
			}
		}
		return role;
	}
}
