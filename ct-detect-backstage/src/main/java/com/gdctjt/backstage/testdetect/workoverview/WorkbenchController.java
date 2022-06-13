package com.gdctjt.backstage.testdetect.workoverview;

import cn.hutool.core.util.StrUtil;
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
import org.springframework.web.bind.annotation.RestController;

import java.util.*;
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
	private final ITaskRegisterService taskRegisterService;

	/**
	 * @author zhangke
	 * @date 2022/3/19 11:41
	 */
	@Ignore
	@GetMapping(value = "getPersonStatistics")
	@ApiOperation(value = "我的工作概览-统计")
	public RestResult getPersonStatistics(String status)
	{
		Date date = Util.date.date();
		Date weekBegin = Util.date.beginOfWeek(date);
		Date weekEnd = Util.date.endOfWeek(date);
		Date monthBegin = Util.date.beginOfMonth(date);
		Date monthEnd = Util.date.endOfMonth(date);
		String userId = getUserId();
		List<RecordReview> recordReviews = recordReviewService.findByUserIdsLike(userId);
		List<String> ids = recordReviews.stream().map(RecordReview::getTaskRegisterId).collect(Collectors.toList());
		Map<String, String> projectNameMap = taskRegisterService.findByIds(ids).stream().collect(Collectors.toMap(TaskRegister::getId, TaskRegister::getProjectName));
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
		Map<String, Object> map = new HashMap<>();
		map.put("notDetectCount", notDetectList.size());
		map.put("notReviewCount",  notReviewList.size());
		map.put("weekCompleteCount", weekList.size());
		map.put("monthCompleteCount", monthList.size());

		List<ProjectSummary> summaryList = new ArrayList<>();

		if(StrUtil.isBlank(status) || StrUtil.equals(status, "未完成检测"))
		{
			// 未完成检测汇总
			Map<String, List<RecordReview>> notDetectMap = notDetectList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : notDetectMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setStatus("未完成检测");
				projectSummary.setSummaryCount(entry.getValue().size());
				summaryList.add(projectSummary);
			}
		}
		else if(StrUtil.equals(status, "未完成复核"))
		{
			// 未完成复核汇总
			Map<String, List<RecordReview>> notReviewMap = notReviewList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));;
			for(Map.Entry<String, List<RecordReview>> entry : notReviewMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setSummaryCount(entry.getValue().size());
				projectSummary.setStatus("未完成复核");
				summaryList.add(projectSummary);
			}
		}
		else if(StrUtil.equals(status, "本周已完成"))
		{
			// 本周已完成
			Map<String, List<RecordReview>> weekMap = weekList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : weekMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setSummaryCount(entry.getValue().size());
				projectSummary.setStatus("本周已完成");
				projectSummary.setRecordDateStart(weekBegin);
				projectSummary.setRecordDateEnd(weekEnd);
				summaryList.add(projectSummary);
			}
		}
		else if(StrUtil.equals(status, "本月已完成"))
		{
			// 本月已完成
			Map<String, List<RecordReview>> monthMap = monthList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : monthMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				projectSummary.setTaskRegisterId(entry.getKey());
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				projectSummary.setSummaryCount(entry.getValue().size());
				projectSummary.setStatus("本月已完成");
				projectSummary.setRecordDateStart(monthBegin);
				projectSummary.setRecordDateEnd(monthEnd);
				summaryList.add(projectSummary);
			}
		}
		return toListExt(summaryList, map);
	}
}
