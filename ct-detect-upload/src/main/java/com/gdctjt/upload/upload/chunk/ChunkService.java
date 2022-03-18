package com.gdctjt.upload.upload.chunk;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;

/**
 * 附件上传块 service
 * 
 * @author chenguang
 * @date 2019-09-14 12:43:32
 */
@Service
public class ChunkService extends BaseService<Chunk> implements IChunkService
{
	@Autowired
	private ChunkRepository chunkRepository;

	@Override
	public void saveChunk(Chunk chunk)
	{
		chunkRepository.save(chunk);
	}

	@Override
	public List<Integer> checkChunk(String identifier)
	{
		String delFlag = Constant.operate.YES;
		List<Integer> listChunkNumber = chunkRepository.findByDelFlagAndIdentifier(delFlag, identifier);
		return listChunkNumber;
	}

	@Override
	public int getTotalSavedChunks(String identifier, String userId, String uniqueId)
	{
		String delFlag = Constant.operate.YES;
		return chunkRepository.countByDelFlagAndIdentifierAndUserIdAndUniqueId(delFlag, identifier, userId, uniqueId);
	}

	@Override
	public void deleteChunk(String identifier, String userId, String uniqueId)
	{
		chunkRepository.deleteByIdentifierAndUserIdAndUniqueId(identifier, userId, uniqueId);
	}

}
