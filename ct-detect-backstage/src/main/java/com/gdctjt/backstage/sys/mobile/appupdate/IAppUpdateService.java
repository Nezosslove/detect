package com.gdctjt.backstage.sys.mobile.appupdate;



import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.IService;

import java.util.List;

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
	AppUpdate findFirstByUserIdOrderByCreateDateDesc(String userId);

	/**
	 * 保存
	 * @author zhangke
	 * @date 2021/7/20 10:10
	 * @param appUpdate 保存参数
	 * @return RestResult
	 */
	RestResult<?> save(AppUpdate appUpdate);

	/**
	 * 删除版本
	 * @author zhangke
	 * @date 2021/8/14 16:21
	 * @param objectId 对象id
	 * @return void
	 */
	void removeByObjectId(String objectId);
}
