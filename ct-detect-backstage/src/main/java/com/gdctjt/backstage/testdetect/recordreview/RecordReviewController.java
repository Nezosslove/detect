package com.gdctjt.backstage.testdetect.recordreview;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.ITableCodeService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.UserSimpleVo;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUserVO;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTableRepository;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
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
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.*;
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
	private final ITaskRegisterService taskRegisterService;
	private final IRecordChartConfigService recordChartConfigService;
	private final ITableCodeService tableCodeService;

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
			gridPageInfo.setSort("createDate");
			gridPageInfo.setDirection(Constant.sortDirection.DESC);
		}
		Page<RecordReview> page = recordReviewService.listJson(search, taskRegisterId, recordCode, status, tableName, userNames, recordDateStart, recordDateEnd, buildPageRequest(gridPageInfo));
		for(RecordReview bean:page.getContent())
		{
			List<RecordReviewTable> recordReviewTableListAll = this.recordReviewTableService.findByRecordReviewId(bean.getId());
			List<RecordReviewTable> recordReviewTableList = this.recordReviewTableService.findByRecordReviewIdAndStatus(bean.getId(),"正常");
			if(Util.blank.isNotBlank(recordReviewTableList))
			{
				bean.setPageNum("共"+recordReviewTableList.size()+"页");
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
		recordReview.setUpdateUserId(getUserId());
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
		Map<String, Object> map = this.setWebParams();
		return toAddEditExt(recordReview, map);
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

	/***********20230217新增（T023151）********************/
	@GetMapping(value = "/web/getTaskRegisterList")
	@ApiOperation(value = "web端-我的任务列表")
	public RestResult getTaskRegisterList(String status,String search)
	{
		Map<String, Object> map = new HashMap<>();
//		 1、指派的检测人含有我的任务；2、任务完成状态=未完成；3、按任务日期的开始日期进行排序，最早的日期在前面。
		List<TaskRegister> taskRegisterList = this.taskRegisterService.findByUserIdAndStatusAndSearch(this.getUserId(), status,search);
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("taskRegisterStatus", "taskRegisterStatus");
		map.put("tableList", taskRegisterList);
		return toList(taskRegisterList, fieldNameAndDictValueMap);
	}

	@GetMapping(value = "/web/listJson")
	@ApiOperation(value = "web端-列表")
	@ApiImplicitParams(@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id", required = true))
	public RestPageResult listJsonWeb(@NotBlank @RequestParam(value = "taskRegisterId")String taskRegisterId, GridPageInfo gridPageInfo)
	{
		// 默认排序：按创建时间降序，最新的在前面。
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort("createDate");
			gridPageInfo.setDirection(Constant.sortDirection.DESC);
		}
		Page<RecordReview> page = recordReviewService.listJson("", taskRegisterId, "", "", "", "", "", "", buildPageRequest(gridPageInfo));
		TaskRegister taskRegister = this.taskRegisterService.findById(taskRegisterId);
		List<RecordChartConfig> recordChartConfigList = this.recordChartConfigService.findAll();
		Map<String, String> recordChartConfigIdAndIsExportMap = new HashMap<>();
		for (RecordChartConfig chartConfig : recordChartConfigList)
		{
			recordChartConfigIdAndIsExportMap.put(chartConfig.getId(), chartConfig.getIsExport());
		}
		for (RecordReview recordReview : page.getContent())
		{
			if(Constant.operate.YES.equals(taskRegister.getStatus()))
			{
				recordReview.getShowTableBtns().add("show");
			}
			else
			{
				recordReview.getShowTableBtns().add("show");
				recordReview.getShowTableBtns().add("edit");
				if(Constant.operate.YES.equals(recordChartConfigIdAndIsExportMap.get(recordReview.getRecordChartConfigId())))
				{
					recordReview.getShowTableBtns().add("import");
				}
			}
		}
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		return toList(page, fieldNameAndDictValueMap);
	}

	@GetMapping(value = "/web/add")
	@ApiOperation(value = "web端-新增")
	@ApiImplicitParams(@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id", required = true))
	public RestResult addWeb(@NotBlank @RequestParam(value = "taskRegisterId")String taskRegisterId)
	{

		RecordReview recordReview = new RecordReview();
		recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT);

		// 项目和任务的id、名称
		TaskRegister taskRegister = this.taskRegisterService.getOne(taskRegisterId);
		recordReview.setProjectId(taskRegister.getProjectId());
		recordReview.setProjectName(taskRegister.getProjectName());
		recordReview.setTaskRegisterId(taskRegister.getId());
		recordReview.setTaskRegisterName(taskRegister.getTaskRegisterName());

		Map<String, Object> map = this.setWebParams();
		return toAddEditExt(recordReview, map);
	}

	/**
	  * 设置web端新增、编辑、查看参数
	  * @author: yekuncai
	  * @date: 2023/2/23 11:58
	  * @param
	  * @return:
	  */
	private Map<String, Object> setWebParams()
	{
		Map<String, Object> map = new HashMap<>();
		// 记录表list，按中文名称排序
		List<RecordChartConfig> recordChartConfigList = this.recordChartConfigService.findAll();
		Comparator comparator = Collator.getInstance(Locale.CHINA);
		Collections.sort(recordChartConfigList, (config1, config2) -> {
			return comparator.compare(config1.getTableName(), config2.getTableName());
		});

		// 设置表编码
		List<TableCode> tableCodeList = this.tableCodeService.findAll();
		Map<String, List<String>> recordChartConfigIdAndTableCodeListMap = new HashMap<>();
		for (TableCode tableCode : tableCodeList)
		{
			List<String> tableCodeListTmp = recordChartConfigIdAndTableCodeListMap.get(tableCode.getRecordChartConfigId());
			if(BaseUtils.blank.isBlank(tableCodeListTmp))
			{
				tableCodeListTmp = new ArrayList<>();
			}
			tableCodeListTmp.add(tableCode.getTableCode());
			recordChartConfigIdAndTableCodeListMap.put(tableCode.getRecordChartConfigId(), tableCodeListTmp);
		}
		for (RecordChartConfig recordChartConfig : recordChartConfigList)
		{
			recordChartConfig.setTableCodeList(recordChartConfigIdAndTableCodeListMap.get(recordChartConfig.getId()));
		}
		map.put("recordChartConfigList", recordChartConfigList);
		return map;
	}

	@PostMapping(value = "/web/save")
	@ApiOperation(value = "web端-保存")
	public RestResult saveWeb(@Validated @RequestBody RecordReview recordReview)
	{
		if(Util.blank.isBlank(recordReview.getCreateUserId()))
		{
			recordReview.setCreateUserId(getUserId());
		}
		recordReview.setUpdateUserId(getUserId());
		recordReviewService.saveOrUpdate(recordReview);
		return toOpSuccess();
	}

	@PostMapping(value = "/web/import")
	@ApiOperation(value = "导入excel文件")
	@ApiImplicitParams(@ApiImplicitParam(name = "recordReviewId", value = "试验检测id", required = true))
	public RestResult importFile(@NotBlank @RequestParam(value = "recordReviewId")String recordReviewId, MultipartFile multipartFile)
	{
		ImportResultVo importResultVo = this.recordReviewService.importExcel(recordReviewId, multipartFile);
		if(Util.blank.isNotBlank(importResultVo) && Util.blank.isNotBlank(importResultVo.getFailMsg()))
		{
			return toOpFailure(importResultVo.getFailMsg());
		}
		return toOpSuccess();
	}

	@Ignore
	@GetMapping(value = "/web/remove")
	@ApiOperation(value = "删除(web端，App公用)")
	@ApiImplicitParams(@ApiImplicitParam(name = "ids", value = "ids", required = true))
	public RestResult<String> removeWeb(@NotBlank @RequestParam(value = "ids")String ids)
	{
		this.recordReviewService.removeRecordReview(ids);
		return toOpSuccess();
	}

	/*******************************/

}
