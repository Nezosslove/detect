package com.gdctjt.backstage.testdetect.workoverview;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.testcheck.ITestCheckService;
import com.gdctjt.backstage.testdetect.testcheck.TestCheck;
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
public class WorkbenchController extends BackController<TestCheck>
{
	private final ITestCheckService testCheckService;

	/**
	 * @author zhangke
	 * @date 2022/3/19 11:41
	 */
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
		List<TestCheck> testChecks = testCheckService.findByUserIdsLike(userId);
		// 未完成检测
		List<TestCheck> notDetectList = testChecks.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT, review.getStatus())).collect(Collectors.toList());
		// 未完成复核
		List<TestCheck> notReviewList = testChecks.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW, review.getStatus())).collect(Collectors.toList());
		// 本周已完成
		List<TestCheck> weekList = testChecks.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 本月已完成
		List<TestCheck> monthList = testChecks.stream().filter(review -> StrUtil.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		// 给维度统计数量
		personOverview.setNotDetectCount(notDetectList.size());
		personOverview.setNotReviewCount(notReviewList.size());
		personOverview.setWeekCompleteCount(weekList.size());
		personOverview.setMonthCompleteCount(monthList.size());

		// 未完成检测汇总
		Map<String, List<TestCheck>> notDetectMap = notDetectList.stream().collect(Collectors.groupingBy(TestCheck::getProjectName,Collectors.toList()));
		List<ProjectSummary> notDetectSummaryList = new ArrayList<>();
		ProjectSummary projectSummary;
		for(Map.Entry<String, List<TestCheck>> entry : notDetectMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			notDetectSummaryList.add(projectSummary);
			personOverview.setNotDetectSummaryList(notDetectSummaryList);
		}
		// 未完成复核汇总
		Map<String, List<TestCheck>> notReviewMap = notReviewList.stream().collect(Collectors.groupingBy(TestCheck::getProjectName,Collectors.toList()));
		List<ProjectSummary> notReviewSummaryList = new ArrayList<>();
		for(Map.Entry<String, List<TestCheck>> entry : notReviewMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			notReviewSummaryList.add(projectSummary);
			personOverview.setNotReviewSummaryList(notReviewSummaryList);
		}
		// 本周已完成
		Map<String, List<TestCheck>> weekMap = weekList.stream().collect(Collectors.groupingBy(TestCheck::getProjectName,Collectors.toList()));
		List<ProjectSummary> weekSummaryList = new ArrayList<>();
		for(Map.Entry<String, List<TestCheck>> entry : weekMap.entrySet())
		{
			projectSummary = new ProjectSummary();
			projectSummary.setProjectName(entry.getKey());
			projectSummary.setSummaryCount(entry.getValue().size());
			weekSummaryList.add(projectSummary);
			personOverview.setWeekSummaryList(weekSummaryList);
		}
		// 本月已完成
		Map<String, List<TestCheck>> monthMap = monthList.stream().collect(Collectors.groupingBy(TestCheck::getProjectName,Collectors.toList()));
		List<ProjectSummary> monthSummaryList = new ArrayList<>();
		for(Map.Entry<String, List<TestCheck>> entry : monthMap.entrySet())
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
