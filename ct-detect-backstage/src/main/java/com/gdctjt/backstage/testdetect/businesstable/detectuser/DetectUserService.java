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
		DetectUser detectUser = new DetectUser();
		List<DetectUser> detectUserList = detectUserRepository.findByBusKey(busKey);
		if(Util.blank.isNotBlank(detectUserList))
		{
			detectUser = detectUserList.get(0);
		}
		detectUserVO.setDetectUserList(detectUserList);
		List<String> reviseFieldNames = new ArrayList<>();
		if(Util.blank.isNotBlank(detectUser.getId()))
		{
			reviseFieldNames = reviseRecordService.listFieldName(RecordUser.class.getSimpleName(), detectUser.getId());
		}
		detectUserVO.setReviseFieldNames(reviseFieldNames);
		return detectUserVO;
	}

	@Override
	public List<DetectUser> getByRecordReviewId(String recordReviewId)
	{
		return detectUserRepository.findByRecordReviewId(recordReviewId);
	}

	@Override
	public List<DetectUser> getByRecordReviewIdIn(List<String> idList)
	{
		return detectUserRepository.findByRecordReviewIdIn(idList);
	}

	@Override
	public DetectUserVO getDefaultData()
	{
		DetectUserVO detectUserVO = new DetectUserVO();
		detectUserVO.setDetectUserList(new ArrayList<>());
		detectUserVO.setReviseFieldNames(new ArrayList<>());
		return detectUserVO;
	}

	@Override
	public List<DetectUser> saveAll(List<DetectUser> detectUserList)
	{
		return this.detectUserRepository.saveAll(detectUserList);
	}
}
