package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.IRecordChartClassifyService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.RecordChartClassify;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.ITableCodeService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 记录表配置Controller
 * @author linjianhui
 * @date 2022/4/18 14:06
 */
@Validated
@RestController
@RequestMapping("/sys/bs/recordchartconfig")
@AllArgsConstructor
@Api(value = "记录表配置模块",tags = "记录表配置模块")
public class RecordChartConfigController extends BackController<RecordChartConfig>
{
	private final IRecordChartConfigService recordChartConfigService;
	private final IRecordChartClassifyService recordChartClassifyService;
	private final ITableCodeService tableCodeService;

	@GetMapping(value = "listJson")
	@ApiOperation(value = "列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询", required = true),
			@ApiImplicitParam(name = "tableName", value = "表名称"),
			@ApiImplicitParam(name = "tableNum", value = "表编号"),
			@ApiImplicitParam(name = "classify", value = "所属分类ids")})
	public RestPageResult listJson(String search, String tableName, String tableNum, String classify, GridPageInfo gridPageInfo)
	{
		if(Util.blank.isBlank(gridPageInfo.getSort()))
		{
			gridPageInfo.setSort(Constant.field.FIELD_CREATEDATE);
			gridPageInfo.setDirection(Constant.operate.DESC);
		}
		List<RecordChartConfig> searchList;
		if(Util.blank.isBlank(tableName) && Util.blank.isBlank(classify) && Util.blank.isBlank(tableNum))
		{
			searchList = recordChartConfigService.fuzzySearchList(search);
		}
		else
		{
			searchList = recordChartConfigService.advancedSearchList(tableName, classify, tableNum);
		}

	    // 组装表编号
		List<String> idList = searchList.stream().map(RecordChartConfig::getId).collect(Collectors.toList());
		List<TableCode> tableCodeList = tableCodeService.findByRecordChartConfigIdList(idList);
		// 获取tableCodeMap，若有高级搜索则筛选
		Map<String, List<TableCode>> tableCodeMap = new HashMap<>();
		for(TableCode tableCode1 : tableCodeList)
		{
			if(!tableCodeMap.containsKey(tableCode1.getRecordChartConfigId()))
			{
				List<TableCode> nameList = new ArrayList<>();
				nameList.add(tableCode1);
				tableCodeMap.put(tableCode1.getRecordChartConfigId(), nameList);
			}
			else
			{
				tableCodeMap.get(tableCode1.getRecordChartConfigId()).add(tableCode1);
			}
		}
		// 组装所属分类
		List<RecordChartClassify> recordChartClassifyList = recordChartClassifyService.findAll();
		Map<String, RecordChartClassify> recordChartClassifyMap = recordChartClassifyList.stream()
				.collect(Collectors.toMap(RecordChartClassify::getId, RecordChartClassify->RecordChartClassify));

		List<RecordChartConfig> recordChartConfigList = new ArrayList<>();
		for(RecordChartConfig recordChartConfig : searchList)
		{
			if(tableCodeMap.containsKey(recordChartConfig.getId()))
			{
				recordChartConfig.setTableCodeNames(tableCodeMap.get(recordChartConfig.getId()).stream()
						.map(TableCode::getTableCode)
						.collect(Collectors.joining(" ")));
			}
			if(Util.blank.isNotBlank(recordChartConfig.getClassifyIds()))
			{
				List<String> classifyNameList = new ArrayList<>();
				for(String id : recordChartConfig.getClassifyIds().split(","))
				{
					if(recordChartClassifyMap.containsKey(id))
					{
						RecordChartClassify recordChartClassify = recordChartClassifyMap.get(id);
						String classifyName = recordChartClassify.getCode() + " " + recordChartClassify.getName();
						classifyNameList.add(classifyName);
					}
				}
				recordChartConfig.setClassifyNames(String.join("、", classifyNameList));
			}

			recordChartConfigList.add(recordChartConfig);
		}

		// 分页
		List<RecordChartConfig> pageList = recordChartConfigList.stream()
				.skip((gridPageInfo.getPageNum() - 1) * gridPageInfo.getPageSize()).limit(gridPageInfo.getPageSize()).
				collect(Collectors.toList());
		Page<RecordChartConfig> page = new PageImpl<>(pageList, buildPageRequest(gridPageInfo), recordChartConfigList.size());
		return toList(page);
	}

	@GetMapping(value = "getTree")
	@ApiOperation(value = "分类树")
	public RestResult<?> getTree()
	{
		List<ZtreeEntity> ztree = recordChartClassifyService.getTree();
		return toTree(ztree);
	}

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult<?> add()
	{
		RecordChartConfig recordChartConfig = new RecordChartConfig();
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("isOffline", "isOffline");
		return toAddEdit(recordChartConfig, fieldNameAndDictValueMap);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "recordChartClassify", value = "实体", dataType = "记录表分类实体", required = true)
	})
	public RestResult<?> save(@Validated @RequestBody RecordChartConfig recordChartConfig)
	{
		recordChartConfig = recordChartConfigService.saveOrUpdate(recordChartConfig);
		return toAddEdit(recordChartConfig);
	}

	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "id", required = true)
	})
	public RestResult<?> edit(@NotBlank String id)
	{
		RecordChartConfig recordChartConfig = recordChartConfigService.getOne(id);
		RecordChartConfig chartConfig = new RecordChartConfig();
		BeanUtils.copyProperties(recordChartConfig, chartConfig);
		List<TableCode> tableCodeList = tableCodeService.findByRecordChartConfigId(id);
		if(Util.blank.isNotBlank(tableCodeList))
		{
			List<String> tableCodeStrList = tableCodeList.stream().map(TableCode::getTableCode).collect(Collectors.toList());
			chartConfig.setTableCodeList(tableCodeStrList);
		}
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("isOffline", "isOffline");
		return toAddEdit(chartConfig, fieldNameAndDictValueMap);
	}

	@GetMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "id", required = true)
	})
	public RestResult<?> show(@NotBlank @RequestParam("id") String id)
	{
		RecordChartConfig recordChartConfig = recordChartConfigService.getOne(id);
		RecordChartConfig chartConfig = new RecordChartConfig();
		BeanUtils.copyProperties(recordChartConfig, chartConfig);
		List<TableCode> tableCodeList = tableCodeService.findByRecordChartConfigId(id);
		if(Util.blank.isNotBlank(tableCodeList))
		{
			List<String> tableCodeStrList = tableCodeList.stream().map(TableCode::getTableCode).collect(Collectors.toList());
			chartConfig.setTableCodeList(tableCodeStrList);
		}
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("isOffline", "isOffline");
		return toShow(chartConfig, fieldNameAndDictValueMap);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "userIds", value = "userIds", required = true)
	})
	public RestResult<?> remove(@NotNull @RequestBody List<String> userIds)
	{
		boolean remove = recordChartConfigService.removeByIds(userIds);
		if(remove)
		{
			tableCodeService.removeByRecordChartConfigIdList(userIds);
		}
		return remove ? toOpSuccess() : toOpFailure();
	}
}
