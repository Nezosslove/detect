package com.gdctjt.backstage.testdetect.workoverview;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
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
	private final IProjectRegisterService taskRegisterService;

	/**
	 * @author zhangke
	 * @date 2022/3/19 11:41
	 */
	@Ignore
	@GetMapping(value = "getPersonStatistics")
	@ApiOperation(value = "我的工作概览-统计")
	public RestResult getPersonStatistics(@RequestParam(value = "status", defaultValue = "") String status)
	{
		//时间：今天
		Date date = Util.date.date();
		//时间：这周开始时间
		Date weekBegin = Util.date.beginOfWeek(date);
		//时间：这周结束时间
		Date weekEnd = Util.date.endOfWeek(date);
		//时间：这月开始时间
		Date monthBegin = Util.date.beginOfMonth(date);
		//时间：这月结束时间
		Date monthEnd = Util.date.endOfMonth(date);
		//用户Id
		String userId = getUserId();
		//获取检测人为指定用户的试验检测数据
		List<RecordReview> recordReviews = recordReviewService.findByUserIdsLike(userId);
		//试验检测对应的任务登记Id
		List<String> ids = recordReviews.stream().map(RecordReview::getTaskRegisterId).collect(Collectors.toList());
		//任务登记Id和工程名称Map
		Map<String, String> projectNameMap = taskRegisterService.findByIds(ids).stream().collect(Collectors.toMap(ProjectRegister::getId, ProjectRegister::getProjectName));
		// 未完成检测数据
		List<RecordReview> notDetectList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT, review.getStatus())).collect(Collectors.toList());
		// 未完成复核数据
		List<RecordReview> notReviewList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW, review.getStatus())).collect(Collectors.toList());
		// 本周已完成数据
		List<RecordReview> weekList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 本月已完成数据
		List<RecordReview> monthList = recordReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		//统计（数目）数据Map
		Map<String, Object> map = new HashMap<>();
		// 未完成检测数
		map.put("notDetectCount", notDetectList.size());
		// 未完成复核数
		map.put("notReviewCount",  notReviewList.size());
		// 本周已完成数
		map.put("weekCompleteCount", weekList.size());
		// 本月已完成数
		map.put("monthCompleteCount", monthList.size());
		//对应状态详情数据
		List<ProjectSummary> summaryList = new ArrayList<>();
		//个状态统计数据
		if(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT.equals(status))
		{
			// 未完成检测汇总
			Map<String, List<RecordReview>> notDetectMap = notDetectList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			for(Map.Entry<String, List<RecordReview>> entry : notDetectMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				//任务登记Id
				projectSummary.setTaskRegisterId(entry.getKey());
				//项目名称
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				//状态
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT);
				//对应的数据的数量
				projectSummary.setSummaryCount(entry.getValue().size());
				summaryList.add(projectSummary);
			}
		}
		else if(Util.blank.isBlank(status) || DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW.equals(status))
		{
			// 未完成复核汇总
			Map<String, List<RecordReview>> notReviewMap = notReviewList.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));;
			for(Map.Entry<String, List<RecordReview>> entry : notReviewMap.entrySet())
			{
				ProjectSummary projectSummary = new ProjectSummary();
				//任务登记Id
				projectSummary.setTaskRegisterId(entry.getKey());
				//项目名称
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				//对应的数据的数量
				projectSummary.setSummaryCount(entry.getValue().size());
				//状态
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
				//任务登记Id
				projectSummary.setTaskRegisterId(entry.getKey());
				//项目名称
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				//对应的数据的数量
				projectSummary.setSummaryCount(entry.getValue().size());
				//状态
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE);
				//返回这周开始和结束时间方便前端拿到跳转去试验检测工作概览明细列表（getListJson）添加查询条件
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
				//任务登记Id
				projectSummary.setTaskRegisterId(entry.getKey());
				//项目名称
				projectSummary.setProjectName(projectNameMap.getOrDefault(entry.getKey(), ""));
				//对应的数据的数量
				projectSummary.setSummaryCount(entry.getValue().size());
				//状态
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE);
				//返回这月开始和结束时间方便前端拿到跳转去试验检测工作概览明细列表（getListJson）添加查询条件
				projectSummary.setRecordDateStart(monthBegin);
				projectSummary.setRecordDateEnd(monthEnd);
				summaryList.add(projectSummary);
			}
		}
		return toListExt(summaryList, map);
	}
}
