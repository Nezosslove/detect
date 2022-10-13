package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.reviseconfig.reviserecord.IReviseRecordService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordUserService extends BackService<RecordUser> implements IRecordUserService
{
	private final RecordUserRepository recordUserRepository;
	private final IReviseRecordService reviseRecordService;

	@Override
	public RecordUserVO getByBusKey(String busKey)
	{
		RecordUserVO recordUserVO = new RecordUserVO();
		RecordUser recordUser = recordUserRepository.findTopByBusKey(busKey);
		if(Util.blank.isBlank(recordUser))
		{
			recordUser = new RecordUser();
		}
		recordUserVO.setRecordUser(recordUser);
		List<String> reviseFieldNames = new ArrayList<>();
		if(Util.blank.isNotBlank(recordUser.getId()))
		{
			reviseFieldNames = reviseRecordService.listFieldName(RecordUser.class.getSimpleName(), recordUser.getId());
		}
		recordUserVO.setReviseFieldNames(reviseFieldNames);
		return recordUserVO;
	}

	@Override
	public List<RecordUser> getByRecordReviewId(String recordReviewId)
	{
		return recordUserRepository.findByRecordReviewId(recordReviewId);
	}

	@Override
	public List<RecordUser> getByRecordReviewIdIn(List<String> idList)
	{
		return recordUserRepository.findByRecordReviewIdIn(idList);
	}

	@Override
	public RecordUserVO getDefaultData()
	{
		RecordUserVO recordUserVO = new RecordUserVO();
		recordUserVO.setRecordUser(new RecordUser());
		recordUserVO.setReviseFieldNames(new ArrayList<>());
		return recordUserVO;
	}

	@Override
	public List<RecordUser> saveAll(List<RecordUser> recordUserList)
	{
		return this.recordUserRepository.saveAll(recordUserList);
	}
}
