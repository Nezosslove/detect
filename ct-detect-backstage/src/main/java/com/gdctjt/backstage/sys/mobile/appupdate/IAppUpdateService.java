package com.gdctjt.backstage.sys.mobile.appupdate;



import java.util.List;

import com.gdctjt.backstage.sys.mobile.appversion.AppVersion;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.IService;

/**
 * @author xiaoqiang
 * @date 2021年2月25日
 */
public interface IAppUpdateService extends IService<AppUpdate>
{

	/**
	 * 根据objectId获取信息
	 * @author xiaoqiang
	 * @date 2021年2月25日
	 * @param objectId 对象id
	 * @return List<AppUpdate>
	 */
	List<AppUpdate> findByObjectId(String objectId);


	/**
	 * 获取用户的最新版本
	 * @author xiaoqiang
	 * @date 2021年3月15日
	 * @param userId 用户id
	 * @return AppUpdate
	 */
	AppUpdate findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(String type, String userId);

	/**
	 * 保存
	 * @author zhangke
	 * @date 2021/7/20 10:10
	 * @param appUpdate 保存参数
	 * @return RestResult
	 */
	RestResult<?> save(AppVersion appVersion);

	/**
	 * 删除版本
	 * @author zhangke
	 * @date 2021/8/14 16:21
	 * @param objectId 对象id
	 * @return void
	 */
	void removeByObjectId(String objectId);
	
	/**
	 * @MethodName: removeByObjectIdIn
	 * @Description: TODO
	 * @author durenniu
	 * @param objectId void
	 * @date 2023-05-15 10:39:38
	 */
	void removeByObjectIdIn(List<String> objectId);
}
