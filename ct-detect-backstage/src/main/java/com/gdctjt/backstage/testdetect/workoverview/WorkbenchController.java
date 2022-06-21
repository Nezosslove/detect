package com.gdctjt.backstage.testdetect.workoverview;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 工作概览
 * @author zhangke
 * @date 2022/3/17 14:18
 */
@Api(value = "app工作概览",tags = "app工作概览")
@RestController
@RequestMapping("/workoverview")
@RequiredArgsConstructor
@Slf4j
public class WorkbenchController extends BackController<RecordReview>
{
	private final IRecordReviewService recordReviewService;
	private final ITaskRegisterService taskRegisterService;

	/**
	 * @author zhangke
	 * @date 2022/3/19 11:41
	 */
	@Ignore
	@GetMapping(value = "getPersonStatistics")
	@ApiOperation(value = "我的工作概览-统计")
	public RestResult getPersonStatistics(@RequestParam(value = "status", defaultValue = "") String status)
	{
		Date date = Util.date.date();
		Date weekBegin = Util.date.beginOfWeek(date);
		Date weekEnd = Util.date.endOfWeek(date);
		Date monthBegin = Util.date.beginOfMonth(date);
		Date monthEnd = Util.date.endOfMonth(date);
		String userId = getUserId();
		//获取检测人为指定用户的试验检测数据
		List<RecordReview> recordReviews = recordReviewService.findByUserIdsLike(userId);
		//试验检测对应的人物登记Id
		List<String> ids = recordReviews.stream().map(RecordReview::getTaskRegisterId).collect(Collectors.toList());
		//任务登记Id和工程名称Map
		Map<String, String> projectNameMap = taskRegisterService.findByIds(ids).stream().collect(Collectors.toMap(TaskRegister::getId, TaskRegister::getProjectName));
		// 未完成检测
		List<RecordReview> notDetectList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT, review.getStatus())).collect(Collectors.toList());
		// 未完成复核
		List<RecordReview> notReviewList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW, review.getStatus())).collect(Collectors.toList());
		// 本周已完成
		List<RecordReview> weekList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 本月已完成
		List<RecordReview> monthList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		Map<String, Object> map = new HashMap<>();
		// 未完成检测数
		map.put("notDetectCount", notDetectList.size());
		// 未完成复核数
		map.put("notReviewCount",  notReviewList.size());
		// 本周已完成数
		map.put("weekCompleteCount", weekList.size());
		// 本月已完成数
		map.put("monthCompleteCount", monthList.size());

		List<ProjectSummary> summaryList = new ArrayList<>();
		//个状态统计数据
		if(Util.blank.isBlank(status) || DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT.equals(status))
		{
			// 未完成检测汇总
			Map<String, List<RecordReview>> notDetectMap = notDetectList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : notDetectMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT);
				projectSummary.setSummaryCount(entry.getValue().size());
				summaryList.add(projectSummary);
			}
		}
		else if(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW.equals(status))
		{
			// 未完成复核汇总
			Map<String, List<RecordReview>> notReviewMap = notReviewList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));;
			for(Map.Entry<String, List<RecordReview>> entry : notReviewMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setSummaryCount(entry.getValue().size());
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW);
				summaryList.add(projectSummary);
			}
		}
		else if(DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE.equals(status))
		{
			// 本周已完成
			Map<String, List<RecordReview>> weekMap = weekList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : weekMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setSummaryCount(entry.getValue().size());
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE);
				projectSummary.setRecordDateStart(weekBegin);
				projectSummary.setRecordDateEnd(weekEnd);
				summaryList.add(projectSummary);
			}
		}
		else if(DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE.equals(status))
		{
			// 本月已完成
			Map<String, List<RecordReview>> monthMap = monthList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : monthMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setSummaryCount(entry.getValue().size());
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE);
				projectSummary.setRecordDateStart(monthBegin);
				projectSummary.setRecordDateEnd(monthEnd);
				summaryList.add(projectSummary);
			}
		}
		return toListExt(summaryList, map);
	}
}
