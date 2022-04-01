package com.gdctjt.backstage.sys.bs.userrole;

import java.util.*;
import java.util.stream.Collectors;

import cn.hutool.core.util.StrUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户角色service
 *
 * @author chenguang
 * @date 2019-06-25 14:53:55
 */
@Service
public class UserRoleService extends BaseService<UserRole> implements IUserRoleService
{
	@Autowired
	private UserRoleRepository userRoleRepository;
	@Autowired
	private SecurityResourceInit securityResourceInit;

	@Override
	public List<UserRole> findByUserId(String userId)
	{
		String delFlag = Constant.operate.YES;
		return userRoleRepository.findByUserIdAndDelFlag(userId, delFlag);
	}

	@Transactional
	@Override
	public void saveOrUpdateByUserIdAndRoleIds(String userId, String roleIds)
	{
		// 删除原关联
		this.userRoleRepository.removeByUserId(userId);
		List<Object> listRoleId = new ArrayList<Object>();
		securityResourceInit.removeRoleUser(userId);
		if (Util.blank.isNotBlank(roleIds))
		{
			String[] roleIdsArr = roleIds.split(",");
			// 新增关联
			List<UserRole> userRoleList = new ArrayList<>();
			for (String roleId : roleIdsArr)
			{
				UserRole userRole = new UserRole();
				userRole.setRoleId(roleId);
				userRole.setUserId(userId);
				listRoleId.add(roleId);
				userRoleList.add(userRole);
			}
			userRoleRepository.saveAll(userRoleList);
			securityResourceInit.addRoleUser(userId, listRoleId);
		}
	}

	@Override
	public void removeByUserIds(List<String> listId)
	{
		userRoleRepository.removeByUserIds(listId);
	}

	@Override
	public Page<User> findByRoleId(String roleId, Pageable pageable)
	{
		String delFlag = Constant.operate.YES;
		Page<Object[]> userRolePage = userRoleRepository.findByRoleIdAndDelFlag(roleId, delFlag, pageable);
		List<Object[]> list = userRolePage.getContent();
		PageImpl<User> page = new PageImpl<User>(list.stream().map(obj ->
		{
			User user = new User();
			user.setId((String) obj[0]);
			user.setLoginname((String) obj[1]);
			user.setUsername((String) obj[2]);
			user.setStatus((String) obj[3]);
			user.setCreateDate((Date) obj[4]);
			return user;
		}).collect(Collectors.toList()), pageable, userRolePage.getTotalElements());
		return page;
	}

	@Override
	public void saveOrUpdateByRoleIdAndUserIds(String roleId, String userIds)
	{
		// 删除原关联
		this.userRoleRepository.removeByRoleIdForHard(roleId);
		if (Util.blank.isNotBlank(userIds))
		{
			String[] userIdsArr = userIds.split(",");
			// 新增关联
			List<UserRole> userRoleList = new ArrayList<>();
			for (String userId : userIdsArr)
			{
				UserRole userRole = new UserRole();
				userRole.setRoleId(roleId);
				userRole.setUserId(userId);
			}
			userRoleRepository.saveAll(userRoleList);
		}
	}

	@Override
	public int countByRoleIdIn(List<String> ids)
	{
		return userRoleRepository.countByDelFlagAndRoleIdIn(Constant.operate.YES, ids);
	}

	@Override
	public List<UserRole> findAll()
	{
		return userRoleRepository.findAllByDelFlag(Constant.operate.YES);
	}

	@Override
	public void saveDefaultRole(String userId) throws Exception
	{
		UserRole userRole = new UserRole();
		userRole.setRoleId("2c9210817612395d0176124c2d860000"); // 默认角色
		userRole.setUserId(userId);
		userRole = this.saveOrUpdate(userRole);
		securityResourceInit.storeRoleUsers(userId);
	}

	@Override
	public List<UserRole> findByRoleId(String roleId)
	{
		return userRoleRepository.findByRoleIdAndDelFlag(roleId, Constant.operate.YES);
	}

	@Override
	public void deleteById(String id)
	{
		userRoleRepository.deleteById(id);
	}

	@Override
	public void deleteByRoleIdAndUserId(String roleId, String userId)
	{
		userRoleRepository.deleteByUserIdAndRoleId(userId, roleId);
	}

	@Override
	public List<UserRole> findByRoleIdInAndDelFlag(List<String> ids)
	{
		return userRoleRepository.findByRoleIdInAndDelFlag(ids, Constant.operate.YES);
	}

	@Override
	public List<UserRole> findByRoleIdIn(List<String> roleIdList)
	{
		return this.userRoleRepository.findByRoleIdInAndDelFlag(roleIdList, Constant.operate.YES);
	}

	@Override
	public List<String> findUserIdByRoleIdIn(List<String> roleIdList)
	{
		return userRoleRepository.findUserIdByRoleIdInAndDelFlag(roleIdList, Constant.operate.YES);
	}

	@Override
	public List<UserRole> findByUserIdIn(List<String> userIdList)
	{
		return userRoleRepository.findByUserIdInAndDelFlag(userIdList, Constant.operate.YES);
	}

	@Transactional
	@Override
	public void removeByRoleIdIn(String roleIds)
	{
		String[] arr = roleIds.split(StrUtil.COMMA);
		List<String> roleIdList = Arrays.asList(arr);
		userRoleRepository.removeByRoleIdIn(roleIdList);
	}


	@Override
	public void removeByRoleId(String roleId)
	{
		userRoleRepository.removeByRoleId(roleId);
	}

	@Override
	public void saveList(List<UserRole> userRoleList)
	{
		userRoleRepository.saveAll(userRoleList);
	}

	@Override
	public Map<String, List<String>> getUserIdRoleIdsMap(List<String> userIds)
	{
		List<UserRole> userRoleList = userRoleRepository.findByUserIdInAndDelFlag(userIds, Constant.operate.YES);
		Map<String, List<UserRole>> userIdEntityMap = userRoleList.stream().collect(Collectors.groupingBy(UserRole::getUserId));
		Map<String, List<String>> map = new HashMap<>();
		for(Map.Entry<String, List<UserRole>> entry : userIdEntityMap.entrySet())
		{
			List<String> list = entry.getValue().stream().map(UserRole::getRoleId).collect(Collectors.toList());
			map.put(entry.getKey(), list);
		}
		return map;
	}
}
