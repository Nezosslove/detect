package com.gdctjt.report.testdetect.businesstable.recorduser;

import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.report.common.CommonService;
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
public class RecordUserService extends BaseService<RecordUser> implements IRecordUserService
{
	private final RecordUserRepository recordUserRepository;
	private final CommonService commonService;

	@Override
	public List<byte[]> getSignData(String busKey)
	{
		RecordUser recordUser = recordUserRepository.findTopByBusKey(busKey);
		if(Util.blank.isNotBlank(recordUser))
		{
			return commonService.getImages(recordUser.getSignSessionId());
		}
		return new ArrayList<>();
	}

	@Override
	public RecordUser getRecordUser(String busKey)
	{
		RecordUser recordUser = recordUserRepository.findTopByBusKey(busKey);
		return recordUser;
	}
}
