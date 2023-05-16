/**
 * 
 */
package com.gdctjt.backstage.sys.mobile.appupdate;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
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
		// 刪除旧数据
		appUpdateRepository.removeByObjectId(appVersion.getId());
		// 插入新数据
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
