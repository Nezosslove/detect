package com.gdctjt.upload.upload.file;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 文件 repository
 * @author chenguang
 * @date 2019-09-14 12:45:40
 */
@Repository
@Transactional
public interface FileRepository extends IBaseRepository<File, String> 
{

	/**
	 * 通过文件标识查询文件
	 * @author chenguang </p>
	 * @date 2019-09-15 15:06:01 </p>
	 * @param identifier
	 * @param delFlag
	 * @return </p>
	 */
	File findByIdentifierAndDelFlag(String identifier, String delFlag);

	/**
	 * 更新文件上传状态
	 * @author chenguang </p>
	 * @date 2019-10-23 15:10:19 </p>
	 * @param id
	 * @param status </p>
	 */
	@Modifying
	@Query("update File set status=:status where id=:id")
	void updateStatus(@Param("id")String id, @Param("status")String status);

	/**
	 * 根据md5标识删除文件信息
	 * @author chenguang </p>
	 * @date 2019-10-23 15:10:15 </p>
	 * @param identifier </p>
	 */
	void deleteByIdentifier(String identifier);

	/**
	 * 根据文件md5值和文件状态查询文件是否存在
	 * @author chenguang
	 * @date 2020年9月12日下午12:33:20
	 * @param identifier
	 * @param yes
	 * @return
	 */
	boolean existsByIdentifierAndDelFlagAndStatus(String identifier, String delFlag, String status);

}
