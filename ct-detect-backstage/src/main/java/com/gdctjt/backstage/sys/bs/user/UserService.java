package com.gdctjt.backstage.sys.bs.user;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户service
 * 
 * @author chenguang
 * @date 2019-06-25 14:37:58
 */
@Service
@Transactional
public class UserService extends BaseService<User> implements IUserService
{
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private IDeptService deptService;
	@Autowired
	private IUserDeptService userDeptService;
	@Autowired
	private IUserRoleService userRoleService;
	@Autowired
	private IRoleService roleService;
	@Autowired
	private SecurityResourceInit securityResourceInit;

	@Override
	public User findByLoginname(String userAccount)
	{
		return userRepository.findByLoginname(userAccount);
	}

	@Override
	public User findByPhone(String phone)
	{
		return userRepository.findByPhone(phone);
	}

	@Override
	public Page<User> listJson(String search, UserRequest userRequest, String sort, String direction, Pageable pageable)
	{
		//生成SQL(因存在多表数据查询故使用此方法)
		List<String> sqls = generateSQL(search, userRequest, sort, direction);
		//执行SQL获取结果
		Page<Object[]> objects = executeSqlForPage(sqls.get(0), sqls.get(1), pageable);
		//转为相应实体
		List<User> userList = convertToUser(objects.getContent());
		//拼接属性
		processList(userList);
		return new PageImpl<>(userList, pageable, objects.getTotalElements());
	}

