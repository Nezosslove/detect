package com.gdctjt.backstage.sys.bs.menu;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.permission.Permission;
import com.gdctjt.backstage.sys.bs.permission.PermissionRepository;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

/**
 * 菜单controller
 * 
 * @author chenguang
 * @date 2019-06-25 13:59:53
 */
@RestController
@RequestMapping("/sys/bs/menu")
@Api(tags = { "菜单模块" })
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

	@PostMapping("getTree")
	@ApiOperation(value = "获取菜单树.")
	public RestResult<Map<String, Object>> getMenu()
	{
		return RestResult.ok(menuService.listMenu());
	}

	@PostMapping("edit")
	@ApiOperation(value = "编辑菜单信息.")
	public RestResult<Map<String, Object>> edit(String id)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		Menu menu = new Menu();
		if (Util.blank.isNotBlank(id))
		{
			menu = menuService.getOne(id);
		}
		map.put("dictionaryList", redisDictionaryUtil.getDictionaryMap(Arrays.asList("operateBtn")));
		map.put("entity", menu);
		return RestResult.ok(map);
	}

	@PostMapping("add")
	@ApiOperation(value = "新增菜单.")
	public RestResult<Map<String, Object>> add()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("dictionaryList", redisDictionaryUtil.getDictionaryMap(Arrays.asList("operateBtn")));
		map.put("entity", new Menu());
		return RestResult.ok(map);
	}

	@PostMapping("show")
	@ApiOperation(value = "查看菜单信息.")
	public RestResult<Map<String, Object>> show(String id)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		Menu menu = new Menu();
		if (Util.blank.isNotBlank(id))
		{
			menu = menuService.getOne(id);
		}
		map.put("entity", menu);
		return RestResult.ok(map);
	}

	@PostMapping(value = "save")
	@ApiOperation(value = "保存或更新菜单信息.")
	public RestResult<Menu> save(@RequestBody Menu menu)
	{
		menu = menuService.saveOrUpdateMenu(menu);
		return RestResult.ok(menu);
	}

	@PostMapping(value = "remove")
	@ApiOperation(value = "删除菜单信息.")
	public RestResult<String> remove(String id)
	{
		menuService.removeMenu(id, menuService);
		return RestResult.ok();
	}

	@PostMapping(value = "dragDrop")
	@ApiOperation(value = "拖拽菜单信息.")
	public RestResult<Boolean> dragDrop(String sourceId, String targetId, String moveType)
	{
		return RestResult.ok(dragDropTreeTable(sourceId, targetId, moveType));
	}

	@PostMapping(value = "validate/code")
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
