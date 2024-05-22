package com.gdctjt.upload.upload.attachment;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 附件 repository
 * 
 * @author chenguang
 * @date 2019-10-23 12:02:47
 */
@Repository
@Transactional
public interface AttachmentRepository extends IBaseRepository<Attachment, String>
{

	/**
	 * 根据md5标识查询附件信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 13:48:04
	 *       </p>
	 * @param identifier
	 * @param delFlag
	 * @return
	 *         </p>
	 */
	List<Attachment> findByIdentifierAndDelFlag(String identifier, String delFlag);

	/**
	 * 更新附件上传状态
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 14:53:32
	 *       </p>
	 * @param id
	 * @param status
	 *               </p>
	 */
	@Modifying
	@Query("update Attachment set status=:status where id=:id")
	void updateStatus(@Param("id") String id, @Param("status") String status);

	/**
	 * 更新附件信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 14:52:53
	 *       </p>
	 * @param id
	 * @param fileName
	 * @param bucketName
	 *                   </p>
	 */
	@Modifying
	@Query("update Attachment set fileName=:fileName,bucketName=:bucketName where id=:id")
	void updateAttachment(@Param("id") String id, @Param("fileName") String fileName,
			@Param("bucketName") String bucketName);

	/**
	 * 统计当前文件对应的附件数量
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 14:52:48
	 *       </p>
	 * @param delFlag
	 * @param identifier
	 * @return
	 *         </p>
	 */
	public int countByDelFlagAndIdentifier(String delFlag, String identifier);

	/**
	 * 根据sessionId查询附件关联信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-23 15:02:08
	 *       </p>
	 * @param delFlag
	 * @param confirmFlag
	 * @param sessionId
	 * @return
	 *         </p>
	 */
	List<Attachment> findByDelFlagAndSessionIdAndConfirmFlagOrderByUploadTimeDesc(String delFlag, String confirmFlag,
			String sessionId);

	@Query("from Attachment where delFlag=:delFlag and sessionId=:sessionId")
	Attachment findAvatorBySessionId(@Param("delFlag") String delFlag, @Param("sessionId") String sessionId);

	/**
	 * 确认文件标识
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2021-08-23 15:02:08
	 *       </p>
	 */
	@Modifying
	@Query("update Attachment set confirmFlag=1 where id in :ids")
	void updateConfirmFlag(@Param("ids") List<String> ids);

	/**
	 * 获取指定sessionIdList的附件实体
	 * @author houxiaohui
	 * @date 2022/6/27 15:51
	 * @param sessionIdList sessionIdList
	 * @param delFlag 删除标识
	 * @return java.util.List<com.gdctjt.upload.upload.attachment.Attachment>
	 */
	List<Attachment> findBySessionIdInAndDelFlag(List<String> sessionIdList, String delFlag);

	/**
	 * 获取指定sessionId的附件实体
	 * @author houxiaohui
	 * @date 2022/6/27 15:58
	 * @param sessionId	sessionId
	 * @param delFlag	删除标识
	 * @return com.gdctjt.upload.upload.attachment.Attachment
	 */
	List<Attachment> findBySessionIdAndDelFlag(String sessionId, String delFlag);

	/**
	 *根据sessionId批量查询附件关联信息
	 * @author xiaoqiang
	 * @date 2021年8月29日
	 * @param delFlag
	 * @param sessionIdList
	 * @param confirmFlag
	 * @return List<Attachment>
	 */
	List<Attachment> findByDelFlagAndSessionIdInAndConfirmFlagOrderByUploadTimeDesc(String delFlag,
																					List<String> sessionIdList, String confirmFlag);
}