	private void processList(List<User> list)
	{
		List<String> userIdList = list.stream().map(User::getId).collect(Collectors.toList());
		//获取用户-角色数据
		List<UserRole> userRoleList = userRoleService.findByUserIdIn(userIdList);
		//角色Id列表
		List<String> roleIdList = userRoleList.stream().map(UserRole::getRoleId).collect(Collectors.toList());
		//角色Id-名称Map
		Map<String, String> roleIdAndNameMap = roleService.getRoleIdAndNameMap(roleIdList);
		//用户-角色列表Map
		Map<String, List<UserRole>> userRoleListMap = userRoleList.stream().collect(Collectors.groupingBy(UserRole::getUserId));
		//用户-角色Id列表Map
		Map<String, List<String>> userIdRoleIdListMap = new HashMap<>();
		for(Map.Entry<String, List<UserRole>> entry : userRoleListMap.entrySet())
		{
			userIdRoleIdListMap.put(entry.getKey(), entry.getValue().stream().map(UserRole::getRoleId).collect(Collectors.toList()));
		}
		//获取用户-部门数据
		List<UserDept> userDeptList = userDeptService.findByUserIdIn(userIdList);
		//部门Id列表
		List<String> deptIdList = userDeptList.stream().map(UserDept::getDeptId).collect(Collectors.toList());
		//部门Id-名称Map
		Map<String, String> deptIdAndNameMap = deptService.getDeptIdAndNameMap(deptIdList);
		//用户-部门列表Map
		Map<String, List<UserDept>> userDeptListMap = userDeptList.stream().collect(Collectors.groupingBy(UserDept::getUserId));
		//用户-部门Id列表Map
		Map<String, List<String>> userIdDeptIdListMap = new HashMap<>();
		for(Map.Entry<String, List<UserDept>> entry : userDeptListMap.entrySet())
		{
			userIdDeptIdListMap.put(entry.getKey(), entry.getValue().stream().map(UserDept::getDeptId).collect(Collectors.toList()));
		}
		//循环处理每一个用户，拼接上相应的角色名和部门名
		for(User user : list)
		{
			//设置用户角色名
			List<String> roleIds = userIdRoleIdListMap.get(user.getId());
			if(Util.blank.isNotBlank(roleIds))
			{
				List<String> roleNames = new ArrayList<>();
				for(String roleId : roleIds)
				{
					if(Util.blank.isNotBlank(roleIdAndNameMap.get(roleId)))
					{
						roleNames.add(roleIdAndNameMap.get(roleId));
					}
				}
				user.setRoleNames(roleNames.stream().collect(Collectors.joining(",")));
			}
			//设置用户部门名
			List<String> deptIds = userIdDeptIdListMap.get(user.getId());
			if(Util.blank.isNotBlank(deptIds))
			{
				List<String> deptNames = new ArrayList<>();
				for(String deptId : deptIds)
				{
					if(Util.blank.isNotBlank(deptIdAndNameMap.get(deptId)))
					{
						deptNames.add(deptIdAndNameMap.get(deptId));
					}
				}
				user.setDeptNames(deptNames.stream().collect(Collectors.joining(",")));
			}
		}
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

	//生成模糊搜索条件
	private String generateFuzzySearchCondition(String search)
	{
		String finalResult = "";
		if(Util.blank.isNotBlank(search))
		{
			StringBuilder userCondition = new StringBuilder();
			StringBuilder deptCondition = new StringBuilder();
			StringBuilder roleCondition = new StringBuilder();
			String[] arr = search.split(" ");
			//拼接模糊搜索条件
			for(String str : arr)
			{
				//姓名
				userCondition.append(" username LIKE '%");
				userCondition.append(str);
				userCondition.append("%' OR ");
				//员工号
				userCondition.append(" employee_number LIKE '%");
				userCondition.append(str);
				userCondition.append("%' OR ");
				//账号
				userCondition.append(" loginname LIKE '%");
				userCondition.append(str);
				userCondition.append("%' OR ");
				//手机号
				userCondition.append(" phone LIKE '%");
				userCondition.append(str);
				userCondition.append("%' OR ");
				//状态
				userCondition.append(" `status` LIKE '%");
				userCondition.append(str);
				userCondition.append("%' OR ");
			}
			//角色、部门模糊搜索字段：名称
			List<String> columnName = new ArrayList<>();
			columnName.add("name");
			//获取部门模糊搜索得出数据
			List<Dept> deptList = deptService.getSearchData(search, "", "", null, null, columnName);
			//获取角色模糊搜索得出数据
			List<Role> roleList = roleService.getSearchData(search, "", "", null, null, columnName);
			//生成部门名模糊查询条件
			if(Util.blank.isNotBlank(deptList))
			{
				//模糊搜索得出部门Id列表
				List<String> deptIdList = deptList.stream().map(Dept::getId).collect(Collectors.toList());
				//模糊搜索得出部门Id列表对应的用户Id
				List<String> userIdByDeptId = userDeptService.findUserIdByDeptIdIn(deptIdList);
				//按照部门名称所得用户Id查询
				deptCondition.append(" id IN ");
				String userIdByDeptIdStr = listConvertToString(userIdByDeptId);
				deptCondition.append(userIdByDeptIdStr);
			}
			//生成角色模糊查询条件
			if(Util.blank.isNotBlank(roleList))
			{
				//模糊搜索得出角色Id列表
				List<String> roleIdList = roleList.stream().map(Role::getId).collect(Collectors.toList());
				//模糊搜索得出角色Id列表对应的用户Id
				List<String> userIdByRoleId = userRoleService.findUserIdByRoleIdIn(roleIdList);
				//按照角色名称所得用户Id查询
				roleCondition.append(" id IN ");
				String userIdByRoleIdStr = listConvertToString(userIdByRoleId);
				roleCondition.append(userIdByRoleIdStr);
				roleCondition.append(" ");
			}
			//用户模糊搜索条件
			String userConditionTmp = userCondition.toString();
			//用户模糊搜索条件（去除最后的‘OR’）
			String userConditionStr = userConditionTmp.length() > 0 ? userConditionTmp.substring(0, userConditionTmp.length() - 3) : userConditionTmp;
			//部门模糊搜索条件
			String deptConditionStr = deptCondition.toString();
			//角色模糊搜索条件
			String roleConditionStr = roleCondition.toString();
			StringBuilder midCondition = new StringBuilder();
			StringBuilder finalCondition = new StringBuilder();
			midCondition.append(userConditionStr);
			//只有用户模糊搜索条件和部门模糊搜索条件都非空才在中间加OR
			if(userConditionStr.length() > 0 && deptConditionStr.length() > 0)
			{
				midCondition.append(" OR ");
			}
			midCondition.append(deptConditionStr);
			String midConditionStr = midCondition.toString();
			finalCondition.append(midConditionStr);
			//只有中间条件（用户模糊搜索条件和部门模糊搜索条件）和角色模糊搜索条件都非空才在中间加OR
			if(midConditionStr.length() > 0 && roleConditionStr.length() > 0)
			{
				finalCondition.append(" OR ");
			}
			finalCondition.append(roleConditionStr);
			finalResult = "(" + finalCondition.toString() + ") ";
		}
		return finalResult;
	}

	//生成高级搜索条件
	private String generateAdvancedSearchCondition(UserRequest userRequest)
	{
		StringBuilder condition = new StringBuilder();
		if(Util.blank.isNotBlank(userRequest))
		{
			//姓名
			if(Util.blank.isNotBlank(userRequest.getUsername()))
			{
				condition.append(" username LIKE '%");
				condition.append(userRequest.getUsername());
				condition.append("%' AND ");
			}
			//员工号
			if(Util.blank.isNotBlank(userRequest.getEmployeeNumber()))
			{
				condition.append(" employee_number LIKE '%");
				condition.append(userRequest.getEmployeeNumber());
				condition.append("%' AND ");
			}
			//账号
			if(Util.blank.isNotBlank(userRequest.getLoginname()))
			{
				condition.append(" loginname LIKE '%");
				condition.append(userRequest.getLoginname());
				condition.append("%' AND ");
			}
			//手机号
			if(Util.blank.isNotBlank(userRequest.getPhone()))
			{
				condition.append(" phone LIKE '%");
				condition.append(userRequest.getPhone());
				condition.append("%' AND ");
			}
			//状态
			if(Util.blank.isNotBlank(userRequest.getStatus()))
			{
				condition.append(" `status` LIKE '%");
				condition.append(userRequest.getStatus());
				condition.append("%' AND ");
			}
			//机构名称
			if(Util.blank.isNotBlank(userRequest.getDeptName()))
			{
				String deptCondition = "name LIKE '%" + userRequest.getDeptName() + "%' AND ";
                //获取部门搜索得出数据
				List<Dept> deptList = deptService.getSearchData("", deptCondition, null, null, null, new ArrayList<>());
				//搜索得出部门Id列表
				List<String> deptIdList = deptList.stream().map(Dept::getId).collect(Collectors.toList());
				//搜索得出部门Id列表对应的用户Id
				List<String> userIdByDeptId = userDeptService.findUserIdByDeptIdIn(deptIdList);
				//按照部门名称所得用户Id查询
				condition.append(" id IN ");
				String userIdByDeptIdStr = listConvertToString(userIdByDeptId);
				condition.append(userIdByDeptIdStr);
				condition.append(" AND ");
			}
			//角色名称
			if(Util.blank.isNotBlank(userRequest.getRoleName()))
			{
				String roleCondition = "name LIKE '%" + userRequest.getRoleName() + "%'  AND ";
				//获取角色搜索得出数据
				List<Role> roleList = roleService.getSearchData("", roleCondition, null, null, null, new ArrayList<>());
				//搜索得出角色Id列表
				List<String> roleIdList = roleList.stream().map(Role::getId).collect(Collectors.toList());
				//搜索得出角色Id列表对应的用户Id
				List<String> userIdByRoleId = userRoleService.findUserIdByRoleIdIn(roleIdList);
				//按照角色名称所得用户Id查询
				condition.append(" id IN ");
				String userIdByRoleIdStr = listConvertToString(userIdByRoleId);
				condition.append(userIdByRoleIdStr);
				condition.append(" AND ");
			}
		}
		String tmp = condition.toString();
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
			if("username".equals(sort))
			{
				condition.append("CONVERT(username USING GBK)");
			}
			else
			{
				String sortStr = Util.str.toUnderlineCase(sort);
				condition.append(sortStr);
			}
			condition.append(" ");
			condition.append(direction);
		}
		return condition.toString();
	}

