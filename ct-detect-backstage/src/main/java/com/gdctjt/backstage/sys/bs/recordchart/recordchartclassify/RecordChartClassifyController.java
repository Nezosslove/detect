package com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * 记录表分类Controller
 * @author linjianhui
 * @date 2022/4/14 14:06
 */
@Validated
@RestController
@RequestMapping("/sys/bs/recordchartclassify")
@AllArgsConstructor
@Api(value = "记录表分类模块",tags = "记录表分类模块")
public class RecordChartClassifyController extends BackController<RecordChartClassify>
{
	private final IRecordChartClassifyService recordChartClassifyService;

	@GetMapping(value = "getTree")
	@ApiOperation(value = "分类树")
	public RestResult<?> getTree()
	{
		List<ZtreeEntity> ztree = recordChartClassifyService.getTree();
		return toTree(ztree);
	}

	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "parentId", value = "父节点id，空或不传即为一级节点")
    })
	public RestResult<?> add(String parentId)
	{
	    String parentIds;
	    long grade;
	    if(Util.blank.isBlank(parentId))
        {
            parentId = Constant.entity.ROOT;
            parentIds = Constant.entity.ROOT;
            grade = 1;
        }
	    else
        {
            RecordChartClassify parentEntity = recordChartClassifyService.getOne(parentId);
            if(Util.blank.isBlank(parentEntity))
            {
                return toOpFailure("父节点错误");
            }
            parentIds = parentEntity.getParentIds() + "," + parentId;
            grade = 2;
        }
		RecordChartClassify recordChartClassify = new RecordChartClassify();
        recordChartClassify.setParentId(parentId);
        recordChartClassify.setParentIds(parentIds);
        recordChartClassify.setGrade(grade);
		return toAddEdit(recordChartClassify);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "recordChartClassify", value = "实体", dataType = "记录表分类实体", required = true)
	})
	public RestResult<?> save(@Validated @RequestBody RecordChartClassify recordChartClassify)
	{
		recordChartClassify = recordChartClassifyService.saveOrUpdate(recordChartClassify);
		return toAddEdit(recordChartClassify);
	}

	@GetMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "id", required = true)
	})
	public RestResult<?> edit(@NotBlank String id)
	{
		RecordChartClassify recordChartClassify = recordChartClassifyService.getOne(id);
		return toAddEdit(recordChartClassify);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({
			@ApiImplicitParam(name = "id", value = "id", required = true)
	})
	public RestResult<?> remove(@NotBlank String id)
	{
		Set<String> ids = recordChartClassifyService.getSubIds(id, true);
		boolean remove = recordChartClassifyService.removeByIds(new ArrayList<>(ids));
		return remove ? toOpSuccess() : toOpFailure();
	}
}
