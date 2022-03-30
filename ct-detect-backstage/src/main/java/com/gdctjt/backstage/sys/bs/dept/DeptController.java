package com.gdctjt.backstage.sys.bs.dept;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 部门controller
 * @author chenguang
 * @date 2021年7月20日上午9:22:59
 */
@RestController
@RequestMapping("/sys/bs/dept")
@Api(tags={"部门模块"})
public class DeptController extends BackController<Dept> 
{

	@Autowired
	private IDeptService deptService;
	@Autowired
	private IUserDeptService userDeptService;

    @PostMapping(value = "/getTree")
	@ApiOperation(value = "获取部门树.")
	public RestResult<Map<String, Object>> getTree() throws Exception
	{
		Map<String, Object> map = this.deptService.getTree(null);
    	return RestResult.ok(map);
	}

    @GetMapping(value = "/show")
	@ApiOperation(value = "查看部门.")
	public RestResult<Map<String, Object>> show(@NotBlank String id)
	{
    	return toShow(deptService.getDept(id));
	}

    @GetMapping(value = "/edit")
	@ApiOperation(value = "编辑部门.")
	public RestResult<Map<String, Object>> edit(@NotBlank String id)
	{
    	return toAddEdit(deptService.getDept(id));
	}

    @GetMapping(value = "/add")
	@ApiOperation(value = "新增部门.")
	public RestResult<Map<String, Object>> add(String parentId)
	{
		Dept dept = new Dept();
		if(Util.blank.isNotBlank(parentId))
		{
			Dept parent = deptService.getOne(parentId);
			dept.setParentId(parentId);
			dept.setParentName(parent.getName());
		}
		{
			dept.setParentId("root");
		}
    	return toAddEdit(dept);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或更新部门信息.")
	public RestResult<Map<String, Object>> save(@RequestBody @Validated Dept dept)
	{
		dept = this.deptService.saveOrUpdate(dept);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("treeNode", dept.toZtree());
		map.put("entity", dept);
		return RestResult.ok(map);
	}

	@PostMapping(value = "/validate/name")
	@ApiOperation(value = "验证部门名称唯一性.")
	public RestResult<Boolean> validateCode(String name, String id)
	{
		return RestResult.ok(deptService.validateName(name, id));
	}

	@PostMapping(value = "/remove")
	@ResponseBody
	@ApiOperation(value = "删除部门信息.")
	public RestResult<String> remove(String id)
	{
		//获取子部门Id
		List<String> ids = deptService.findByParentId(id);
		//全部部门Id
		ids.add(id);
		if(Util.blank.isNotBlank(ids))
		{
			List<String> listId = new ArrayList<>();
			// 查出所有的id信息（如果是树节点就包含子节点id信息）.
			for(String deptId : ids)
			{
				deptId = deptId.trim();
				List<String> listIdTemp = getListId(deptId);
				if(Util.blank.isNotBlank(listIdTemp))
				{
					listId.addAll(listIdTemp);
				}
			}
			//删除用户-部门信息
			userDeptService.removeByDeptId(listId);
		}
		//软删除全部部门
		this.deptService.removeByIds(ids);
		return toOpSuccess();
	}

	@PostMapping(value = "/dragDrop")
	@ApiOperation(value = "拖拽菜单信息")
	public RestResult dragDrop(ZtreeEntity ztreeEntity)
	{
		return RestResult.moveTreeNode(dragDropTree(ztreeEntity));
	}
}
