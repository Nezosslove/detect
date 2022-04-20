package com.gdctjt.backstage.sys.bs.role;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.permission.IPermissionService;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/**
 * 角色controller
 * 
 * @author chenguang
 * @date 2019-06-26 14:36:05
 */
@RestController
@RequestMapping("/sys/bs/role")
@Api(tags = { "角色模块" })
@Validated
public class RoleController extends BackController<Role>
{

	@Autowired
	private IRoleService roleService;
	@Autowired
	private IUserRoleService userRoleService;
	@Autowired
	private IPermissionService permissionService;
	@Autowired
	private IUserService userService;

	@GetMapping(value = "/listJson")
	@ApiOperation(value = "获取角色列表数据.")
	public RestPageResult list(String search, String name, String createBy, GridPageInfo gridPageInfo)
	{
		Page<Role> page = roleService.listJson(search, name, createBy, gridPageInfo.getSort(), gridPageInfo.getDirection(), buildPageRequest(gridPageInfo));
		return toList(page);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或更新角色信息.")
	public RestResult save(@RequestBody Role role)
	{
		role = roleService.save(role);
		return toShow(role);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑角色.")
	public RestResult<Map<String, Object>> edit(@NotBlank String id)
	{
		Role role = roleService.getOne(id);
		Map<String, Object> extMap = permissionService.getTree(id);
		return toAddEditExt(role, extMap);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "查看角色.")
	public RestResult<Map<String, Object>> show(@NotBlank String id)
	{
		Role role = roleService.getOne(id);
		Map<String, Object> extMap = permissionService.getTree(id);
		return toShowExt(role, extMap);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "添加角色.")
	public RestResult<Map<String, Object>> add()
	{
		Map<String, Object> extMap = permissionService.getTree(null);
		return toAddEditExt(new Role(), extMap);
	}

    @GetMapping(value = "/validate/name")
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

	@PostMapping(value = "/remove")
	@ResponseBody
	@ApiOperation(value = "删除角色信息.")
	public RestResult<String> remove(@RequestBody @NotNull List<String> roleIds)
	{
		// 删除角色
		roleService.removeById(roleIds);
		// 删除对应的角色权限数据
		permissionService.removeByRoleId(roleIds);
		//删除用户角色
		userRoleService.removeByRoleIdIn(roleIds);
		return toOpSuccess();
	}

	@GetMapping(value = "/listUserJson")
	@ApiOperation(value = "获取用户列表")
	@ApiImplicitParams({@ApiImplicitParam(name = "id", value = "角色id", paramType = "path", dataType = "string"),
			@ApiImplicitParam(name = "search", value = "姓名或手机号", paramType = "path", dataType = "string")})
	public RestResult listUserJson(String id, String search)
	{
		List<String> userIds = userRoleService.findByRoleId(id).stream().map(UserRole::getUserId).collect(Collectors.toList());
		List<User> users = userService.findByUserNameOrPhone(search);
		AtomicLong sort = new AtomicLong(1L);
		List<User> userList = users.stream().map(u ->
		{
			u.setPassword("");
			u.setSortOrder(sort.getAndIncrement());
			return u;
		}).collect(Collectors.toList());
		List<User> allUsers = userList.stream().filter(u -> !userIds.contains(u.getId())).collect(Collectors.toList());
		List<User> selectUsers = userList.stream().filter(u -> userIds.contains(u.getId())).collect(Collectors.toList());
		Map<String, Object> map = new HashMap<>();
		map.put("allUsers", allUsers);
		map.put("selectUsers", selectUsers);
		return toOpExt(map);
	}
}
