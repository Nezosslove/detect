package com.gdctjt.backstage.testdetect.recordreview;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.UserSimpleVo;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUserVO;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.ITunnelTechnicalStatusService;
import com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatus.TunnelTechnicalStatus;
import com.gdctjt.core.annotation.Ignore;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.Arrays;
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
@RequestMapping("/recordreview")
@AllArgsConstructor
@Api(value = "app试验检测模块",tags = "app试验检测模块")
public class RecordReviewController extends BackController<RecordReview>
{
	private final IRecordReviewService recordReviewService;
	private final IUserService userService;
	private final IRecordUserService recordUserService;
	private final IReviewUserService reviewUserService;
	private final RecordReviewTableRepository recordReviewTableRepository;
	private final IRecordReviewTableService recordReviewTableService;
	private final IDetectUserService detectUserService;

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
			@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id"),
			@ApiImplicitParam(name = "recordCode", value = "记录编号"),
			@ApiImplicitParam(name = "status", value = "状态"),
			@ApiImplicitParam(name = "tableName", value = "表名称"),
			@ApiImplicitParam(name = "userNames", value = "检测人"),
			@ApiImplicitParam(name = "recordDateStart", value = "记录日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "记录日期-止")})
	public RestPageResult listJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
								   String recordDateStart, String recordDateEnd, GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("recordCode");
			gridPageInfo.setDirection(Constant.sortDirection.DESC);
		}
		Page<RecordReview> page = recordReviewService.listJson(search, taskRegisterId, recordCode, status, tableName, userNames, recordDateStart, recordDateEnd, buildPageRequest(gridPageInfo));
		for(RecordReview bean:page.getContent())
		{
			List<RecordReviewTable> recordReviewTableListAll = this.recordReviewTableService.findByRecordReviewId(bean.getId());
			List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdAndStatus(bean.getId(),"正常");
			if(Util.blank.isNotBlank(recordReviewTableList))
			{
				List<Object> objectList = this.recordReviewTableService.findObjList(bean.getId(),"正常");
				if(Util.blank.isNotBlank(objectList))
				{
					bean.setPageNum("共"+objectList.size()+"页");
				}
				else
				{
					bean.setPageNum("共1页");
				}
			}
			if(Util.blank.isNotBlank(recordReviewTableListAll))
			{
				String objIds = recordReviewTableListAll.stream().map(RecordReviewTable::getObjId).collect(Collectors.joining(StrUtil.COMMA));
				String statusIds = recordReviewTableListAll.stream().map(RecordReviewTable::getStatus).collect(Collectors.joining(StrUtil.COMMA));
				bean.setTableRealId(objIds);
				bean.setStatusTable(statusIds);
			}
			String recordType = BusinessTableEnum.getEntityName(bean.getTemplate()).toLowerCase();
			bean.setRecordType(recordType);

		}
		//试验检测数据状态数据字典
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("detectStatus", "detectStatus");
		return toList(page, fieldNameAndDictValueMap);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		RecordReview recordReview = new RecordReview();
		recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT);
		return toAddEdit(recordReview);
	}

	@GetMapping(value = "/getTree")
	@ApiOperation(value = "获取树")
	public RestResult getTree(@RequestParam(value = "isIncludeCommonly", defaultValue = "1") String isIncludeCommonly)
	{
		return toList(recordReviewService.getTree(getUserId(), isIncludeCommonly));
	}


	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@Validated @RequestBody RecordReview recordReview)
	{
		//设置记录时间
//		recordReview.setRecordDate(DateUtil.date());
		if(Util.blank.isBlank(recordReview.getCreateUserId()))
		{
			recordReview.setCreateUserId(getUserId());
		}
		recordReviewService.saveOrUpdate(recordReview);
		//返回试验检测对应业务表实体Id
		recordReview.setTableRealId(recordReviewTableService.getObjId(recordReview.getId()));
		return toAddEdit(recordReview);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "试验检测id", required = true)})
	public RestResult show(@NotBlank @RequestParam(value = "id") String id)
	{
		return edit(id);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "试验检测id", required = true)})
	public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
	{
		RecordReview recordReview = recordReviewService.getOne(id);
		//返回试验检测对应业务表实体Id
		recordReview.setTableRealId(recordReviewTableService.getObjId(id));
		return toAddEdit(recordReview);
	}

	//弃用
	@PostMapping(value = "/cancel")
	@ApiOperation(value = "作废表")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "试验检测中间表id", required = true)})
	public RestResult remove(@NotBlank @RequestParam(value = "id") String id)
	{
		//设置状态为已作废
		recordReviewService.updateRecordReviewStatus(id, DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
		return toOpSuccess();
	}

	@GetMapping(value = "/viewSignature")
	@ApiOperation(value = "查看签名")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "objId", required = true)})
	public RestResult viewSignature(@NotBlank @RequestParam(value = "id") String id)
	{
		Map<String, Object> map = new HashMap<>();
		//记录人、复核人数据
//		RecordReviewTable recordReviewTable = this.recordReviewTableRepository.getOne(id);
		RecordUserVO recordUser = recordUserService.getByBusKey(id);
		ReviewUserVO reviewUser = reviewUserService.getByBusKey(id);
		DetectUserVO detectUser = detectUserService.getByBusKey(id);
		map.put("recordUser", recordUser);
		map.put("reviewUser", reviewUser);
		map.put("detectUserList", detectUser);
		return toOpExt(map);
	}

	@GetMapping(value = "/getListJson")
	@ApiOperation(value = "工作概览明细列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
			@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id"),
			@ApiImplicitParam(name = "recordCode", value = "记录编号"),
			@ApiImplicitParam(name = "status", value = "状态"),
			@ApiImplicitParam(name = "tableName", value = "表名称"),
			@ApiImplicitParam(name = "userNames", value = "检测人"),
			@ApiImplicitParam(name = "recordDateStart", value = "记录日期-起"),
			@ApiImplicitParam(name = "recordDateEnd", value = "记录日期-止")})
	public RestPageResult getListJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
									  String recordDateStart, String recordDateEnd, GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("recordDate");
			gridPageInfo.setDirection(Constant.sortDirection.DESC);
		}
		//只显示检测人为用户的数据
		Page<RecordReview> page = recordReviewService.getListJson(search, taskRegisterId, recordCode, status, tableName, userNames, recordDateStart, recordDateEnd, getUserId(), buildPageRequest(gridPageInfo));
		for(RecordReview bean:page.getContent())
		{
			List<RecordReviewTable> recordReviewTableListAll = this.recordReviewTableService.findByRecordReviewId(bean.getId());
//			List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdAndStatus(bean.getId(),"正常");
			if(Util.blank.isNotBlank(recordReviewTableListAll))
			{
				String objIds = recordReviewTableListAll.stream().map(RecordReviewTable::getObjId).collect(Collectors.joining(StrUtil.COMMA));
				String statusIds = recordReviewTableListAll.stream().map(RecordReviewTable::getStatus).collect(Collectors.joining(StrUtil.COMMA));
				bean.setTableRealId(objIds);
				bean.setStatusTable(statusIds);
			}
			String recordType = BusinessTableEnum.getEntityName(bean.getTemplate()).toLowerCase();
			bean.setRecordType(recordType);
		}
		return toList(page);
	}


	@GetMapping(value = "/getDetectUserList")
	@ApiOperation(value = "获取试验检测人员")
	@Ignore
	public RestResult getDetectUserList(@NotBlank @RequestParam(value = "recordReviewId")String recordReviewId)
	{
		RecordReview recordReview = recordReviewService.getOne(recordReviewId);
		List<String> idList = Arrays.asList(recordReview.getUserIds().split(Util.str.COMMA));
		List<UserSimpleVo> userSimpleVoList = userService.getUserSimpleVoList(idList);
		return toOp(userSimpleVoList);
	}

	@GetMapping(value = "/showTable")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "表id", required = true)})
	public RestResult showTable(@NotBlank @RequestParam(value = "id") String id)
	{
		Map<String, Object> map = new HashMap<>();
		RecordReviewTable recordReviewTable = recordReviewTableRepository.findByObjId(id);
		Object object = recordReviewService.findByClassNameAndId(recordReviewTable.getType(),recordReviewTable.getObjId());
		if(Util.blank.isNotBlank(object))
		{
			map.put("object", object);
		}
//		map.put("id", recordReviewTable.getId());
		String description = BusinessTableEnum.getDescription(recordReviewTable.getType());
		map.put("description", description);
		return toOpExt(map);
	}

}
