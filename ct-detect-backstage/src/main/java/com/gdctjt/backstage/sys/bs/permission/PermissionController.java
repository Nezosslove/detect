package com.gdctjt.backstage.sys.bs.permission;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.PermitDetail;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 权限controller
 * 
 * @author chenguang
 * @date 2019-07-08 08:54:27
 */
@RestController
@RequestMapping("/sys/bs/permission")
@Api(tags = { "权限模块" })
public class PermissionController extends BackController<Permission>
{

	@Autowired
	private IPermissionService permissionService;
	@Autowired
	private IUserRoleService userRoleService;
	@Autowired
	private IRoleService roleService;

	@PostMapping(value = "getTree")
	@ApiOperation(value = "获取权限资源树.")
	public RestResult<Map<String, Object>> getTree(String roleId)
	{
		return RestResult.ok(permissionService.getTree(roleId));
	}

	@PostMapping(value = "getRoleTree")
	@ApiOperation(value = "获取角色树.")
	public RestResult<Map<String, Object>> getRoleTree() throws Exception
	{
		return RestResult.ok(roleService.getTree());
	}

	@PostMapping(value = "getUserRole")
	@ApiOperation(value = "获取用户角色树.")
	public RestResult<List<User>> getUserRoleTree(String roleId)
	{
		return RestResult.ok(permissionService.getUserRole(roleId));
	}

	@PostMapping(value = "getUserTree")
	@ApiOperation(value = "获取用户树(用于添加用户).")
	public RestResult<List<ZtreeEntity>> getUserTree(String roleId)
	{
		return RestResult.ok(permissionService.getUserTree(roleId));
	}

	@SuppressWarnings("deprecation")
	@PostMapping("listUser")
	@ApiOperation(value = "获取角色对应的用户成员列表.")
	public RestResult<?> listUser(String roleId, GridPageInfo gridPageInfo)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.putAll(redisDictionaryUtil.getDictionaryMap(Arrays.asList("accountStatus")));
		Page<User> page = userRoleService.findByRoleId(roleId, buildPageRequest(gridPageInfo));
		return toListPage(page, map, true);
	}

	@SuppressWarnings("static-access")
	@PostMapping("addMember")
	@ApiOperation(value = "添加用户")
	public RestResult<String> addMember(@RequestBody Map<String, Object> map) throws Exception
	{
		String roleId = (String) map.get("roleId");
		List<String> userIds = JSON.parseArray(new JSONObject().toJSONString(map.get("userIds")), String.class);
		permissionService.addMember(roleId, userIds);
		return RestResult.ok();
	}

	@SuppressWarnings("static-access")
	@PostMapping("removeMember")
	@ApiOperation(value = "移除用户")
	public RestResult<String> removeMember(@RequestBody Map<String, Object> map) throws Exception
	{
		String roleId = (String) map.get("roleId");
		List<String> userIds = JSON.parseArray(new JSONObject().toJSONString(map.get("userIds")), String.class);
		permissionService.removeMember(roleId, userIds);
		return RestResult.ok();
	}

	@SuppressWarnings("static-access")
	@PostMapping("save")
	@ApiOperation(value = "保存角色权限")
	public RestResult<String> save(@RequestBody Map<String, Object> map)
	{
		String roleId = (String) map.get("roleId");
		List<PermitDetail> listPermitDetails = JSON.parseArray(new JSONObject().toJSONString(map.get("list")),
				PermitDetail.class);
		permissionService.save(roleId, listPermitDetails);
		return RestResult.ok();
	}
}
