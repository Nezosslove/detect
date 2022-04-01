package com.gdctjt.backstage.sys.bs.dept;

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.user.UserRepository;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.sys.bs.userdept.UserDeptRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.TreeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 部门service
 * 
 * @author chenguang
 * @date 2021年7月2日下午2:11:55
 */
@Service
public class DeptService extends BaseService<Dept> implements IDeptService
{

	@Autowired
	private DeptRepository deptRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private UserDeptRepository userDeptRepository;

	@Override
	public Map<String, Object> getTree(String deptIds)
	{
		Set<String> checkedDeptIdSet = new HashSet<>();
		if (StrUtil.isNotBlank(deptIds))
		{
			List<String> deptIdList = Arrays.asList(deptIds.split(","));
			checkedDeptIdSet.addAll(deptIdList);
		}

		Map<String, Object> map = new HashMap<String, Object>();
		List<ZtreeEntity> ztreeList = new ArrayList<ZtreeEntity>();
		ZtreeEntity root = ZtreeEntity.getRoot("机构列表");
		root.setNocheck(true);
		List<Dept> list = deptRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
		for (Dept dept : list)
		{
			ZtreeEntity ztree = dept.toZtree();
			if (checkedDeptIdSet.contains(dept.getId()))
			{
				ztree.setChecked(true);
			}
			ztreeList.add(ztree);
		}
		ztreeList.add(root);
		map.put("list", TreeUtil.toTree(ztreeList));
		return map;
	}

	@Override
	public Boolean validateName(String name, String id)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{ // 新增
			count = deptRepository.countByNameAndDelFlag(name, Constant.operate.YES);
		}
		else
		{ // 更新
			count = deptRepository.countByNameAndIdNotAndDelFlag(name, id, Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public void removeById(String id)
	{
		deptRepository.removeById(Constant.operate.YES, id);
	}

	@Override
	public List<Dept> listDept()
	{
		return deptRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
	}

	@Override
	public List<String> findByParentId(String deptId)
	{
		return deptRepository.findByParentId(deptId, Constant.operate.YES);
	}

	@Override
	public Map<String, Object> getUserTree(String userIds)
	{
		// 1、获取部门树
		Set<String> checkedUserIdSet = new HashSet<>();
		if (StrUtil.isNotBlank(userIds))
		{
			List<String> deptIdList = Arrays.asList(userIds.split(","));
			checkedUserIdSet.addAll(deptIdList);
		}
		Map<String, Object> map = new HashMap<>();
		List<ZtreeEntity> ztreeList;
		List<Dept> list = deptRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
		Dept rootDept = list.stream().filter(Dept -> Constant.operate.ROOT.equals(Dept.getParentId()))
				.collect(Collectors.toList()).get(0);
		List<Dept> deptList = list.stream().filter(Dept -> !Constant.operate.ROOT.equals(Dept.getParentId()))
				.collect(Collectors.toList());
		ZtreeEntity root = rootDept.toZtree();
		root.setNocheck(true);
		ztreeList = deptList.stream().map(dept ->
		{
			ZtreeEntity ztree = dept.toZtree();
			ztree.setNocheck(true);
			return ztree;
		}).collect(Collectors.toList());
		ztreeList.add(root);
		// 2、获取部门关联的用户
		List<User> userList = userRepository.findByDelFlag(Constant.operate.YES);
		// 过滤掉超级管理员
		Map<String, User> userMap = userList.stream().collect(Collectors.toMap(User::getId, Function.identity()));
		List<String> idList = list.stream().map(Dept::getId).collect(Collectors.toList());
		List<UserDept> userDeptList = userDeptRepository.findUserDeptByDeptIdInAndDelFlag(idList, Constant.operate.YES);
		Map<String, List<UserDept>> userDeptMap = userDeptList.stream()
				.collect(Collectors.groupingBy(UserDept::getDeptId));
		List<ZtreeEntity> newZtList = new ArrayList<ZtreeEntity>();
		for (ZtreeEntity ztreeEntity : ztreeList)
		{
			if (userDeptMap.containsKey(ztreeEntity.getId()))
			{
				List<UserDept> userDepts = userDeptMap.get(ztreeEntity.getId());
				for (UserDept userDept : userDepts)
				{
					if (userMap.containsKey(userDept.getUserId()))
					{
						User user = userMap.get(userDept.getUserId());
						ZtreeEntity child = new ZtreeEntity();
						child.setId(user.getId());
						child.setParentId(ztreeEntity.getId());
						child.setParentIds(ztreeEntity.getParentIds() + StrUtil.COMMA + ztreeEntity.getId());
						child.setText(user.getUsername());
						child.setType("user");
						child.setNocheck(false);
						// 判断用户是否被选中
						if (checkedUserIdSet.contains(user.getId()))
						{
							child.setChecked(true);
						}
						newZtList.add(child);
					}
				}
			}
		}
		newZtList.addAll(ztreeList);
		map.put("list", TreeUtil.toTree(newZtList));
		return map;
	}

	@Override
	public Dept getDept(String id)
	{
		Dept dept = this.getOne(id);
		//获取上级部门
		Dept parent = this.getOne(dept.getParentId());
		String parentName = ObjectUtil.isNotNull(parent) ? parent.getName() : "";
		//设置上级部门名称
		dept.setParentName(parentName);
		return dept;
	}

	@Override
	public List<Dept> getSearchData(String search, String condition, String extraCondition, String extraConditionDateName, String orderBy, List<String> columnName)
	{
		return this.fuzzyQuerySearch(search, condition, extraCondition, extraConditionDateName, orderBy, columnName);
	}

	@Override
	public Map<String, String> getDeptIdAndNameMap(List<String> deptIdList)
	{
		List<Dept> deptList = deptRepository.findByIdInAndDelFlag(deptIdList, Constant.operate.YES);
		Map<String, String> map = deptList.stream().collect(Collectors.toMap(Dept::getId, Dept::getName));
		return map;
	}

	@Override
	public List<Dept> findByDeptIdIn(List<String> deptIdList)
	{
		List<Dept> deptList = deptRepository.findByIdInAndDelFlag(deptIdList, Constant.operate.YES);
		return deptList;
	}

}
