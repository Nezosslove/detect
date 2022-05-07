package com.gdctjt.backstage.testdetect.workoverview;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 工作概览
 * @author zhangke
 * @date 2022/3/17 14:18
 */
@Api(value = "工作概览",tags = "工作概览")
@RestController
@RequestMapping("/workoverview")
@RequiredArgsConstructor
@Slf4j
public class WorkbenchController extends BackController<RecordReview>
{
	private final IRecordReviewService recordReviewService;

	/**
	 * @author zhangke
	 * @date 2022/3/19 11:41
	 */
	@Ignore
	@GetMapping(value = "getPersonStatistics")
	@ApiOperation(value = "我的工作概览")
	public RestResult getPersonStatistics()
	{
		Date date = DateUtil.date();
		Date weekBegin = DateUtil.beginOfWeek(date);
		Date weekEnd = DateUtil.endOfWeek(date);
		Date monthBegin = DateUtil.beginOfMonth(date);
		Date monthEnd = DateUtil.endOfMonth(date);
		String userId = getUserId();
		PersonOverview personOverview = new PersonOverview();
		List<RecordReview> recordReviews = recordReviewService.findByUserIdsLike(userId);
		// 未完成检测
		List<RecordReview> notDetectList = recordReviews.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT, review.getStatus())).collect(Collectors.toList());
		// 未完成复核
		List<RecordReview> notReviewList = recordReviews.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW, review.getStatus())).collect(Collectors.toList());
		// 本周已完成
		List<RecordReview> weekList = recordReviews.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 本月已完成
		List<RecordReview> monthList = recordReviews.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		// 给维度统计数量
		personOverview.setNotDetectCount(notDetectList.size());
		personOverview.setNotReviewCount(notReviewList.size());
		personOverview.setWeekCompleteCount(weekList.size());
		personOverview.setMonthCompleteCount(monthList.size());

		// 未完成检测汇总
		Map<String, List<RecordReview>> notDetectMap = notDetectList.stream().collect(Collectors.groupingBy(RecordReview::getProjectName,Collectors.toList()));
		List<ProjectSummary> notDetectSummaryList = new ArrayList<>();
		ProjectSummary projectSummary;
		for(Map.Entry<String, List<RecordReview>> entry : notDetectMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			notDetectSummaryList.add(projectSummary);
			personOverview.setNotDetectSummaryList(notDetectSummaryList);
		}
		// 未完成复核汇总
		Map<String, List<RecordReview>> notReviewMap = notReviewList.stream().collect(Collectors.groupingBy(RecordReview::getProjectName,Collectors.toList()));
		List<ProjectSummary> notReviewSummaryList = new ArrayList<>();
		for(Map.Entry<String, List<RecordReview>> entry : notReviewMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			notReviewSummaryList.add(projectSummary);
			personOverview.setNotReviewSummaryList(notReviewSummaryList);
		}
		// 本周已完成
		Map<String, List<RecordReview>> weekMap = weekList.stream().collect(Collectors.groupingBy(RecordReview::getProjectName,Collectors.toList()));
		List<ProjectSummary> weekSummaryList = new ArrayList<>();
		for(Map.Entry<String, List<RecordReview>> entry : weekMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			weekSummaryList.add(projectSummary);
			personOverview.setWeekSummaryList(weekSummaryList);
		}
		// 本月已完成
		Map<String, List<RecordReview>> monthMap = monthList.stream().collect(Collectors.groupingBy(RecordReview::getProjectName,Collectors.toList()));
		List<ProjectSummary> monthSummaryList = new ArrayList<>();
		for(Map.Entry<String, List<RecordReview>> entry : monthMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			monthSummaryList.add(projectSummary);
			personOverview.setMonthSummaryList(monthSummaryList);
		}
		return toShow(personOverview);
	}
}