	//生成SQL
	private List<String> generateSQL(String search, UserRequest userRequest, String sort, String direction)
	{
		//生成SQL过程：SELECT/SELECT COUNT(*) + FROM表名 + 模糊搜索条件 + 高级搜索条件 + 排序条件
		StringBuilder condition = new StringBuilder(" FROM ct_sys_user WHERE ");
		//模糊搜索条件
		String fuzzySearchCondition = generateFuzzySearchCondition(search);
		condition.append(fuzzySearchCondition);
        if(fuzzySearchCondition.length() > 0)
        {
            condition.append(" AND ");
        }
		//高级搜索条件
		String advancedSearchCondition = generateAdvancedSearchCondition(userRequest);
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

	List<User> convertToUser(List<Object[]> list)
	{
		List<User> resultList = new ArrayList<>();
		String format = "yyyy-MM-dd HH:mm:ss";
		for(Object[] objects : list)
		{
			User user = new User();
			//0：Id
			user.setId(objects[0].toString());
			//1：创建时间
			user.setCreateDate(DateTime.of(objects[1].toString(), format));
			//2：删除标识
			user.setDelFlag(objects[2].toString());
			//3：更新时间
			user.setUpdateDate(DateTime.of(objects[3].toString(), format));
			//4：地址
			if(Util.blank.isNotBlank(objects[4]))
			{
				user.setAddress(objects[4].toString());
			}
			//5：email
			if(Util.blank.isNotBlank(objects[5]))
			{
				user.setEmail(objects[5].toString());
			}
			//6：登录名
			user.setLoginname(objects[6].toString());
			//7：密码
			user.setPassword("");
			//8：手机号
			if(Util.blank.isNotBlank(objects[8]))
			{
				user.setPhone(objects[8].toString());
			}
			//9：性别
			if(Util.blank.isNotBlank(objects[9]))
			{
				user.setSex(objects[9].toString());
			}
			//10：账号状态
			user.setStatus(objects[10].toString());
			//11：用户名
			user.setUsername(objects[11].toString());
			//12：排序字段
			if(Util.blank.isNotBlank(objects[12]))
			{
				user.setSortOrder(Long.parseLong(objects[12].toString()));
			}
			//13、14为parentId、parentIds（Authority使用同一张表，但此2个字段不在backstage）
			//15：头像
			if(Util.blank.isNotBlank(objects[15]))
			{
				user.setAvatar(objects[15].toString());
			}
			//16：创建人
			if(Util.blank.isNotBlank(objects[16]))
			{
				user.setCreateBy(objects[16].toString());
			}
			//17：更新人
			if(Util.blank.isNotBlank(objects[17]))
			{
				user.setUpdateBy(objects[17].toString());
			}
			//18：员工号
			if(Util.blank.isNotBlank(objects[18]))
			{
				user.setEmployeeNumber(objects[18].toString());
			}
			resultList.add(user);
		}
		return resultList;
	}

	@Override
	public List<User> findAll()
	{
		return userRepository.findByDelFlagAndStatus(Constant.operate.YES, Constant.user.ACCOUNT_STATUS_ENABLE);
	}

	@Transactional
	@Override
	public void removeByIdIn(List<String> userIds)
	{
		userRepository.removeByIdIn(userIds);
		for (String userId : userIds)
		{
			securityResourceInit.removeRoleUser(userId);// 移除redis用户角色数据
		}
	}

	@Override
	public Boolean validateLoginname(String loginname, String id)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{// 新增
			count = userRepository.countByLoginnameAndDelFlag(loginname, Constant.operate.YES);
		}
		else
		{// 更新
			count = userRepository.countByLoginnameAndIdNotAndDelFlag(loginname, id, Constant.operate.YES);
		}
		return count == 0;
	}

