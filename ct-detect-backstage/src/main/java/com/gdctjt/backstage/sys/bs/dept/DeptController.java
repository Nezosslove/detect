package com.gdctjt.backstage.sys.bs.dept;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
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
	public RestResult<Map<String, Object>> getTree(String deptIds) throws Exception
	{
		Map<String, Object> map = this.deptService.getTree(deptIds);
    	return RestResult.ok(map);
	}

    @PostMapping(value = "show")
	@ApiOperation(value = "查看部门.")
	public RestResult<Map<String, Object>> show(String id)
	{
    	Map<String, Object> map = new HashMap<String, Object>();
    	map.put("entity", deptService.getOne(id));
    	return RestResult.ok(map);
	}

    @PostMapping(value = "edit")
	@ApiOperation(value = "编辑部门.")
	public RestResult<Map<String, Object>> edit(String id)
	{
    	Map<String, Object> map = new HashMap<String, Object>();
    	map.put("entity", deptService.getOne(id));
    	return RestResult.ok(map);
	}

    @PostMapping(value = "add")
	@ApiOperation(value = "新增部门.")
	public RestResult<Map<String, Object>> add()
	{
    	Map<String, Object> map = new HashMap<String, Object>();
    	map.put("entity", new Dept());
    	return RestResult.ok(map);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存或更新角色信息.")
	public RestResult<Map<String, Object>> save(@RequestBody Dept role)
	{
		role = this.deptService.saveOrUpdate(role);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("treeNode", role.toZtree());
		map.put("entity", role);
		return RestResult.ok(map);
	}

	@PostMapping(value = "validate/code")
	@ApiOperation(value = "验证部门编码唯一性.")
	public RestResult<Boolean> validateCode(String code, String id)
	{
		return RestResult.ok(deptService.validateCode(code,id));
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
			this.deptService.removeById(id);              //删除部门
			return RestResult.ok();
		}
	}
}
