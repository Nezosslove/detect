package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify.IRecordChartClassifyService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.ITableCodeService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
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
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.List;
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
	public RestPageResult listJson(String search, String tableName, String tableCode, String classify, GridPageInfo gridPageInfo)
	{
		Page<RecordChartConfig> page = recordChartConfigService.listJson(search, tableName, tableCode, classify, buildPageRequest(gridPageInfo));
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
		return toAddEdit(recordChartConfig);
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
		List<TableCode> tableCodeList = tableCodeService.findByRecordChartConfigId(id);
		if(Util.blank.isNotBlank(tableCodeList))
		{
			List<String> tableCodeStrList = tableCodeList.stream().map(TableCode::getTableCode).collect(Collectors.toList());
			recordChartConfig.setTableCodeList(tableCodeStrList);
		}
		return toAddEdit(recordChartConfig);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "id", required = true)
	})
	public RestResult<?> remove(@NotBlank String id)
	{
		boolean remove = recordChartConfigService.removeByIds(id);
		if(remove)
		{
			tableCodeService.removeByRecordChartConfigId(id);
		}
		return remove ? toOpSuccess() : toOpFailure();
	}
}
