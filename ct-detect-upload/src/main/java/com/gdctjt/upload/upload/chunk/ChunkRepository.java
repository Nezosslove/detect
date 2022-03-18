package com.gdctjt.upload.upload.chunk;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 附件上传块 repository
 * @author chenguang
 * @date 2019-09-14 12:42:40
 */
@Transactional
@Repository
public interface ChunkRepository extends IBaseRepository<Chunk, String> 
{

	/**
	 * 查询当前文件所有已上传的分块
	 * @author chenguang </p>
	 * @date 2019-10-08 11:41:55 </p>
	 * @param delFlag
	 * @param identifier
	 * @return </p>
	 */
	@Query("select chunkNumber from Chunk where identifier=:identifier and delFlag=:delFlag")
	List<Integer> findByDelFlagAndIdentifier(@Param("delFlag")String delFlag,@Param("identifier")String identifier);

	/**
	 * 删除文件块
	 * @author chenguang </p>
	 * @date 2019-10-08 15:26:07 </p>
	 * @param identifier </p>
	 */
	void deleteByIdentifierAndUserIdAndUniqueId(String identifier,String userId, String uniqueId);

	/**
	 * 获取当前已存储的块数
	 * @author chenguang </p>
	 * @date 2021年1月20日上午11:42:11</p>
	 * @param delFlag
	 * @param identifier
	 * @param userId
	 * @return</p>
	 */
	int countByDelFlagAndIdentifierAndUserIdAndUniqueId(String delFlag, String identifier,String userId, String uniqueId);

}
