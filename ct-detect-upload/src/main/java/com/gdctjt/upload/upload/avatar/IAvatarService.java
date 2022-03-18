package com.gdctjt.upload.upload.avatar;

import com.gdctjt.upload.base.service.IUploadService;

/**
 * 用户头像接口
 * @author chenguang
 * @date 2019-10-23 12:03:25
 */
public interface IAvatarService extends IUploadService<Avatar> 
{

	/**
	 * 根据userId查询用户头像信息
	 * @author chenguang </p>
	 * @date 2020年12月25日下午4:23:17</p>
	 * @param userId
	 * @return</p>
	 */
	Avatar findByUserId(String userId);

	/**
	 * 更新用户头像信息
	 * @author chenguang </p>
	 * @date 2020年12月25日下午4:55:07</p>
	 * @param id
	 * @param objectName
	 * @param bucketName</p>
	 */
	void updateAvator(String id, String objectName, String bucketName);

}
