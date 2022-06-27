package com.gdctjt.upload.upload.minio;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

/**
 * 附件信息repository
 * @author yekuncai
 * @date 2019-08-19 15:37:54
 */
@Repository
public interface MinioRepository extends IBaseRepository<Minio, String>
{
	/**
	 * 通过Id查询附件信息
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 * @return
	 */
	public Minio getById(String id);

	/**
	 * 软删除
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 * @param id
	 */
	@Query("update Minio set delFlag = 0 where id = '(:id)'")
	void deleteById(@Param("id") String id);

	/**
	 * 根据sessionId查询关联附件
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 * @param sessionId
	 * @param delFlag
	 * @return
	 */
	public List<Minio> findBySessionIdAndDelFlag(String sessionId, String delFlag);

	/**
	 * 根据名称模糊查询
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 */
	public Page<Minio> findByDelFlagAndOriginalFileNameContainingOrderByCreateDate(String delFlag, String content, Pageable pageable);

	/**
	 * 根据传入id修改公开标志
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set showFlag =:showFlag where id in :ids and sessionId=:sessionId and delFlag=:delFlag")
	void updateShowFlagByIds(@Param("showFlag") String showFlag, @Param("ids") List<String> ids, @Param("sessionId") String sessionId, @Param("delFlag") String delFlag);

	/**
	 * 根据sessionId修改公开标志
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set showFlag =:showFlag where sessionId=:sessionId and delFlag=:delFlag")
	void updateShowFlagBySessionId(@Param("showFlag") String showFlag, @Param("delFlag") String delFlag, @Param("sessionId") String sessionId);

	/**
	 * 根据传入sessionid修改模块名称
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set modelDir =:module where sessionId=:sessionId and delFlag=:delFlag")
	void updateModuleBySessionId(@Param("module") String module, @Param("sessionId") String sessionId, @Param("delFlag") String delFlag);

	/**
	 * 根据传入id修改公开标志
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set scopeType =:scopeType, dept =:dept, role =:role, user =:user where id in :ids and sessionId=:sessionId and delFlag=:delFlag")
	void updateScopeTypeAndDeptAndRoleAndUserByIds(@Param("scopeType") String scopeType, @Param("dept") String dept, @Param("role") String role, @Param("user") String user, @Param("ids") List<String> ids, @Param("sessionId") String sessionId, @Param("delFlag") String delFlag);

	/**
	 * 根据sessionId修改公开标志
	 * @author yekuncai
	 * @date 2019-08-19 15:37:54
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set scopeType =:scopeType, dept =:dept, role =:role, user =:user where sessionId=:sessionId and delFlag=:delFlag")
	void updateScopeTypeAndDeptAndRoleAndUserBySessionId(@Param("scopeType") String scopeType, @Param("dept") String dept, @Param("role") String role, @Param("user") String user, @Param("delFlag") String delFlag, @Param("sessionId") String sessionId);

	/**
	 * 根据md5唯一标识查询minio文件数据
	 * @author chenguang </p>
	 * @date 2019-10-14 16:41:22 </p>
	 * @param identifier
	 * @param delFlag
	 * @return </p>
	 */
	public List<Minio> findByIdentifierAndDelFlag(String identifier, String delFlag);

	/**
	 * 获取当前文件对应的关联文件数量
	 * @author chenguang </p>
	 * @date 2019-10-15 08:47:34 </p>
	 * @param delFlag
	 * @param identifier
	 * @return </p>
	 */
	public int countByDelFlagAndIdentifier(String delFlag, String identifier);

