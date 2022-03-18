package com.gdctjt.upload.upload.chunk;

import java.util.List;

import com.gdctjt.upload.base.service.IUploadService;

/**
 * 附件上传块接口
 * @author chenguang
 * @date 2019-09-14 12:43:51
 */
public interface IChunkService extends IUploadService<Chunk> 
{
	/**
	 * 保存文件块
	 * @author chenguang </p>
	 * @date 2019-09-14 14:10:47 </p>
	 * @param chunk </p>
	 */
    void saveChunk(Chunk chunk);

    /**
     * 查询当前文件所有已上传的分块
     * @author chenguang </p>
     * @date 2019-10-08 11:37:26 </p>
     * @param identifier
     * @return </p>
     */
    List<Integer> checkChunk(String identifier);

    /**
     * 根据md5值及上传者的userId删除所有分块信息
     * @author chenguang </p>
     * @date 2021年1月20日上午10:53:45</p>
     * @param identifier
     * @param userId</p>
     */
    void deleteChunk(String identifier,String userId, String uniqueId);

    /**
     * 根据md5值查询文件分块总块数
     * @author chenguang </p>
     * @date 2019-10-23 12:06:23 </p>
     * @param identifier
     * @return </p>
     */
	public int getTotalSavedChunks(String identifier, String userId, String uniqueId);
}
