package com.gdctjt.backstage.testdetect.workoverview;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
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
import com.gdctjt.core.constants.Constant;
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
	private final RecordReviewTableRepository recordReviewTableRepository;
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
		List<RecordReview> recordReviewRecords = recordReviewService.findByRecordUserId(userId);
		//获取复核人为指定用户的试验检测数据
		List<RecordReview> recordReviewReviews = recordReviewService.findByReviewUserId(userId);

		//试验检测对应的任务登记Id
		List<String> idDetects = recordReviewDetects.stream().map(RecordReview::getProjectId).collect(Collectors.toList());
		//试验检测对应的任务登记Id
		List<String> idRecords = recordReviewRecords.stream().map(RecordReview::getProjectId).collect(Collectors.toList());
		//试验检测对应的任务登记Id
		List<String> idReviews = recordReviewReviews.stream().map(RecordReview::getProjectId).collect(Collectors.toList());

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
		List<String> weekListDetectId = weekListDetect.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> weekListDetectIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(weekListDetectId,"正常",Constant.operate.YES);

		// 检测本月已完成数据
		List<RecordReview> monthListDetect = recordReviewDetects.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		List<String> monthListDetectId = monthListDetect.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> monthListDetectIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(monthListDetectId,"正常",Constant.operate.YES);

		// 记录本周已完成数据
		List<RecordReview> weekListRecord = recordReviewRecords.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		List<String> weekListRecordId = weekListRecord.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> weekListRecordIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(weekListRecordId,"正常",Constant.operate.YES);

		// 记录本月已完成数据
		List<RecordReview> monthListRecord = recordReviewRecords.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		List<String> monthListRecordId = monthListRecord.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> monthListRecordIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(monthListRecordId,"正常",Constant.operate.YES);

		// 复核本周已完成数据
		List<RecordReview> weekListReview = recordReviewReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(weekBegin) && review.getRecordDate().before(weekEnd)).collect(Collectors.toList());
		List<String> weekListReviewId = weekListReview.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> weekListReviewIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(weekListReviewId,"正常",Constant.operate.YES);

		// 复核本月已完成数据
		List<RecordReview> monthListReview = recordReviewReviews.stream().filter(review -> Util.str.equals(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE, review.getStatus())
				&& review.getRecordDate().after(monthBegin) && review.getRecordDate().before(monthEnd)).collect(Collectors.toList());
		List<String> monthListReviewId = monthListReview.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> monthListReviewIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(monthListReviewId,"正常",Constant.operate.YES);


		//过滤未完成签名的数据
		List<RecordReview> recordReviewDetectsNot = new ArrayList<>();
		for(RecordReview recordReview:recordReviewDetects)
		{
			List<DetectUser> detectUserList = this.detectUserService.getByRecordReviewId(recordReview.getId());
			if(Util.blank.isBlank(detectUserList))
			{
				recordReviewDetectsNot.add(recordReview);
			}
			else
			{
				boolean flag = false;
				for(DetectUser detectUser:detectUserList)
				{
					if(detectUser.getUserId().equals(userId))
					{
						flag = true;
						break;
					}
					else
					{
						flag = false;
					}
				}
				if(!flag)
				{
					recordReviewDetectsNot.add(recordReview);
				}
			}
		}
		List<String> recordReviewDetectsNotId = recordReviewDetectsNot.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewDetectsNotIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewDetectsNotId,"正常",Constant.operate.YES);
		//没有签名的记录人
		List<RecordReview> recordReviewRecordsNot = new ArrayList<>();
		for(RecordReview recordReview:recordReviewRecords)
		{
			List<RecordUser> recordUserList = this.recordUserService.getByRecordReviewId(recordReview.getId());
			if(Util.blank.isBlank(recordUserList))
			{
				recordReviewRecordsNot.add(recordReview);
			}
		}
		List<String> recordReviewRecordsNotId = recordReviewRecordsNot.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewRecordsNotIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewRecordsNotId,"正常",Constant.operate.YES);
		//没有签名的复核人
		List<RecordReview> recordReviewReviewsNot = new ArrayList<>();
		for(RecordReview recordReview:recordReviewReviews)
		{
			List<ReviewUser> reviewUserList = this.reviewUserService.getByRecordReviewId(recordReview.getId());
			if(Util.blank.isBlank(reviewUserList))
			{
				recordReviewReviewsNot.add(recordReview);
			}
		}
		List<String> recordReviewReviewsNotId = recordReviewReviewsNot.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewReviewsNotIdTable = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewReviewsNotId,"正常",Constant.operate.YES);

		//统计（数目）数据Map
		Map<String, Object> map = new HashMap<>();

		int notDetectCount =  recordReviewDetectsNotIdTable.size()+recordReviewRecordsNotIdTable.size()+recordReviewReviewsNotIdTable.size();
		int weekCompleteCount = weekListDetectIdTable.size()+weekListRecordIdTable.size()+weekListReviewIdTable.size();
		int monthCompleteCount = monthListDetectIdTable.size()+monthListRecordIdTable.size()+monthListReviewIdTable.size();
//		// 未完成工作数
//		map.put("notDetectCount",notDetectCount);
//		// 本周已完成数
//		map.put("weekCompleteCount", weekCompleteCount);
//		// 本月已完成数
//		map.put("monthCompleteCount", monthCompleteCount);
		//当传的status和type为空值
		List<Summary>  statusList = new ArrayList<>();
