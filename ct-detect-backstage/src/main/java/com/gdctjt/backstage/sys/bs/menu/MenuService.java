package com.gdctjt.backstage.sys.bs.menu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.gdctjt.core.utils.TreeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.sys.bs.permission.IPermissionService;
import com.gdctjt.backstage.sys.bs.permission.Permission;
import com.gdctjt.backstage.sys.bs.permission.PermissionRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.MenuType;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;

/**
 * 菜单service
 * 
 * @author chenguang
 * @date 2019-06-25 14:21:11
 */
@Service
public class MenuService extends BaseService<Menu> implements IMenuService
{

	@Autowired
	private MenuRepository menuRepository;
	@Autowired
	private PermissionRepository permissionRepository;
	@Autowired
	@Lazy
	private IPermissionService permissionService;
	@Autowired
	@Lazy
	private SecurityResourceInit securityResourceInit;

	@Override
	public Map<String, Object> listMenu()
	{
		Map<String, Object> map = new HashMap<String, Object>();
		String delFlag = Constant.operate.YES;
		List<Menu> list = menuRepository.findByDelFlagOrderBySortOrderAsc(delFlag);
		Menu menu = new Menu();
		menu.setId("root");
		menu.setName("菜单配置");
		menu.setParentId("");
		list.add(menu);
		map.put("list", TreeUtil.toTree(list));
		return map;
	}

	@Override
	public List<ZtreeEntity> getTree() throws Exception
	{
		List<Menu> list = menuRepository.findByDelFlagOrderBySortOrderAsc(Constant.operate.YES);
		return list.stream().map(menu -> menu.toZtree()).collect(Collectors.toList());
	}

