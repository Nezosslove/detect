package com.gdctjt.backstage.sys.bs.menu;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.permission.Permission;
import com.gdctjt.backstage.sys.bs.permission.PermissionRepository;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import javax.validation.constraints.NotBlank;

/**
 * 菜单controller
 * 
 * @author chenguang
 * @date 2019-06-25 13:59:53
 */
@RestController
@RequestMapping("/sys/bs/menu")
@Api(tags = { "菜单模块" })
@Validated
public class MenuController extends BackController<Menu>
{

	@Autowired
	private SecurityResourceInit securityResourceInit;
	@Autowired
	private PermissionRepository permissionRepository;
	@Autowired
	private IMenuService menuService;

	@PostMapping("listMenu")
	@ApiOperation(value = "获取菜单列表(动态添加路由使用，不得轻易调用).")
	public RestResult<?> listMenu(String code)
	{
		return menuService.getRoute(code, getUserRole());
	}

	@GetMapping("/getTree")
	@ApiOperation(value = "获取菜单树.")
	public RestResult<Map<String, Object>> getMenu()
	{
		return toOpExt(menuService.listMenu());
	}

	@GetMapping("/edit")
	@ApiOperation(value = "编辑菜单信息.")
	public RestResult<Map<String, Object>> edit(@NotBlank String id)
	{
		Map<String, String> map = new HashMap<String, String>();
		Menu menu = new Menu();
		if (Util.blank.isNotBlank(id))
		{
			menu = menuService.getOne(id);
		}
		map.put("dictionary", "commonBtn");
		return toOp(menu, map);
	}

	@GetMapping("/add")
	@ApiOperation(value = "新增菜单.")
	public RestResult<Map<String, Object>> add()
	{
		Map<String, String> map = new HashMap<String, String>();
		map.put("dictionary", "commonBtn");
		return toOp(new Menu(), map);
	}

	@PostMapping("getOneMenu")
	@ApiOperation(value = "获取一级菜单列表.")
	public RestResult<?> getOneMenu()
	{
		String code = "admin";
		return menuService.getOneRoute(code,getUserRole());
	}


	@GetMapping("/show")
	@ApiOperation(value = "查看菜单信息.")
	public RestResult<Map<String, Object>> show(@NotBlank String id)
	{
		Menu menu = new Menu();
		if (Util.blank.isNotBlank(id))
		{
			menu = menuService.getOne(id);
		}
		return toOp(menu);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或更新菜单信息.")
	public RestResult<Map<String, Object>> save(@RequestBody Menu menu)
	{
		menu = menuService.saveOrUpdateMenu(menu);
		return toOp(menu);
	}

	@PostMapping(value = "/remove")
	@ApiOperation(value = "删除菜单信息.")
	public RestResult<String> remove(String id)
	{
		menuService.removeMenu(id, menuService);
		return toOpSuccess();
	}

	@PostMapping(value = "/dragDrop")
	@ApiOperation(value = "拖拽菜单信息.")
	public RestResult<Boolean> dragDrop(String sourceId, String targetId, String moveType)
	{
		return RestResult.ok(dragDropTreeTable(sourceId, targetId, moveType));
	}

	@GetMapping(value = "/validate/code")
	@ApiOperation(value = "校验菜单编码唯一性.")
	public RestResult<Boolean> validateCode(String code, String type, String id)
	{
		return RestResult.ok(menuService.validateCode(code, id, type));
	}

	void removePermission(List<String> ids)
	{
		List<Permission> listPermission = permissionRepository.findByResourceDataIdIn(ids);
		securityResourceInit.removePermission(listPermission);
	}
}
