package com.gdctjt.backstage.testdetect.view;

import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.SimpleController;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 试验检测Controller
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/recordreviewview")
@AllArgsConstructor
@Api(value = "app试验检测视图模块",tags = "app试验检测视图模块")
public class RecordReviewViewController extends SimpleController
{
	private final IRecordReviewViewService recordReviewViewService;
	private final IRecordReviewService recordReviewService;
	private final IRecordReviewTableService recordReviewTableService;

	@GetMapping(value = "/listJsonTable")
	@ApiOperation(value = "原始记录查重列表")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "equipmentNo", value = "主要仪器"),
			@ApiImplicitParam(name = "userNames", value = "检测人"),
			@ApiImplicitParam(name = "record", value = "记录人"),
			@ApiImplicitParam(name = "review", value = "复核人"),
			@ApiImplicitParam(name = "recordDateStart", value = "记录日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "记录日期-止")})
	public RestPageResult listJsonTable(String equipmentNo, String userNames, String record, String review,
										String recordDateStart, String recordDateEnd, GridPageInfo gridPageInfo)
	{
		// 排序的方向
		String direction = gridPageInfo.getDirection();
		Sort.Direction sortDirection = Sort.Direction.DESC;
		if (Util.blank.isNotBlank(direction) && direction.equals(Constant.operate.ASC))
		{
			sortDirection = Sort.Direction.ASC;
		}
		Sort sort = Sort.by(sortDirection, "record_date");

		Page<RecordReviewView> page = recordReviewViewService.listJsonTable(getDeptIds(),equipmentNo, userNames, record, review, recordDateStart, recordDateEnd,PageRequest.of(gridPageInfo.getPageNum() - 1, gridPageInfo.getPageSize(), sort));
		//试验检测数据状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("detectStatus", "detectStatus");
		return RestPageResult.ok(page);
	}

	@GetMapping(value = "/recordReviewListJsonTable")
	@ApiOperation(value = "记录表查询模块列表")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "projectName", value = "项目名称"),
			@ApiImplicitParam(name = "deptName", value = "所属机构"),
			@ApiImplicitParam(name = "taskRegisterName", value = "任务名称"),
			@ApiImplicitParam(name = "tableName", value = "表名称"),
			@ApiImplicitParam(name = "recordCode", value = "使用的表编号"),
			@ApiImplicitParam(name = "recordDateStart", value = "试验检测日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "试验检测日期-止"),
			@ApiImplicitParam(name = "equipmentNo", value = "仪器设备"),
			@ApiImplicitParam(name = "userNames", value = "检测人")})
	public RestPageResult recordReviewListJsonTable(String projectName, String deptName, String taskRegisterName, String tableName,
										String recordCode, String recordDateStart, String recordDateEnd, String equipmentNo, String userNames, GridPageInfo gridPageInfo)
	{
		// 排序的方向
		String direction = gridPageInfo.getDirection();
		Sort.Direction sortDirection = Sort.Direction.DESC;
		if (Util.blank.isNotBlank(direction) && direction.equals(Constant.operate.ASC))
		{
			sortDirection = Sort.Direction.ASC;
		}
		Sort sort = Sort.by(sortDirection, "create_date");

		Page<RecordReviewView> page = recordReviewViewService.listRecordReviewTable(projectName, deptName, taskRegisterName, tableName,
				recordCode, recordDateStart, recordDateEnd, equipmentNo, userNames,PageRequest.of(gridPageInfo.getPageNum() - 1, gridPageInfo.getPageSize(), sort));
		return RestPageResult.ok(page);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "记录表查询模块查看记录表")
	@ApiImplicitParams({@ApiImplicitParam(name = "recordReviewId", value = "recordReviewId", required = true)})
	public RestResult<?> export(@NotBlank String recordReviewId)
	{
		RecordReview recordReview = recordReviewService.getOne(recordReviewId);
		List<String> recordReviewIds = new ArrayList<>();
		recordReviewIds.add(recordReview.getId());
		List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdIn(recordReviewIds);
		List<Map<String, Object>> mapList = new ArrayList<>();

		for(RecordReviewTable bean:recordReviewTableList)
		{
			Map<String, Object> map = new HashMap<>();
			Object object = recordReviewService.findByClassNameAndId(bean.getType(),bean.getObjId());
			if(Util.blank.isNotBlank(object))
			{
				map.put("object", object);
			}
			String description = BusinessTableEnum.getDescription(bean.getType());
			map.put("description", description);
			mapList.add(map);
		}
		//修改痕迹
		Map<String, Object> mapReviseRecord = new HashMap<>();
		mapReviseRecord.put("object", recordReview);
		mapReviseRecord.put("description", "修改痕迹");
		mapList.add(mapReviseRecord);

		return RestResult.ok(mapList);
	}

}
