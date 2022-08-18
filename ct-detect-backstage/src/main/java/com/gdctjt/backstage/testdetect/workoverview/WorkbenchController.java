package com.gdctjt.backstage.testdetect.workoverview;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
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
	private final IProjectRegisterService projectRegisterService;
	private final IRecordUserService recordUserService;
	private final IReviewUserService reviewUserService;
	private final IDetectUserService detectUserService;
	private final ITaskRegisterService taskRegisterService;
	/**
	 * @author zhangke
	 * @date 2022/3/19 11:41
	 */
	@Ignore
	@GetMapping(value = "getPersonStatistics")
	@ApiOperation(value = "我的工作概览-统计")
	public RestResult getPersonStatistics(@RequestParam(value = "status", defaultValue = "") String status,@RequestParam(value = "type", defaultValue = "") String type)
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
		String userName = getUserName();
		//获取检测人为指定用户的试验检测数据
		List<RecordReview> recordReviewDetects = recordReviewService.findByUserIdsLike(userId);
		//获取记录人为指定用户的试验检测数据
		List<RecordReview> recordReviewRecords = recordReviewService.findByUserIdsLike(userId);
		//获取复核人为指定用户的试验检测数据
		List<RecordReview> recordReviewReviews = recordReviewService.findByUserIdsLike(userId);

		//试验检测对应的任务登记Id
		List<String> idDetects = recordReviewDetects.stream().map(RecordReview::getTaskRegisterId).collect(Collectors.toList());
		//试验检测对应的任务登记Id
		List<String> idRecords = recordReviewRecords.stream().map(RecordReview::getTaskRegisterId).collect(Collectors.toList());
		//试验检测对应的任务登记Id
		List<String> idReviews = recordReviewReviews.stream().map(RecordReview::getTaskRegisterId).collect(Collectors.toList());

//		Map<String, List<RecordReview>> taskRegisterMapDetect = recordReviewDetects.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
//		Map<String, List<RecordReview>> taskRegisterMapRecord = recordReviewRecords.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
//		Map<String, List<RecordReview>> taskRegisterMapReview = recordReviewReviews.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));

//		//检测人任务登记Id和工程名称Map
//		Map<String, List<ProjectRegister>> projectNameMapDetect = projectRegisterService.findByIds(idDetects).stream().collect(Collectors.groupingBy(ProjectRegister::getProjectName));
//		//记录人任务登记Id和工程名称Map
//		Map<String, List<ProjectRegister>> projectNameMapRecord = projectRegisterService.findByIds(idRecords).stream().collect(Collectors.groupingBy(ProjectRegister::getProjectName));
//		//复核人任务登记Id和工程名称Map
//		Map<String, List<ProjectRegister>> projectNameMapReview = projectRegisterService.findByIds(idReviews).stream().collect(Collectors.groupingBy(ProjectRegister::getProjectName));

		// 检测本周已完成数据
		List<RecordReview> weekListDetect = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 检测本月已完成数据
		List<RecordReview> monthListDetect = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());

		// 记录本周已完成数据
		List<RecordReview> weekListRecord = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 记录本月已完成数据
		List<RecordReview> monthListRecord = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());

		// 复核本周已完成数据
		List<RecordReview> weekListReview = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		// 复核本月已完成数据
		List<RecordReview> monthListReview = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());


		//过滤未完成签名的数据
		List<RecordReview> recordReviewDetectsNot = new ArrayList<>();
		for(RecordReview recordReview:recordReviewDetects)
		{
			List<DetectUser> detectUserList = this.detectUserService.getByRecordReviewId(recordReview.getId());
			for(DetectUser detectUser:detectUserList)
			{
				if(detectUser.getUserName().equals(userName))
				{
					recordReviewDetectsNot.add(recordReview);
				}
			}
		}
		List<RecordReview> recordReviewRecordsNot = new ArrayList<>();
		for(RecordReview recordReview:recordReviewRecords)
		{
			RecordUser recordUser = this.recordUserService.getByRecordReviewId(recordReview.getId());
			if(Util.blank.isNotBlank(recordUser))
			{
				recordReviewRecordsNot.add(recordReview);
			}
		}
		List<RecordReview> recordReviewReviewsNot = new ArrayList<>();
		for(RecordReview recordReview:recordReviewReviews)
		{
			ReviewUser reviewUser = this.reviewUserService.getByRecordReviewId(recordReview.getId());
			if(Util.blank.isNotBlank(reviewUser))
			{
				recordReviewReviewsNot.add(recordReview);
			}
		}

		//统计（数目）数据Map
		Map<String, Object> map = new HashMap<>();

		int notDetectCount =  recordReviewDetectsNot.size()+recordReviewRecordsNot.size()+recordReviewReviewsNot.size();
		int weekCompleteCount = weekListDetect.size()+weekListRecord.size()+weekListReview.size();
		int monthCompleteCount = monthListDetect.size()+monthListRecord.size()+monthListReview.size();
