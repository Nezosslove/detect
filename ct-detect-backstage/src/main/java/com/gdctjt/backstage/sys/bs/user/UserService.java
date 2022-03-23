package com.gdctjt.backstage.sys.bs.user;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.stereotype.Service;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.role.RoleService;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户service
 * 
 * @author chenguang
 * @date 2019-06-25 14:37:58
 */
@Service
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
	private RoleService roleService;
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

//	@Override
//	public Page<User> listJson(String deptId, Pageable buildPageRequest)
//	{
//		Page<User> page;
//		return page;
//	}

	@Override
	public List<User> findAll()
	{
		return userRepository.findByDelFlagAndStatus(Constant.operate.YES, "激活");
	}

	@Override
	public void removeByIdIn(List<String> userIds)
	{
		for (String userId : userIds)
		{
			userRepository.removeById(userId);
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
	public void resetPassword(String userId, String password)
	{
		userRepository.resetPassword(userId, password);
	}

	@Override
	public void forbid(String userId, String isLock)
	{
		if (isLock.equals(Constant.operate.YES))
		{
			userRepository.updateStatus(userId, Constant.user.ACCOUNT_STATUS_ACTIVE);
		}
		else
		{
			userRepository.updateStatus(userId, Constant.user.ACCOUNT_STATUS_LOCK);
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
		return userRepository.findByIdInAndStatusAndDelFlag(idList, Constant.user.ACCOUNT_STATUS_ACTIVE,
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

}
