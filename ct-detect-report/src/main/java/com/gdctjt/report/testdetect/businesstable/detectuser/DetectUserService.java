package com.gdctjt.report.testdetect.businesstable.detectuser;

import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.report.common.CommonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class DetectUserService extends BaseService<DetectUser> implements IDetectUserService
{
	private final DetectUserRepository detectUserRepository;
	private final CommonService commonService;

	@Override
	public Map<Integer, List<byte[]>> getSignData(String busKey)
	{
		List<DetectUser> detectUserList = detectUserRepository.findByBusKey(busKey);
		if(Util.blank.isNotBlank(detectUserList))
		{
			List<String> signSessionIdList = detectUserList.stream().map(DetectUser::getSignSessionId).collect(Collectors.toList());
			Map<String, List<byte[]>> dataMap = commonService.getImagesMap(signSessionIdList);
			//按查找出的用户顺序返回电子签名的顺序
			Map<Integer, List<byte[]>> map = new LinkedHashMap<>();
			int i = 0;
			for(DetectUser detectUser : detectUserList)
			{
				map.put(i++, dataMap.get(detectUser.getSignSessionId()));
			}
			return map;
		}
		return new HashMap<>();
	}
}
