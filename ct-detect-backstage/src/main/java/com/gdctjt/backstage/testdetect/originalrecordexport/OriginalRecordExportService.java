package com.gdctjt.backstage.testdetect.originalrecordexport;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 原始记录导出接口
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class OriginalRecordExportService extends BackService<OriginalRecordExport> implements IOriginalRecordExportService
{

	private final OriginalRecordExportRepository originalRecordExportRepository;
	private final ITaskRegisterService taskRegisterService;
	private final IRecordReviewService recordReviewService;
	private final IRecordReviewTableService recordReviewTableService;
	private final IProjectRegisterService projectRegisterService;

	@Override
	public OriginalRecordExport getByTaskRegisterId(String taskRegisterId)
	{
		return originalRecordExportRepository.getByTaskRegisterId(taskRegisterId);
	}

	@Override
	public OriginalRecordExport saveByProjectRegister(ProjectRegister projectRegister)
	{
		OriginalRecordExport originalRecordExport = new OriginalRecordExport();
		if(Util.blank.isBlank(projectRegister))
		{
			return originalRecordExport;
		}
		originalRecordExport.setTaskRegisterId(projectRegister.getId());
		originalRecordExport.setProjectName(projectRegister.getProjectName());
		originalRecordExport.setTrustDept(projectRegister.getTrustDept());
		originalRecordExport.setTrustDate(projectRegister.getTrustDate());
		originalRecordExport.setCreateBy(projectRegister.getCreateBy());
		originalRecordExport.setCreateDate(projectRegister.getCreateDate());
		originalRecordExport = this.saveOrUpdate(originalRecordExport);
		return originalRecordExport;
	}

	@Override
	public Page<OriginalRecordExport> listJson(String projectName, String trustDept, Date trustDateStart, Date trustDateEnd, Pageable pageable)
	{
		StringBuilder condition = new StringBuilder();
		if (StrUtil.isNotBlank(projectName))
		{
			condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
		}

		if (StrUtil.isNotBlank(trustDept))
		{
			condition.append("trustDept like '%").append(trustDept.trim()).append("%' and ");
		}
		if (Util.blank.isNotBlank(trustDateStart))
		{
			condition.append("DATE_FORMAT(trustDate, '%Y-%m-%d %H:%i:%S')>='").append(trustDateStart).append("' and ");
		}
		if (Util.blank.isNotBlank(trustDateStart))
		{
			condition.append("DATE_FORMAT(trustDate, '%Y-%m-%d %H:%i:%S')<='").append(trustDateEnd).append("' and ");
		}
		return fuzzySearch("", pageable, condition.toString(), null, null);
	}

	@Override
	public OriginalRecordExport initOriginalRecordExport(String taskRegisterId)
	{

		OriginalRecordExport originalRecordExport = this.getByTaskRegisterId(taskRegisterId);
		TaskRegister taskRegister = this.taskRegisterService.getOne(taskRegisterId);
		ProjectRegister projectRegister = this.projectRegisterService.getOne(taskRegister.getProjectId());
		//20230330记录页数需要用户手动输入，如果没有录入，则导出的封面上的记录页数字段为空。
		List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterIdAndStatusOrderByRecordCode(taskRegister.getId(), DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
		List<String> recordReviewIds = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdIn(recordReviewIds);
		Map<String, List<String>> classNameAndRecordReviewIdListMap = new HashMap<>();
		for (RecordReviewTable recordReviewTable : recordReviewTableList)
		{
			List<String> recordReviewIdList = classNameAndRecordReviewIdListMap.getOrDefault(recordReviewTable.getType(), new ArrayList<>());
			recordReviewIdList.add(recordReviewTable.getRecordReviewId());
			classNameAndRecordReviewIdListMap.put(recordReviewTable.getType(), recordReviewIdList);
		}
		Set<String> classNameSet = classNameAndRecordReviewIdListMap.keySet();
		List<Date> detectDateList = new ArrayList<>();
		Integer totalPage = 1;
		for (String className : classNameSet)
		{
			List<Object> objectList = this.findByClassNameAndRecordReviewIdIn(className, classNameAndRecordReviewIdListMap.get(className));
			for (Object object : objectList)
			{
				try
				{
					Date detectDate = Util.reflect.getDate(object, "detectDate");
					if(Util.blank.isNotBlank(detectDate))
					{
						detectDateList.add(detectDate);
					}

					Integer totalPageTmp = Util.reflect.getInt(object, "totalPage");
					if(Util.blank.isNotBlank(totalPageTmp))
					{
						totalPage += totalPageTmp;
					}
				}
				catch (Exception e)
				{
					e.printStackTrace();
				}
			}
		}
		if(Util.blank.isBlank(originalRecordExport))
		{
			originalRecordExport = new OriginalRecordExport();
			originalRecordExport.setTaskRegisterId(taskRegisterId);
		}
		if(Util.blank.isBlank(originalRecordExport.getProjectName()))
		{
			originalRecordExport.setProjectName(taskRegister.getTaskRegisterName());
		}
		if(Util.blank.isBlank(originalRecordExport.getTrustDept()))
		{
			originalRecordExport.setTrustDept(projectRegister.getTrustDept());
		}

		// 排序日期
		Set<String> detectDateStrSet = new LinkedHashSet<>();
		if(Util.blank.isNotBlank(detectDateList))
		{
			detectDateList = detectDateList.stream().sorted().collect(Collectors.toList());

			for (Date detectDate : detectDateList)
			{
				String detectDateStr = DateUtil.format(detectDate, "yyyy-MM-dd");
				detectDateStrSet.add(detectDateStr);
			}
		}
		originalRecordExport.setDetectDate(detectDateStrSet.stream().collect(Collectors.joining(",")));
//		originalRecordExport.setPages(totalPage + "");
		return originalRecordExport;
	}
}
