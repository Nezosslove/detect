package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.backstage.core.service.BackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordUserService extends BackService<RecordUser> implements IRecordUserService
{
	private final RecordUserRepository recordUserRepository;

	@Override
	public RecordUser getByBusKey(String busKey)
	{
		return recordUserRepository.findTopByBusKey(busKey);
	}

	@Override
	public RecordUser getByRecordReviewId(String recordReviewId)
	{
		return recordUserRepository.findTopByRecordReviewId(recordReviewId);
	}
}