	@Override
	public Boolean validateEmail(String email, String id)
	{
		Integer count = 0;
		if (!email.equals(""))
		{
			if (StrUtil.isBlank(id))
			{// 新增
				count = userRepository.countByEmailAndDelFlag(email, Constant.operate.YES);
			}
			else
			{// 更新
				count = userRepository.countByEmailAndIdNotAndDelFlag(email, id, Constant.operate.YES);
			}
		}
		return count == 0;
	}

	@Override
	public Boolean validatePhone(String phone, String id)
	{
		Integer count = 0;
		if (!phone.equals(""))
		{
			if (StrUtil.isBlank(id))
			{// 新增
				count = userRepository.countByPhoneAndDelFlag(phone, Constant.operate.YES);
			}
			else
			{// 更新
				count = userRepository.countByPhoneAndIdNotAndDelFlag(phone, id, Constant.operate.YES);
			}
		}
		return count == 0;
	}

	@Transactional
	@Override
	public void save(User user)
	{
		String password = PasswordEncoderFactories.createDelegatingPasswordEncoder().encode(user.getPassword());
		user.setPassword(password);
		if (Util.blank.isNotBlank(user.getId()))
		{
			// 编辑不修改用户密码
			User originalUser = this.getOne(user.getId());
			user.setPassword(originalUser.getPassword());
		}
		String deptIds = user.getDeptIds();
		String roleIds = user.getRoleIds();
		user = this.userRepository.save(user);
		userRoleService.saveOrUpdateByUserIdAndRoleIds(user.getId(), roleIds);
		userDeptService.saveOrUpdateByUserIdAndDeptIds(user.getId(), deptIds);
	}