	/**
	 * 更新文件状态
	 * @author chenguang </p>
	 * @date 2019-10-17 14:50:31 </p>
	 * @param id
	 * @param status </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set status=:status where id=:id")
	public void updateStatus(@Param("id") String id, @Param("status") String status);

	/**
	 * 更新minio文件信息
	 * @author chenguang </p>
	 * @date 2019-10-17 15:15:43 </p>
	 * @param id
	 * @param fileName
	 * @param filePath
	 * @param groupNode </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set fileName=:fileName,filePath=:filePath,groupNode=:groupNode where id=:id")
	public void updateMinio(@Param("id") String id, @Param("fileName") String fileName, @Param("filePath") String filePath, @Param("groupNode") String groupNode);


	/**
	 * 更新minio文件信息
	 * @author chenguang </p>
	 * @date 2019-10-17 15:15:43 </p>
	 * @param id
	 * @param fileName
	 * @param filePath
	 * @param groupNode </p>
	 */
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query("update Minio set previewPath=:previewPath,previewNode=:previewNode where id=:id")
	public void updatePreviewMinio(@Param("id") String id, @Param("previewPath") String previewPath, @Param("previewNode") String previewNode);

	/**
	 * 根据Id查询minio文件信息
	 * @author chenguang </p>
	 * @date 2019-10-31 10:50:04 </p>
	 * @param id
	 * @param yES
	 * @return </p>
	 */
	public Minio findByIdAndDelFlag(String id, String yES);

	/**
	 * 根据模块查询文件列表
	 * @author durenniu
	 * @date 2020-03-01 20:07:26
	 * @return
	 */
	public Page<Minio> findByModelDirOrderByCreateDate(String modedir, Pageable pageable);

	/**
	 * 根据文件组和文件路径查询
	 * @author durenniu
	 * @date 2020-03-07 18:36:53
	 * @param delFlag
	 * @param groupNode
	 * @param previewPath
	 * @return
	 */
	public Minio findByDelFlagAndGroupNodeAndFilePath(String delFlag, String groupNode, String previewPath);

	/**
	 * 查询
	 * @author durenniu
	 * @date 2020-04-27 17:11:19
	 * @param delFlag
	 * @param ids
	 * @return
	 */
	public List<Minio> findByDelFlagAndIdIn(String delFlag, List<String> ids);

	/**
	 * 查找用户签名文件.
	 * @author fgz
	 * @date 2020-09-14 20:13:16
	 * @param userId 用户id
	 * @param delFlag 删除标识
	 * @return
	 */
    List<Minio> findByUserIdAndFileTypeAndDelFlag(String userId, String signature, String delFlag);

    /**
     *
     * @author fgz
     * @date 2020-12-03 16:18:55
     * @param objectId 附件的sessionId
     * @param type 图片的类型
     * @param delFlag 删除标识
     * @return
     */
    List<Minio> findBySessionIdAndFileTypeAndDelFlag(String objectId, String type, String delFlag);

    /***
     * 查询所有的图片附件.
     * @author fgz
     * @date 2020-12-03 17:12:01
     * @param sessionList
     * @param delFlag
     * @return
     */
    List<Minio> findBySessionIdInAndDelFlag(List<String> sessionList, String delFlag);

    /***
     * 获取文件内容.
     * @author fgz
     * @date 2020-12-04 13:42:16
     * @param name 文件名称
     * @param delFlag 删除标识
     * @return
     */
    Minio findByFileNameAndDelFlag(String name, String delFlag);

	Minio findByFilePath(String name);

    /***
     * 查询签名url
     * @author fgz
     * @date 2020-12-18 11:52:09
     * @param userIds
     * @param fileType
     * @param delFlag
     * @return
     */
    @Query(value = "select sam.* from sys_at_minio sam where sam.user_id in(?1) and sam.file_type=?2 and sam.del_flag=?3",nativeQuery = true)
    List<Minio> findByUserIdInAndFileTypeDelFlag(List<String> userIds, String fileType, String delFlag);

    /**
     * 删除
     * @author zhangke
     * @date 2021/7/6 15:23
     * @param userId 用户id
     * @param fileType 文件类型
     * @return void
     */
    @Modifying
	@Query("update Minio set delFlag = 0 where userId = :userId and fileType = :fileType")
	void deleteByUserIdAndFileType(@Param("userId") String userId, @Param("fileType") String fileType);
}
