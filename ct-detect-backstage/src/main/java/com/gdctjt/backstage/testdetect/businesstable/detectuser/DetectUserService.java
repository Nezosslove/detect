package com.gdctjt.backstage.testdetect.businesstable.detectuser;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.reviseconfig.reviserecord.IReviseRecordService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserRepository;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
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
public class DetectUserService extends BackService<DetectUser> implements IDetectUserService
{
	private final DetectUserRepository detectUserRepository;
	private final IReviseRecordService reviseRecordService;

	@Override
	public DetectUserVO getByBusKey(String busKey)
	{
		DetectUserVO detectUserVO = new DetectUserVO();
		DetectUser detectUser = detectUserRepository.findTopByBusKey(busKey);
		if(Util.blank.isBlank(detectUser))
		{
			detectUser = new DetectUser();
		}
		detectUserVO.setDetectUser(detectUser);
		List<String> reviseFieldNames = new ArrayList<>();
		if(Util.blank.isNotBlank(detectUser.getId()))
		{
			reviseFieldNames = reviseRecordService.listFieldName(RecordUser.class.getSimpleName(), detectUser.getId());
		}
		detectUserVO.setReviseFieldNames(reviseFieldNames);
		return detectUserVO;
	}

	@Override
	public DetectUser getByRecordReviewId(String recordReviewId)
	{
		return detectUserRepository.findTopByRecordReviewId(recordReviewId);
	}

	@Override
	public DetectUserVO getDefaultData()
	{
		DetectUserVO detectUserVO = new DetectUserVO();
		detectUserVO.setDetectUser(new DetectUser());
		detectUserVO.setReviseFieldNames(new ArrayList<>());
		return detectUserVO;
	}
}