	@Override
	public RestResult<?> getRoute(String code, List<String> roleIds)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		String delFlag = Constant.operate.YES;
		String type = MenuType.MODULE.getCode();
		Menu menu = menuRepository.findByCodeAndTypeAndDelFlag(code, MenuType.SYSTEM.getCode(), delFlag);
		if (ObjectUtil.isNotNull(menu))
		{
			List<String> resourceDataIds = permissionRepository.findByDelFlagAndTypeAndRoleIdIn(delFlag,
					Constant.authority.MODULE, roleIds);
//			List<String> resourceDataIds = permissionRepository.findAll().stream().map(Permission::getResourceDataId).collect(Collectors.toList());
			List<Menu> list = menuRepository.findByDelFlagAndTypeAndIdInAndParentIdsContainingOrderBySortOrderAsc(
					delFlag, type, resourceDataIds, menu.getId());
//			List<Menu> list = this.list().stream().filter(m -> StrUtil.equals(type,m.getType())).collect(Collectors.toList());
			list.add(menu);
			if (list.size() == 1)
			{
				return RestResult.failure("当前系统“" + menu.getName() + "”还未录入任何菜单数据");
			}
			else
			{
				map.put("list", list);
				return RestResult.ok(map);
			}
		}
		else
		{
			return RestResult.failure("未查询到“" + code + "”对应的系统信息,请联系后台查询验证");
		}
	}


	@Override
	public RestResult<?> getOneRoute(String code,List<String> roleIds)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		String delFlag = Constant.operate.YES;
		String type = MenuType.MODULE.getCode();
		Menu menu = menuRepository.findByCodeAndTypeAndDelFlag(code, MenuType.SYSTEM.getCode(), delFlag);
		if (ObjectUtil.isNotNull(menu))
		{
			List<String> resourceDataIds = permissionRepository.findByDelFlagAndTypeAndRoleIdIn(delFlag,
					Constant.authority.MODULE, roleIds);
//			List<String> resourceDataIds = permissionRepository.findAll().stream().map(Permission::getResourceDataId).collect(Collectors.toList());
			List<Menu> list = menuRepository.findByDelFlagAndTypeAndIdInAndParentIdOrderBySortOrderAsc(
					delFlag, type, resourceDataIds, menu.getId());
//			List<Menu> list = this.list().stream().filter(m -> StrUtil.equals(type,m.getType())).collect(Collectors.toList());
			list.add(menu);
			if (list.size() == 1)
			{
				return RestResult.failure("当前系统“" + menu.getName() + "”还未录入任何菜单数据");
			}
			else
			{
				map.put("list", list);
				return RestResult.ok(map);
			}
		}
		else
		{
			return RestResult.failure("未查询到“" + code + "”对应的系统信息,请联系后台查询验证");
		}
	}




	@Override
	public List<Menu> listEffectiveMenu()
	{
		String delFlag = Constant.operate.YES;
		return this.menuRepository.findByDelFlagOrderBySortOrderAsc(delFlag);
	}

	@Override
	public List<String> findByParentIdContaining(String id)
	{
		List<String> listMenuId = new ArrayList<String>();
		List<Menu> listMenu = menuRepository.findByDelFlagAndParentIdsContaining(Constant.operate.YES, id);
		for (Menu menu : listMenu)
		{
			listMenuId.add(menu.getId());
		}
		return listMenuId;
	}

	@Override
	public void removeByMenuIds(List<String> listMenuId)
	{
		for (String menuId : listMenuId)
		{
			securityResourceInit.removeMenu(menuId);
		}
		menuRepository.removeByMenuIds(Constant.operate.YES, listMenuId);
	}

	@Override
	public Menu findById(String id)
	{
		return menuRepository.findByIdAndDelFlag(id, Constant.operate.YES);
	}

	@Override
	public boolean validateCode(String code, String id, String type)
	{
		Integer count = 0;
		if (StrUtil.isBlank(id))
		{// 新增
			count = menuRepository.countByCodeAndDelFlagAndType(code, Constant.operate.YES, type);
		}
		else
		{// 更新
			count = menuRepository.countByCodeAndIdNotAndDelFlagAndType(code, id, Constant.operate.YES, type);
		}
		return count == 0;
	}

	@Override
	public void removeMenu(String id, IMenuService menuService)
	{
		List<String> listMenuId = new ArrayList<String>();
		Menu menu = menuService.findById(id);
		if (menu.getType().equals(MenuType.URL.getCode()))
		{ // url类型的菜单
			listMenuId.add(menu.getParentId());
			menuService.removeByMenuIds(Arrays.asList(menu.getId()));
		}
		else
		{
			listMenuId = this.findByParentIdContaining(id);
			listMenuId.add(id);
			menuService.removeByMenuIds(listMenuId);
		}
	}

	@Override
	public List<Menu> findByType(String type)
	{
		return menuRepository.findByDelFlagAndType(Constant.operate.YES, type);
	}

	@Async
	@Override
	public void clearBtn(List<String> BtnList)
	{
		Set<Menu> set = new HashSet<Menu>();
		for (String btnStr : BtnList)
		{ // 循环查询含有删去按钮的权限资源
			set.addAll(menuRepository.findByDelFlagAndOperateBtnsContaining(Constant.operate.YES, btnStr));
		}
		for (String btnStr : BtnList)
		{ // 循环更新字段
			for (Menu menu : set)
			{
				if (StrUtil.isNotBlank(menu.getOperateBtns()) && menu.getOperateBtns().indexOf(btnStr) != -1)
				{
					String operateBtns = menu.getOperateBtns().replace(btnStr, "");
					if (operateBtns.startsWith(","))
					{
						operateBtns = operateBtns.substring(1);
					}
					else if (operateBtns.endsWith(","))
					{
						operateBtns = operateBtns.substring(0, operateBtns.length() - 1);
					}
					else if (operateBtns.indexOf(",,") != -1)
					{
						operateBtns = operateBtns.replace(",,", ",");
					}
					menu.setOperateBtns(operateBtns);
				}
			}
		}
		this.batchUpdate(new ArrayList<Menu>(set)); // 批量更新权限资源表
		List<Permission> permissionList = new ArrayList<Permission>();
		for (String btnStr : BtnList)
		{
			permissionList.addAll(permissionService.findByMenuIdContaining(btnStr));
		}
		permissionService.deleteByResourceDataId(
				permissionList.stream().map(Permission::getResourceDataId).collect(Collectors.toList()));
		Map<String, List<Permission>> map = permissionList.stream()
				.collect(Collectors.groupingBy(Permission::getRoleId, Collectors.toList()));
		map.forEach((k, v) ->
		{
			securityResourceInit.removePermissionRole(k, v); // 在某些特殊情况下会把需要的权限数据也删除掉，如edit按钮被删除
			securityResourceInit.removeRolePermit(k, v);
		});
	}

	@Override
	public Menu saveOrUpdateMenu(Menu menu)
	{
		Menu newMenu = null;
		// 判断是否url类型（需要存redis）
		if (MenuType.URL.getCode().equals(menu.getType()))
		{
			// 更新
			if (StrUtil.isNotBlank(menu.getId()))
			{
				Menu oldMenu = getOne(menu.getId());
				newMenu = saveOrUpdate(menu);
				// 更新需要判断url是否发生变化，发生变化则需要将旧的删除
				if (!menu.getRouter().equals(oldMenu.getRouter()))
				{
					securityResourceInit.refreshMenu(newMenu, oldMenu.getRouter());
				}
				else
				{
					securityResourceInit.refreshMenu(newMenu, newMenu.getRouter());
				}
			}
			// 新增
			else
			{
				newMenu = saveOrUpdate(menu);
				securityResourceInit.refreshMenu(newMenu, newMenu.getRouter());
			}
		}
		// 不是URL类型菜单
		else
		{
			newMenu = saveOrUpdate(menu);
		}
		return newMenu;
	}

}
