/**
 * 
 */
package com.gdctjt.backstage.sys.mobile.appupdate;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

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
	private final IUserRoleService userRoleService;
	
	@Override
	public List<AppUpdate> findByObjectId(String objectId)
	{
		return appUpdateRepository.findByObjectId(objectId);
	}

	@Override
	public AppUpdate findFirstByUserIdOrderByCreateDateDesc(String userId)
	{
		return appUpdateRepository.findFirstByUserIdOrderByCreateDateDesc(userId);
	}

	@Override
	public RestResult<?> save(AppUpdate appUpdateDTO)
	{
		List<AppUpdate> appUpdateList = new ArrayList<>();
		AppUpdate appUpdate;
		// 全部人员
		if (Constant.entity.NO.equals(appUpdateDTO.getScopeType()))
		{
			List<User> userList = userService.list();
			for (User user : userList)
			{
				appUpdate = new AppUpdate();
				appUpdate.setObjectId(appUpdateDTO.getObjectId());
				appUpdate.setObjectType(appUpdateDTO.getObjectType());
				appUpdate.setVersionNum(appUpdateDTO.getVersionNum());
				appUpdate.setUserId(user.getId());
				appUpdate.setScopeType(Constant.entity.NO);
				appUpdateList.add(appUpdate);
			}
		}
		// 部分人员-角色
		if (StrUtil.isNotBlank(appUpdateDTO.getRoleIds()))
		{
			String[] roleId = appUpdateDTO.getRoleIds().split(StrUtil.COMMA);
			List<UserRole> userRoles = userRoleService.findByRoleIdIn(Arrays.asList(roleId));
			for (UserRole userrole : userRoles)
			{
				appUpdate = new AppUpdate();
				appUpdate.setObjectId(appUpdateDTO.getObjectId());
				appUpdate.setObjectType(appUpdateDTO.getObjectType());
				appUpdate.setVersionNum(appUpdateDTO.getVersionNum());
				appUpdate.setUserId(userrole.getUserId());
				appUpdate.setScopeType(Constant.entity.YES);
				appUpdate.setRoleId(userrole.getRoleId());
				appUpdateList.add(appUpdate);
			}
		}
		// 部分人员-用户
		if (StrUtil.isNotBlank(appUpdateDTO.getUserIds()))
		{
			String[] userIds = appUpdateDTO.getUserIds().split(StrUtil.COMMA);
			for (String userId : userIds)
			{
				appUpdate = new AppUpdate();
				appUpdate.setObjectId(appUpdateDTO.getObjectId());
				appUpdate.setObjectType(appUpdateDTO.getObjectType());
				appUpdate.setVersionNum(appUpdateDTO.getVersionNum());
				appUpdate.setUserId(userId);
				appUpdate.setScopeType(Constant.entity.YES);
				appUpdateList.add(appUpdate);
			}
		}

		List<AppUpdate> appUpdates = this.findByObjectId(appUpdateDTO.getObjectId());
		if (Util.blank.isNotBlank(appUpdates))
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
		 this.appUpdateRepository.deleteByObjectId(objectId);
	}

}
