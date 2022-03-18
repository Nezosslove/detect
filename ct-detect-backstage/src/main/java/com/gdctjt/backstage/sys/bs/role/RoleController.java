package com.gdctjt.backstage.sys.bs.role;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.permission.IPermissionService;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 角色controller
 * 
 * @author chenguang
 * @date 2019-06-26 14:36:05
 */
@RestController
@RequestMapping("/sys/bs/role")
@Api(tags = { "角色模块" })
public class RoleController extends BackController<Role>
{

	@Autowired
	private IRoleService roleService;
	@Autowired
	private IUserRoleService userRoleService;
	@Autowired
	private IPermissionService permissionService;

	@SuppressWarnings("deprecation")
	@PostMapping(value = "list")
	@ApiOperation(value = "获取角色列表数据.")
	public RestResult<?> list(String search, GridPageInfo gridPageInfo)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		Page<Role> page = roleService.listJson(search, buildPageRequest(gridPageInfo));
		return toListPage(page, map, true);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存或更新角色信息.")
	public RestResult<Map<String, Object>> save(@RequestBody Role role)
	{
		role = this.roleService.saveOrUpdate(role);
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("entity", role);
		return RestResult.ok(map);
	}

	@PostMapping(value = "edit")
	@ApiOperation(value = "编辑角色.")
	public RestResult<Map<String, Object>> edit(String id)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		Role role = roleService.getOne(id);
		map.put("entity", role);
		return RestResult.ok(map);
	}

	@PostMapping(value = "add")
	@ApiOperation(value = "添加角色.")
	public RestResult<Map<String, Object>> add()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("entity", new Role());
		return RestResult.ok(map);
	}

	@PostMapping(value = "validate/name")
	@ApiOperation(value = "验证角色名称唯一性.")
	public RestResult<Boolean> validateName(String name, String id)
	{
		return RestResult.ok(roleService.validateName(name, id));
	}

	@PostMapping(value = "validate/code")
	@ApiOperation(value = "验证角色编码唯一性.")
	public RestResult<Boolean> validateCode(String code, String id)
	{
		return RestResult.ok(roleService.validateCode(code, id));
	}

	@PostMapping(value = "remove")
	@ResponseBody
	@ApiOperation(value = "删除角色信息.")
	public RestResult<String> remove(String id)
	{
		if (this.userRoleService.countByRoleIdIn(Arrays.asList(id)) != 0)
		{
			return RestResult.failure(RestCode.ROLE_REMOVE_FAILURE_EXIST_USER);
		}
		else
		{
			this.roleService.removeById(id); // 删除角色
			permissionService.removeByRoleId(id); // 删除对应的角色权限数据
			return RestResult.ok();
		}
	}
}
