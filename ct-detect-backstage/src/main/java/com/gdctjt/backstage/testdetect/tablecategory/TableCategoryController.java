package com.gdctjt.backstage.testdetect.tablecategory;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;

/**
 * 表类别
 * @author zhangke
 * @date 2022/4/1 14:06
 */
@Validated
@RestController
@RequestMapping("/tablecategory")
@AllArgsConstructor
@Api(value = "表类别模块",tags = "表类别模块")
public class TableCategoryController extends BackController<TableCategory>
{
	private final ITableCategoryService tableCategoryService;

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping("/getCategoryTree")
	@ApiOperation(value = "获取树")
	public RestResult getCategoryTree()
	{
		return toTree(tableCategoryService.getTree(getUserId()));
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@GetMapping(value = "add")
	@ApiOperation(value = "新增")
	public RestResult add()
	{
		TableCategory tableCategory = new TableCategory();
		return toAddEdit(tableCategory);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:17
	 */
	@PostMapping(value = "save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody TableCategory register)
	{
		setParentIds(register);
		TableCategory tableCategory = tableCategoryService.saveOrUpdate(register);
		return toAddEdit(tableCategory);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "show")
	@ApiOperation(value = "查看")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult show(@NotBlank String id)
	{
		return edit(id);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "edit")
	@ApiOperation(value = "编辑")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
	public RestResult edit(@NotBlank String id)
	{
		TableCategory tableCategory = tableCategoryService.getOne(id);
		return toAddEdit(tableCategory);
	}

	/**
	 * @author zhangke
	 * @date 2022/4/1 14:18
	 */
	@PostMapping(value = "remove")
	@ApiOperation(value = "删除")
	@ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "ids", required = true)})
	public RestResult remove(@NotBlank String ids)
	{
		tableCategoryService.removeByIds(ids);
		return toOpSuccess();
	}

	/**
	 * 拖拽台账类型树
	 * @author zhangke
	 * @date 2021/1/21 10:46
	 */
	@PostMapping(value = "dragDrop")
	@ApiOperation(value = "拖拽台账类型树")
	@ApiImplicitParams({@ApiImplicitParam(name = "targetId", value = "目标id", required = true),
			@ApiImplicitParam(name = "sourceId", value = "源id", required = true)})
	public RestResult dragDrop(ZtreeEntity ztreeEntity)
	{
		return RestResult.moveTreeNode(this.dragDropTree(ztreeEntity));
	}
}
