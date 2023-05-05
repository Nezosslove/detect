package com.gdctjt.backstage.testdetect.view;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.util.StrUtil;
import cn.hutool.db.PageResult;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassify;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassifyRepository;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCodeRepository;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.testdetect.projectregisterdept.IProjectRegisterDeptService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.recordreview.RecordReviewRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordReviewViewService  implements IRecordReviewViewService
{

	private final IProjectRegisterDeptService taskRegisterDeptService;
	private final IDeptAuthorityService deptAuthorityService;
	private final RecordReviewViewRepository recordReviewViewRepository;
	@Override
	public Page<RecordReviewView> listJsonTable(List<String> rangDeptIdList, String equipmentNo, String userNames, String record, String review,
												String detectDateStart, String detectDateEnd,Pageable  pageable)
	{
		if (Util.blank.isNotBlank(detectDateStart))
		{
			detectDateStart = detectDateStart + " 00:00:00";
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(detectDateEnd))
		{
			detectDateEnd = detectDateEnd + " 23:59:59";
		}
		//获取用户可以查看的（下属）机构Id
		List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(rangDeptIdList);
		//加入本身的所在机构Id
		rangDeptIdOriginList.addAll(rangDeptIdList);
		//去重
		List<String> rangDeptIdProcessedList = rangDeptIdOriginList.stream().distinct().collect(Collectors.toList());
		//获取机构Id对应的任务登记Id
		List<String> taskRegisterIdList = taskRegisterDeptService.findByDeptIdIn(rangDeptIdProcessedList);
		String taskRegisterIdStr = listConvertToString(taskRegisterIdList);

		Page<Object[]> page = recordReviewViewRepository.findByHql(taskRegisterIdList,equipmentNo,userNames,record,review,detectDateStart,detectDateEnd,pageable);


		//转为相应实体
		List<RecordReviewView> resultList = convertToRecordReviewView(page.getContent());
		return new PageImpl<>(resultList, pageable, page.getTotalElements());
	}

	@Override
	public Page<RecordReviewView> listRecordReviewTable(String projectName, String deptName, String taskRegisterName, String tableName, String recordCode, String detectDateStart, String detectDateEnd, String equipmentNo, String userNames, Pageable pageable) {
		if (Util.blank.isNotBlank(detectDateStart))
		{
			detectDateStart = detectDateStart + " 00:00:00";
		}
		//查询条件：记录日期-止
		if (Util.blank.isNotBlank(detectDateEnd))
		{
			detectDateEnd = detectDateEnd + " 23:59:59";
		}

		Page<Object[]> page = recordReviewViewRepository.listRecordReviewTable(projectName, deptName, taskRegisterName, tableName, recordCode, detectDateStart, detectDateEnd, equipmentNo, userNames, pageable);

		//转为相应实体
		List<RecordReviewView> resultList = convertToRecordReviewView(page.getContent());
		return new PageImpl<>(resultList, pageable, page.getTotalElements());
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

	//转为实体
	List<RecordReviewView> convertToRecordReviewView(List<Object[]> list)
	{
		List<RecordReviewView> resultList = new ArrayList<>();
		String format = "yyyy-MM-dd HH:mm:ss";
		for(Object[] objects : list)
		{
			RecordReviewView recordReviewView = new RecordReviewView();
			//Id
			recordReviewView.setRecordReviewId(objects[0].toString());
			//表标识id
			recordReviewView.setObjId(objects[1].toString());
			//工程名称
			if(Util.blank.isNotBlank(objects[2]))
			{
				recordReviewView.setProjectName(objects[2].toString());
			}
			//项目id
			if(Util.blank.isNotBlank(objects[3]))
			{
				recordReviewView.setProjectId(objects[3].toString());
			}
			//任务登记名称
			if(Util.blank.isNotBlank(objects[4]))
			{
				recordReviewView.setTaskRegisterName(objects[4].toString());
			}
			//任务登记名称
			if(Util.blank.isNotBlank(objects[5]))
			{
				recordReviewView.setTaskRegisterId(objects[5].toString());
			}
			//记录编号
			if(Util.blank.isNotBlank(objects[6]))
			{
				recordReviewView.setRecordCode(objects[6].toString());
			}
			//表名称
			if(Util.blank.isNotBlank(objects[7]))
			{
				recordReviewView.setTableName(objects[7].toString());
			}
			//主要仪器
			if(Util.blank.isNotBlank(objects[8]))
			{
				recordReviewView.setEquipmentNo(objects[8].toString());
			}
			//记录日期
			if(Util.blank.isNotBlank(objects[9]))
			{
				recordReviewView.setDetectDate(DateTime.of(objects[9].toString(), format));
			}
			//创建时间
			if(Util.blank.isNotBlank(objects[10]))
			{
				recordReviewView.setCreateDate(DateTime.of(objects[10].toString(), format));
			}
			//记录
			if(Util.blank.isNotBlank(objects[11]))
			{
				recordReviewView.setRecord(objects[11].toString());
			}
			//复核
			if(Util.blank.isNotBlank(objects[12]))
			{
				recordReviewView.setReview(objects[12].toString());
			}
			//检测人
			if(Util.blank.isNotBlank(objects[13]))
			{
				recordReviewView.setUserNames(objects[13].toString());
			}
			//所属机构
			if(Util.blank.isNotBlank(objects[14]))
			{
				recordReviewView.setDeptName(objects[14].toString());
			}
			resultList.add(recordReviewView);
		}
		return resultList;
	}
}
