package com.gdctjt.backstage.testdetect.view;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassify;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassifyRepository;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.backstage.testdetect.projectregisterdept.IProjectRegisterDeptService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.recordreview.RecordReviewRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordReviewViewService extends BackService<RecordReviewView> implements IRecordReviewViewService
{

	private final IProjectRegisterDeptService taskRegisterDeptService;
	private final IDeptAuthorityService deptAuthorityService;
	@Override
	public Page<RecordReviewView> listJsonTable(List<String> rangDeptIdList, String equipmentNo, String userNames, String record, String review,
												String recordDateStart, String recordDateEnd, Pageable pageable)
	{
		String search = "";
		StringBuilder condition = new StringBuilder();
		//获取用户可以查看的（下属）机构Id
		List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(rangDeptIdList);
		//加入本身的所在机构Id
		rangDeptIdOriginList.addAll(rangDeptIdList);
		//去重
		List<String> rangDeptIdProcessedList = rangDeptIdOriginList.stream().distinct().collect(Collectors.toList());
		//获取机构Id对应的任务登记Id
		List<String> taskRegisterIdList = taskRegisterDeptService.findByDeptIdIn(rangDeptIdProcessedList);
		String taskRegisterIdStr = listConvertToString(taskRegisterIdList);
		//查询条件：用户所能看到的部门的任务登记Id
		condition.append("id IN ").append(taskRegisterIdStr).append(" and ");
		//查询条件：状态
		if (Util.blank.isNotBlank(equipmentNo))
		{
			condition.append("equipmentNo like '%").append(equipmentNo.trim()).append("%' and ");
		}
		//查询条件：表名称
		if (Util.blank.isNotBlank(userNames))
		{
			condition.append("userNames like '%").append(userNames.trim()).append("%' and ");
		}
		//查询条件：检测人
		if (Util.blank.isNotBlank(record))
		{
			condition.append("record like '%").append(record.trim()).append("%' and ");
		}
		//查询条件：检测人
		if (Util.blank.isNotBlank(review))
		{
			condition.append("review like '%").append(review.trim()).append("%' and ");
		}
		//查询条件：记录日期-起
		if (Util.blank.isNotBlank(recordDateStart))
		{
			String start = recordDateStart + " 00:00:00";
			condition.append("recordDate >= '").append(start).append("' and ");
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(recordDateEnd))
		{
			String end = recordDateEnd + " 23:59:59";
			condition.append("recordDate <= '").append(end).append("' and ");
		}
		Page<RecordReviewView> page = fuzzySearch(search, pageable, condition.toString(), null, null);
		return page;
	}

	//集合平铺
	private String listConvertToString(List<String> list)
	{
		//每个字符串前后补”’“
		List<String> tmp = list.stream().map(s-> "'" + s + "'").collect(Collectors.toList());
		//把集合平铺前后补圆括号(如若为空返回空集合)
		String res = Util.blank.isNotBlank(tmp) ? tmp.stream().collect(Collectors.joining(",", "(", ")")) : "('')";
		return res;
	}
}
