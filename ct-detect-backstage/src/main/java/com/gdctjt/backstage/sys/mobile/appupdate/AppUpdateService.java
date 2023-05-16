/**
 * 
 */
package com.gdctjt.backstage.sys.mobile.appupdate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.backstage.sys.mobile.appversion.AppVersion;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.BaseService;

import cn.hutool.core.util.StrUtil;
import lombok.RequiredArgsConstructor;

/**
 * @author xiaoqiang
 * @date 2021年2月25日
 */
@RequiredArgsConstructor
@Service
public class AppUpdateService extends BaseService<AppUpdate> implements IAppUpdateService
{
	private final AppUpdateRepository appUpdateRepository;
	private final IUserService userService;
	private final IUserRoleService roleUserService;

	@Override
	public List<AppUpdate> findByObjectId(String objectId)
	{
		return appUpdateRepository.findByObjectId(objectId);
	}

	@Override
	public AppUpdate findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(String type, String userId)
	{
		return appUpdateRepository.findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(type, userId);
	}

	@Override
	public RestResult<?> save(AppVersion appVersion)
	{
		List<AppUpdate> appUpdateList = new ArrayList<>();
		AppUpdate appUpdate;
		// 全部人员
		if (Constant.entity.YES.equals(appVersion.getScopeType()))
		{
			List<User> userList = userService.list();
			for (User user : userList)
			{
				appUpdate = new AppUpdate();
				appUpdate.setObjectId(appVersion.getId());
				appUpdate.setObjectType(appVersion.getPlatform());
				appUpdate.setUserId(user.getId());
				appUpdateList.add(appUpdate);
			}
		}
		// 部分人员-角色
		if (StrUtil.isNotBlank(appVersion.getRoleIds()))
		{
			String[] roleId = appVersion.getRoleIds().split(StrUtil.COMMA);
			List<UserRole> roleUsers = roleUserService.findByRoleIdIn(Arrays.asList(roleId));
			for (UserRole roleUser : roleUsers)
			{
				appUpdate = new AppUpdate();
				appUpdate.setObjectId(appVersion.getId());
				appUpdate.setObjectType(appVersion.getPlatform());
				appUpdate.setUserId(roleUser.getUserId());
				appUpdate.setRoleId(roleUser.getRoleId());
				appUpdateList.add(appUpdate);
			}
		}
		// 部分人员-用户
		if (StrUtil.isNotBlank(appVersion.getUserIds()))
		{
			String[] userIds = appVersion.getUserIds().split(StrUtil.COMMA);
			for (String userId : userIds)
			{
				appUpdate = new AppUpdate();
				appUpdate.setObjectId(appVersion.getId());
				appUpdate.setObjectType(appVersion.getPlatform());
				appUpdate.setUserId(userId);
				appUpdateList.add(appUpdate);
			}
		}
		List<AppUpdate> appUpdates = this.findByObjectId(appVersion.getId());
		if (BaseUtils.blank.isNotBlank(appUpdates))
		{
			List<String> list = appUpdates.stream().map(AppUpdate::getId).collect(Collectors.toList());
			this.removeByIds(String.join(StrUtil.COMMA, list));
		}
		this.batchInsert(appUpdateList);
		return RestResult.success();
	}

	@Override
	public void removeByObjectId(String objectId)
	{
		this.appUpdateRepository.removeByObjectId(objectId);
	}

	@Override
	public void removeByObjectIdIn(List<String> objectId)
	{
		this.appUpdateRepository.removeByObjectIdIn(objectId);
	}

}