	@Override
	public List<User> findByDelFlag(String delFlag)
	{
		return userRepository.findByDelFlag(delFlag);
	}

	@Override
	public void updateAvator(String userId, String avator)
	{
		userRepository.updateAvatar(userId, avator);
	}

	@Override
	public void resetPassword(List<String> userIds, String password)
	{
		userRepository.resetPassword(userIds, password);
	}

	@Override
	public void forbid(String userId, String isLock)
	{
		if (isLock.equals(Constant.operate.YES))
		{
			userRepository.updateStatus(userId, Constant.user.ACCOUNT_STATUS_ENABLE);
		}
		else
		{
			userRepository.updateStatus(userId, Constant.user.ACCOUNT_STATUS_DEACTIVATE);
		}
	}

	@Override
	public List<User> findByRoleIdList(List<String> roleList)
	{
		List<User> userList = null;
		List<UserRole> userRoleList = userRoleService.findByRoleIdInAndDelFlag(roleList);
		if (CollUtil.isNotEmpty(userRoleList))
		{
			List<String> collect = userRoleList.stream().map(UserRole::getUserId).collect(Collectors.toList());
			userList = findByIdList(collect);
		}
		return userList;
	}

	@Override
	public List<User> findByDeptIdList(List<String> deptList)
	{
		List<String> userIdList = userDeptService.findUserIdByDeptIdIn(deptList);
		return findByIdList(userIdList);
	}

	@Override
	public List<User> findByIdList(List<String> idList)
	{
		return userRepository.findByIdInAndStatusAndDelFlag(idList, Constant.user.ACCOUNT_STATUS_ENABLE,
				Constant.operate.YES);
	}

	@Override
	public List<String> getUserRoleCodes(String userId)
	{
		List<String> userRoles = new ArrayList<>();
		List<UserRole> userRoleList = userRoleService.findByUserId(userId);
		for (UserRole userRole : userRoleList)
		{
			Role role = roleService.getOne(userRole.getRoleId());
			userRoles.add(role.getCode());
		}
		return userRoles;
	}

	@Override
	public List<ZtreeEntity> getRoleUserTree(String roleIds, String userIds, Boolean nocheck)
	{
		List<ZtreeEntity> listZtreeEntity = new ArrayList<ZtreeEntity>();
		// 1、选中的用户信息
		Set<String> checkedUserIdSet = new HashSet<>();
		if (StrUtil.isNotEmpty(userIds))
		{
			List<String> listUserId = Arrays.asList(userIds.split(","));
			checkedUserIdSet.addAll(listUserId);
		}

		// 2、获取角色信息
		List<Role> listRole = new ArrayList<>();
		if (StrUtil.isNotEmpty(roleIds))
		{
			List<String> listRoleId = Arrays.asList(roleIds.split(","));
			listRole = this.roleService.findByRoleIds(listRoleId);
		}
		else
		{
			listRole = this.roleService.listRole();
		}

		if (StrUtil.isEmptyIfStr(nocheck))
		{
			nocheck = true;
		}
		// 3、将角色转成树
		List<String> listRoleId = new ArrayList<>();
		for (Role role : listRole)
		{
			ZtreeEntity roleZtree = new ZtreeEntity();
			roleZtree.setId(role.getId());
			roleZtree.setParentId(Constant.operate.ROOT);
			roleZtree.setParentIds(Constant.operate.ROOT);
			roleZtree.setText(role.getName());
			roleZtree.setType("role");
			roleZtree.setNocheck(nocheck);
			listZtreeEntity.add(roleZtree);

			listRoleId.add(role.getId());
		}

		// 4、查询所有用户 部门信息
		List<UserRole> listRoleUser = this.userRoleService.findByRoleIdIn(listRoleId);
		Map<String, String> userIdRoleIdMap = new HashMap<>();
		for (UserRole roleUser : listRoleUser)
		{
			userIdRoleIdMap.put(roleUser.getUserId(), roleUser.getRoleId());
		}

		// 5.获取所有用户
		List<User> userList = this.userRepository.findByDelFlag(Constant.operate.YES);
		for (User user : userList)
		{
			ZtreeEntity child = new ZtreeEntity();
			child.setId(user.getId());
			child.setParentId(userIdRoleIdMap.get(user.getId()));
			child.setParentIds(userIdRoleIdMap.get(user.getId()));
			child.setText(user.getUsername());
			child.setType("user");
			// 判断用户是否被选中
			if (checkedUserIdSet.contains(user.getId()))
			{
				child.setChecked(true);
			}
			listZtreeEntity.add(child);
		}
		return listZtreeEntity;
	}

