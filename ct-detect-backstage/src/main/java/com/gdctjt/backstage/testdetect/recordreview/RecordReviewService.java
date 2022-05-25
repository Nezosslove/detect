package com.gdctjt.backstage.testdetect.recordreview;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 记录与复核接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordReviewService extends BackService<RecordReview> implements IRecordReviewService
{

	private final RecordReviewRepository recordReviewRepository;
	@Override
	public Page<RecordReview> listJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
									   Date recordDateStart, Date recordDateEnd, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		if (StrUtil.isNotBlank(taskRegisterId))
		{
			condition.append("taskRegisterId = '").append(taskRegisterId.trim()).append("' and ");
		}
		if (StrUtil.isNotBlank(recordCode))
		{
			condition.append("recordCode like '%").append(recordCode.trim()).append("%' and ");
		}
		if (StrUtil.isNotBlank(status))
		{
			List<String> list = StrUtil.split(status, ',');
			condition.append("status in ('").append(StrUtil.join("','", list)).append("') and ");
		}
		if (StrUtil.isNotBlank(tableName))
		{
			condition.append("tableName like '%").append(tableName.trim()).append("%' and ");
		}
		if (StrUtil.isNotBlank(userNames))
		{
			condition.append("userNames like '%").append(userNames.trim()).append("%' and ");
		}
		if (ObjectUtil.isNotNull(recordDateStart))
		{
			condition.append("DATE_FORMAT(recordDate,'%Y-%m-%d') >= '").append(DateUtil.format(recordDateStart, "yyyy-MM-dd")).append("' and ");
		}
		if (ObjectUtil.isNotNull(recordDateEnd))
		{
			condition.append("DATE_FORMAT(recordDate,'%Y-%m-%d') >= '").append(DateUtil.format(recordDateEnd, "yyyy-MM-dd")).append("' and ");
		}
		return fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public List<RecordReview> findByUserIdsLike(String userId)
	{
		return recordReviewRepository.findByUserIdsLike(userId);
	}
}
