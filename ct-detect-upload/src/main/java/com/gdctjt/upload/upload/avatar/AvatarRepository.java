package com.gdctjt.upload.upload.avatar;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 用户头像 repository
 * 
 * @author chenguang
 *         </p>
 * @date 2020年12月25日下午4:12:13
 *       </p>
 */
@Repository
@Transactional
public interface AvatarRepository extends IBaseRepository<Avatar, String>
{

	Avatar findByUserId(String userId);

	/**
	 * 更新用户头像信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月25日下午4:56:09
	 *       </p>
	 * @param id
	 * @param fileName
	 * @param bucketName
	 * </p>
	 */
	@Modifying
	@Transactional(readOnly = false)
	@Query("update Avatar set fileName=:fileName,bucketName=:bucketName where id=:id")
	void updateAvatar(@Param("id") String id, @Param("fileName") String fileName,
			@Param("bucketName") String bucketName);

}