	@Override
	public Map<String, String> getUserRoleInfo(String userId)
	{
		List<UserRole> userRoleList = userRoleService.findByUserId(userId);
		List<String> roleIdList = userRoleList.stream().map(UserRole::getRoleId).collect(Collectors.toList());
		List<Role> roleList = roleService.findByRoleIds(roleIdList);
		String roleName = roleList.stream().map(Role::getName).collect(Collectors.joining(","));
		String roleId = roleList.stream().map(Role::getId).collect(Collectors.joining(","));
		Map<String, String> map = new HashMap<>();
		map.put("roleId", roleId);
		map.put("roleName", roleName);
		return map;
	}

	@Override
	public Map<String, String> getUserDeptInfo(String userId)
	{
		List<UserDept> userDeptList = userDeptService.findByUserId(userId);
		List<String> deptIdList = userDeptList.stream().map(UserDept::getDeptId).collect(Collectors.toList());
		List<Dept> deptList = deptService.findByDeptIdIn(deptIdList);
		String deptName = deptList.stream().map(Dept::getName).collect(Collectors.joining(","));
		String deptId = deptList.stream().map(Dept::getId).collect(Collectors.joining(","));
		Map<String, String> map = new HashMap<>();
		map.put("deptId", deptId);
		map.put("deptName", deptName);
		return map;
	}

	@Override
	public Boolean validateEmployeeNumber(String userId, String employeeNumber)
	{
		return this.validateUnique(userId, "employeeNumber", employeeNumber);
	}

	@Override
	public List<User> findByUserNameOrPhone(String search)
	{
		return this.userRepository.findByUserNameOrPhone(search);
	}

	@Override
	public void changePassword(String userId, String password)
	{
		userRepository.changePassword(userId, password);
	}

	@Override
	public Map<String, String> getSignatureMap(List<String> idList)
	{
		Map<String, String> map = new HashMap<>();
		List<User> userList = userRepository.findByIdInAndDelFlag(idList, Constant.operate.YES);
		for(User user : userList)
		{
			if(Util.blank.isNotBlank(user.getSignSessionId()))
			{
				map.put(user.getId(), user.getSignSessionId());
			}
		}
		return map;
	}

	@Override
	public List<UserSimpleVo> getUserSimpleVoList(List<String> idList)
	{
		List<UserSimpleVo> userSimpleVoList = new ArrayList<>();
		if(CollectionUtil.isNotEmpty(idList))
		{
			List<User> userList = userRepository.findByIdInAndDelFlag(idList, Constant.operate.YES);
			userSimpleVoList = userList.stream().map(
					user -> {
						UserSimpleVo userSimpleVo = new UserSimpleVo();
						userSimpleVo.setId(user.getId());
						userSimpleVo.setName(user.getUsername());
						return userSimpleVo;
					}
			).collect(Collectors.toList());
		}
		return userSimpleVoList;
	}

	@Override
	public void updateSignatureSessionId(String userId, String signSessionId)
	{
		userRepository.updateSignatureSessionId(userId, signSessionId);
	}

	@Override
	public List<String> findIdsByUserNameLike(String userName)
	{
		return this.userRepository.findIdsByUserNameLike(userName);
	}

	@Override
	public List<User> findByUsernameIn(List<String> usernameList)
	{
		return this.userRepository.findByUsernameInAndDelFlag(usernameList, Constant.operate.YES);
	}
}