//		// 未完成工作数
//		map.put("notDetectCount",notDetectCount);
//		// 本周已完成数
//		map.put("weekCompleteCount", weekCompleteCount);
//		// 本月已完成数
//		map.put("monthCompleteCount", monthCompleteCount);
		//当传的status和type为空值
		List<Summary>  statusList = new ArrayList<>();
		List<Summary>  typeList = new ArrayList<>();
		if(notDetectCount!=0)
		{
			Summary summary = new Summary();
			summary.setSummaryName(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
			summary.setSummaryCount(notDetectCount);
			if(recordReviewRecordsNot.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_RECORD);
				summary1.setSummaryCount(recordReviewRecordsNot.size());
				typeList.add(summary1);
			}
			if(recordReviewDetectsNot.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_DETECT);
				summary1.setSummaryCount(recordReviewDetectsNot.size());
				typeList.add(summary1);
			}
			if(recordReviewReviewsNot.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_REVIEW);
				summary1.setSummaryCount(recordReviewReviewsNot.size());
				typeList.add(summary1);
			}
			summary.setSummaryList(typeList);
			statusList.add(summary);
		}
		if(weekCompleteCount!=0)
		{
			Summary summary = new Summary();
			summary.setSummaryName(DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE);
			summary.setSummaryCount(notDetectCount);
			if(weekListRecord.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_RECORD);
				summary1.setSummaryCount(weekListRecord.size());
				typeList.add(summary1);
			}
			if(weekListDetect.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_DETECT);
				summary1.setSummaryCount(weekListDetect.size());
				typeList.add(summary1);
			}
			if(weekListReview.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_REVIEW);
				summary1.setSummaryCount(weekListReview.size());
				typeList.add(summary1);
			}
			summary.setSummaryList(typeList);
			statusList.add(summary);
		}
		if(monthCompleteCount!=0)
		{
			Summary summary = new Summary();
			summary.setSummaryName(DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE);
			summary.setSummaryCount(notDetectCount);
			if(monthListRecord.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_RECORD);
				summary1.setSummaryCount(monthListRecord.size());
				typeList.add(summary1);
			}
			if(monthListDetect.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_DETECT);
				summary1.setSummaryCount(monthListDetect.size());
				typeList.add(summary1);
			}
			if(monthListReview.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setSummaryName(DetectConstant.RECORD_REVIEW_TYPE_REVIEW);
				summary1.setSummaryCount(monthListReview.size());
				typeList.add(summary1);
			}
			summary.setSummaryList(typeList);
			statusList.add(summary);
		}
		map.put("statusList", statusList);
		if(Util.blank.isBlank(status)&&Util.blank.isBlank(type))
		{
			if(monthCompleteCount != 0)
			{
				status = DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE;
				if(weekCompleteCount != 0)
				{
					status = DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE;
					if(notDetectCount != 0)
					{
						status = DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK;
					}
				}
			}
		}

		if(Util.blank.isBlank(status)&&Util.blank.isBlank(type))
		{
			if(monthCompleteCount!=0)
			{
				status = DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE;
				if(monthListReview.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_REVIEW;
				}
				if(monthListDetect.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_DETECT;
				}
				if(monthListRecord.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_RECORD;
				}
			}
			if(weekCompleteCount!=0)
			{
				status = DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE;
				if(weekListReview.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_REVIEW;
				}
				if(weekListDetect.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_DETECT;
				}
				if(weekListRecord.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_RECORD;
				}
			}
			if(notDetectCount!=0)
			{
				status = DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK;
				if(recordReviewReviewsNot.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_REVIEW;
				}
				if(recordReviewDetectsNot.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_DETECT;
				}
				if(recordReviewRecordsNot.size()!=0)
				{
					type = DetectConstant.RECORD_REVIEW_TYPE_RECORD;
				}
			}
		}
		//对应状态详情数据
		List<ProjectSummary> summaryList = new ArrayList<>();
		//个状态统计数据
		if(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK.equals(status))
		{
			List<ProjectRegister> projectRegisterList = new ArrayList<>();
			Map<String, List<RecordReview>> taskRegisterMap = new HashMap<>();
			if(DetectConstant.RECORD_REVIEW_TYPE_DETECT.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idDetects);
				taskRegisterMap = recordReviewDetectsNot.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			else if(DetectConstant.RECORD_REVIEW_TYPE_REVIEW.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idReviews);
				taskRegisterMap = recordReviewReviewsNot.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			else if(DetectConstant.RECORD_REVIEW_TYPE_RECORD.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idRecords);
				taskRegisterMap = recordReviewRecordsNot.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			for(ProjectRegister projectRegister:projectRegisterList)
			{
				long sum = 0;
				List<TaskSummary> taskSummaryList = new ArrayList<>();
				ProjectSummary projectSummary = new ProjectSummary();
				//项目名称
				projectSummary.setProjectName(projectRegister.getProjectName());
				projectSummary.setProjectId(projectRegister.getId());
				//状态
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
				//对应的数据的数量
				List<TaskRegister> taskRegisterList = this.taskRegisterService.findByProjectRegisterId(projectRegister.getId());
				for(TaskRegister taskRegister:taskRegisterList)
				{
					TaskSummary taskSummary = new TaskSummary();
					List<RecordReview> recordReviewList = taskRegisterMap.getOrDefault(taskRegister.getId(),new ArrayList<>());
					//项目名称
					taskSummary.setTaskName(taskRegister.getTaskName());
					taskSummary.setTaskRegisterId(taskRegister.getId());
					//状态
					taskSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
					sum = sum+recordReviewList.size();
					taskSummary.setSummaryCount(recordReviewList.size());
					taskSummaryList.add(taskSummary);
				}
				projectSummary.setSummaryCount(sum);
				projectSummary.setTaskSummaryList(taskSummaryList);
				summaryList.add(projectSummary);
			}
		}
		else if(DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE.equals(status))
		{
			List<ProjectRegister> projectRegisterList = new ArrayList<>();
			Map<String, List<RecordReview>> weekMap = new HashMap<>();
			if(DetectConstant.RECORD_REVIEW_TYPE_DETECT.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idDetects);
				weekMap = weekListDetect.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			else if(DetectConstant.RECORD_REVIEW_TYPE_REVIEW.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idReviews);
				weekMap = weekListReview.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			else if(DetectConstant.RECORD_REVIEW_TYPE_RECORD.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idRecords);
				weekMap = weekListRecord.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			for(ProjectRegister projectRegister:projectRegisterList)
			{
				long sum = 0;
				List<TaskSummary> taskSummaryList = new ArrayList<>();
				ProjectSummary projectSummary = new ProjectSummary();
				//项目名称
				projectSummary.setProjectName(projectRegister.getProjectName());
				projectSummary.setProjectId(projectRegister.getId());
				//状态
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
				//对应的数据的数量
				List<TaskRegister> taskRegisterList = this.taskRegisterService.findByProjectRegisterId(projectRegister.getId());

				for(TaskRegister taskRegister:taskRegisterList)
				{
					TaskSummary taskSummary = new TaskSummary();
					List<RecordReview> recordReviewList = new ArrayList<>();
					recordReviewList =  weekMap.getOrDefault(taskRegister.getId(),new ArrayList<>());
					//项目名称
					taskSummary.setTaskName(taskRegister.getTaskName());
					taskSummary.setTaskRegisterId(taskRegister.getId());
					//状态
					taskSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
					sum = sum+recordReviewList.size();
					taskSummary.setSummaryCount(recordReviewList.size());
					taskSummaryList.add(taskSummary);
				}
				projectSummary.setSummaryCount(sum);
				projectSummary.setTaskSummaryList(taskSummaryList);
				summaryList.add(projectSummary);
			}

		}
		else if(DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE.equals(status))
		{
			List<ProjectRegister> projectRegisterList = new ArrayList<>();
			Map<String, List<RecordReview>> monthMap = new HashMap<>();
			if(DetectConstant.RECORD_REVIEW_TYPE_DETECT.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idDetects);
				monthMap = monthListDetect.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			else if(DetectConstant.RECORD_REVIEW_TYPE_REVIEW.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idReviews);
				monthMap = monthListReview.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			else if(DetectConstant.RECORD_REVIEW_TYPE_RECORD.equals(type))
			{
				projectRegisterList = projectRegisterService.findByIds(idRecords);
				monthMap = monthListRecord.stream().collect(Collectors.groupingBy(RecordReview::getTaskRegisterId,Collectors.toList()));
			}
			for(ProjectRegister projectRegister:projectRegisterList)
			{
				long sum = 0;
				List<TaskSummary> taskSummaryList = new ArrayList<>();
				ProjectSummary projectSummary = new ProjectSummary();
				//项目名称
				projectSummary.setProjectName(projectRegister.getProjectName());
				projectSummary.setProjectId(projectRegister.getId());
				//状态
				projectSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
				//对应的数据的数量
				List<TaskRegister> taskRegisterList = this.taskRegisterService.findByProjectRegisterId(projectRegister.getId());

				for(TaskRegister taskRegister:taskRegisterList)
				{
					TaskSummary taskSummary = new TaskSummary();
					List<RecordReview> recordReviewList = new ArrayList<>();
					recordReviewList =  monthMap.getOrDefault(taskRegister.getId(),new ArrayList<>());
					//项目名称
					taskSummary.setTaskName(taskRegister.getTaskName());
					taskSummary.setTaskRegisterId(taskRegister.getId());
					//状态
					taskSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
					sum = sum+recordReviewList.size();
					taskSummary.setSummaryCount(recordReviewList.size());
					taskSummaryList.add(taskSummary);
				}
				projectSummary.setSummaryCount(sum);
				projectSummary.setTaskSummaryList(taskSummaryList);
				summaryList.add(projectSummary);
			}

		}
		return toListExt(summaryList, map);
	}
}
