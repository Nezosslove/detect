package com.gdctjt.upload.upload.avatar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gdctjt.core.service.BaseService;

/**
 * 用户头像service
 * 
 * @author chenguang
 *         </p>
 * @date 2020年12月25日下午4:12:41
 *       </p>
 */
@Service
public class AvatarService extends BaseService<Avatar> implements IAvatarService
{

	@Autowired
	private AvatarRepository avatorRepository;

	@Override
	public Avatar findByUserId(String userId)
	{
		return avatorRepository.findByUserId(userId);
	}

	@Override
	public void updateAvator(String id, String fileName, String bucketName)
	{
		avatorRepository.updateAvatar(id, fileName, bucketName);
	}
}
