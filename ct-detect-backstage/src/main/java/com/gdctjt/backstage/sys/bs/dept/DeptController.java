package com.gdctjt.backstage.sys.bs.dept;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import cn.hutool.core.util.ObjectUtil;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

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

    @PostMapping(value = "getTree")
	@ApiOperation(value = "获取部门树.")
	public RestResult<Map<String, Object>> getTree() throws Exception
	{
		Map<String, Object> map = this.deptService.getTree(null);
    	return RestResult.ok(map);
	}

    @PostMapping(value = "show")
	@ApiOperation(value = "查看部门.")
	public RestResult<Map<String, Object>> show(String id)
	{
    	return toShow(deptService.getDept(id));
	}

    @PostMapping(value = "edit")
	@ApiOperation(value = "编辑部门.")
	public RestResult<Map<String, Object>> edit(String id)
	{
    	return toAddEdit(deptService.getDept(id));
	}

    @PostMapping(value = "add")
	@ApiOperation(value = "新增部门.")
	public RestResult<Map<String, Object>> add()
	{
    	return toAddEdit(new Dept());
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存或更新部门信息.")
	public RestResult<Map<String, Object>> save(@RequestBody @Validated Dept dept)
	{
		dept = this.deptService.saveOrUpdate(dept);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("treeNode", dept.toZtree());
		map.put("entity", dept);
		return RestResult.ok(map);
	}

	@PostMapping(value = "validate/name")
	@ApiOperation(value = "验证部门名称唯一性.")
	public RestResult<Boolean> validateCode(String name, String id)
	{
		return RestResult.ok(deptService.validateName(name, id));
	}

	@PostMapping(value = "remove")
	@ResponseBody
	@ApiOperation(value = "删除部门信息.")
	public RestResult<String> remove(String id)
	{
		if(this.userDeptService.countByDeptIdIn(Arrays.asList(id)) != 0)
		{
			return RestResult.failure(RestCode.USER_DEPT_EXIT);
		}
		else
		{
			//获取子部门Id
			List<String> ids = deptService.findByParentId(id);
			//全部部门Id
			ids.add(id);
			//软删除全部部门
			this.deptService.removeByIds(ids);              //删除部门
			return RestResult.ok();
		}
	}

	@PostMapping(value = "dragDrop")
	@ApiOperation(value = "拖拽菜单信息")
	public RestResult dragDrop(ZtreeEntity ztreeEntity)
	{
		return RestResult.moveTreeNode(dragDropTree(ztreeEntity));
	}
}