//		List<Summary>  typeList = new ArrayList<>();
		if(notDetectCount!=0)
		{
			List<Summary>  typeList = new ArrayList<>();
			Summary summary = new Summary();
			summary.setName(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
			summary.setCount(notDetectCount);
			if(recordReviewRecordsNotIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_RECORD);
				summary1.setCount(recordReviewRecordsNotIdTable.size());
				typeList.add(summary1);
			}
			if(recordReviewDetectsNotIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_DETECT);
				summary1.setCount(recordReviewDetectsNotIdTable.size());
				typeList.add(summary1);
			}
			if(recordReviewReviewsNotIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_REVIEW);
				summary1.setCount(recordReviewReviewsNotIdTable.size());
				typeList.add(summary1);
			}
			summary.setChildren(typeList);
			statusList.add(summary);
		}
		if(weekCompleteCount!=0)
		{
			List<Summary>  typeList = new ArrayList<>();
			Summary summary = new Summary();
			summary.setName(DetectConstant.RECORD_REVIEW_STATUS_WEEK_COMPLETE);
			summary.setCount(weekCompleteCount);
			if(weekListRecordIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_RECORD);
				summary1.setCount(weekListRecordIdTable.size());
				typeList.add(summary1);
			}
			if(weekListDetectIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_DETECT);
				summary1.setCount(weekListDetectIdTable.size());
				typeList.add(summary1);
			}
			if(weekListReviewIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_REVIEW);
				summary1.setCount(weekListReviewIdTable.size());
				typeList.add(summary1);
			}
			summary.setChildren(typeList);
			statusList.add(summary);
		}
		if(monthCompleteCount!=0)
		{
			List<Summary>  typeList = new ArrayList<>();
			Summary summary = new Summary();
			summary.setName(DetectConstant.RECORD_REVIEW_STATUS_MONTH_COMPLETE);
			summary.setCount(monthCompleteCount);
			if(monthListRecordIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_RECORD);
				summary1.setCount(monthListRecordIdTable.size());
				typeList.add(summary1);
			}
			if(monthListDetectIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_DETECT);
				summary1.setCount(monthListDetectIdTable.size());
				typeList.add(summary1);
			}
			if(monthListReviewIdTable.size()!=0)
			{
				Summary summary1 = new Summary();
				summary1.setName(DetectConstant.RECORD_REVIEW_TYPE_REVIEW);
				summary1.setCount(monthListReviewIdTable.size());
				typeList.add(summary1);
			}
			summary.setChildren(typeList);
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
				List<TaskRegister> taskRegisterList = this.taskRegisterService.findByProjectId(projectRegister.getId());
				for(TaskRegister taskRegister:taskRegisterList)
				{
					TaskSummary taskSummary = new TaskSummary();
					List<RecordReview> recordReviewList = taskRegisterMap.getOrDefault(taskRegister.getId(),new ArrayList<>());
					//项目名称
					taskSummary.setTaskRegisterName(taskRegister.getTaskRegisterName());
					taskSummary.setTaskRegisterId(taskRegister.getId());
					//状态
					taskSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
					List<String> recordReviewReviewsId = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
					List<RecordReviewTable> recordReviewTableList = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewReviewsId,"正常",Constant.operate.YES);
					sum = sum+recordReviewTableList.size();
					taskSummary.setCount(recordReviewTableList.size());

					taskSummaryList.add(taskSummary);
				}
				projectSummary.setCount(sum);
				projectSummary.setChildren(taskSummaryList);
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
				List<TaskRegister> taskRegisterList = this.taskRegisterService.findByProjectId(projectRegister.getId());

				for(TaskRegister taskRegister:taskRegisterList)
				{
					TaskSummary taskSummary = new TaskSummary();
					List<RecordReview> recordReviewList = new ArrayList<>();
					recordReviewList =  weekMap.getOrDefault(taskRegister.getId(),new ArrayList<>());
					//项目名称
					taskSummary.setTaskRegisterName(taskRegister.getTaskRegisterName());
					taskSummary.setTaskRegisterId(taskRegister.getId());
					//状态
					taskSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
					List<String> recordReviewReviewsId = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
					List<RecordReviewTable> recordReviewTableList = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewReviewsId,"正常",Constant.operate.YES);
					sum = sum+recordReviewTableList.size();
					taskSummary.setCount(recordReviewTableList.size());
					taskSummaryList.add(taskSummary);
				}
				projectSummary.setCount(sum);
				projectSummary.setChildren(taskSummaryList);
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
				List<TaskRegister> taskRegisterList = this.taskRegisterService.findByProjectId(projectRegister.getId());

				for(TaskRegister taskRegister:taskRegisterList)
				{
					TaskSummary taskSummary = new TaskSummary();
					List<RecordReview> recordReviewList = new ArrayList<>();
					recordReviewList =  monthMap.getOrDefault(taskRegister.getId(),new ArrayList<>());
					//项目名称
					taskSummary.setTaskRegisterName(taskRegister.getTaskRegisterName());
					taskSummary.setTaskRegisterId(taskRegister.getId());
					//状态
					taskSummary.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_WORK);
					List<String> recordReviewReviewsId = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
					List<RecordReviewTable> recordReviewTableList = this.recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewReviewsId,"正常",Constant.operate.YES);
					sum = sum+recordReviewTableList.size();
					taskSummary.setCount(recordReviewTableList.size());
					taskSummaryList.add(taskSummary);
				}
				projectSummary.setCount(sum);
				projectSummary.setChildren(taskSummaryList);
				summaryList.add(projectSummary);
			}

		}
		return toListExt(summaryList, map);
	}
}
