package com.gdctjt.backstage.core.commandLinerunner.init;

import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import cn.hutool.core.util.ReUtil;
import com.gdctjt.core.annotation.Ignore;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.annotation.AnnotationUtils;
import org.springframework.stereotype.Component;

import com.gdctjt.backstage.sys.bs.menu.IMenuService;
import com.gdctjt.backstage.sys.bs.menu.Menu;
import com.gdctjt.backstage.sys.bs.permission.IPermissionService;
import com.gdctjt.backstage.sys.bs.permission.Permission;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.MenuType;
import com.gdctjt.core.model.MenuData;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

@Component
public class SecurityResourceInit
{
	@Autowired
	private RedisUtil redisUtil;
	@Autowired
	@Lazy
	private IUserRoleService userRoleService;
	@Autowired
	@Lazy
	private IUserService userService;
	@Autowired
	private WebApplicationContext applicationContext;
	@Autowired
	@Lazy
	private IPermissionService permissionService;
	@Autowired
	@Lazy
	private IMenuService menuService;
	@Autowired
	@Lazy
	private IRoleService roleService;
	private static final Logger LOGGER = LoggerFactory.getLogger(SecurityResourceInit.class);

	private static final Pattern PATTERN = Pattern.compile("\\{(.*?)\\}");

	/**
	 * 将用户角色数据存储到redis中
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2018-10-22 10:22:59
	 *       </p>
	 * @throws Exception
	 *                   </p>
	 */
	public void storeRoleUsers() throws Exception
	{
		List<UserRole> userRoles = userRoleService.findAll();
		List<User> users = userService.findAll();
		Map<String, List<Object>> map = getUserRoleMap(users, userRoles);
		try
		{
			LOGGER.info("正在存储用户角色数据。。。。。");
			Iterator<Map.Entry<String, List<Object>>> iterator = map.entrySet().iterator();
			while (iterator.hasNext())
			{
				Map.Entry<String, List<Object>> entry = iterator.next();
				String key = Constant.authority.REDIS_USER_ROLE + entry.getKey();
				redisUtil.del(key);
				if(Util.blank.isNotBlank(entry.getValue()))
				{
					redisUtil.lSet(key, entry.getValue());
				}
			}
			LOGGER.info("用户角色数据存储完毕");
		}
		finally
		{
		}
	}

	/**
	 * 存储用户角色数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2021年1月26日上午10:55:40
	 *       </p>
	 * @param userId
	 * @throws Exception
	 * </p>
	 */
	public void storeRoleUsers(String userId) throws Exception
	{
		List<UserRole> userRoleList = userRoleService.findByUserId(userId);
		List<Object> roleIds = userRoleList.stream().map(UserRole::getRoleId).collect(Collectors.toList());
		String key = Constant.authority.REDIS_USER_ROLE + userId;
		redisUtil.del(key);
		if (!roleIds.isEmpty())
		{
			redisUtil.lSet(key, roleIds);
		}
	}

	/**
	 * 刷新用户角色数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2021年4月29日下午14:38:40
	 *       </p>
	 * @param needToRefresh
	 * @throws Exception
	 * </p>
	 */
	public void refreshUserRole(List<String> needToRefresh) throws Exception
	{
		for (String userId : needToRefresh)
		{
			storeRoleUsers(userId);
		}
	}

	/**
	 * 数据封装转换
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月29日下午4:18:10
	 *       </p>
	 * @param users
	 * @param userRoles
	 * @return map(userId, list(roleId))key:用户id;value:用户id对应的角色id列表
	 *         </p>
	 */
	public Map<String, List<Object>> getUserRoleMap(List<User> users, List<UserRole> userRoles)
	{
		Map<String, List<Object>> map = new HashMap<String, List<Object>>();
		for (User user : users)
		{
			List<Object> roles = new ArrayList<Object>();
			for (UserRole roleuser : userRoles)
			{
				if (user.getId().equals(roleuser.getUserId()))
				{
					roles.add(roleuser.getRoleId());
				}
			}
			map.put(user.getId(), roles);
		}
		return map;
	}

	/**
	 * 存储权限数据
	 * 
	 * @author chenguang
	 * @date 2018-07-01 19:30:29
	 * @throws Exception
	 * @throws IllegalArgumentException
	 * @throws IllegalAccessException
	 */
	public void storePermissions() throws Exception
	{
		List<Permission> permissions = permissionService.listPermission();
		List<Role> roles = roleService.listRole();
		try
		{
			LOGGER.info("正在存储权限数据。。。。。");
			Map<String, List<String>> permissionRoleMap = getPermissionRoleMap(permissions);
			for (Map.Entry<String, List<String>> entry : permissionRoleMap.entrySet())
			{
				redisUtil.del(Constant.authority.REDIS_PERMISSION_ROLE + entry.getKey());
				List<String> menuId_roleIds = entry.getValue();
				for (String menuId_roleId : menuId_roleIds)
				{
					String[] arr = menuId_roleId.split("_");
					redisUtil.hset(Constant.authority.REDIS_PERMISSION_ROLE + entry.getKey(), menuId_roleId, arr[0]); // 0是permission表中的resourceDataId
																														// 1是permission表中的roleId
				}

			}
			LOGGER.info("权限数据存储完毕");
		}
		finally
		{
		}
		LOGGER.info("正在存储权限角色数据。。。。。");
		for (Role role : roles)
		{
			redisUtil.del(Constant.authority.REDIS_ROLE_PERMIT + role.getId());
		}
		for (Permission permission : permissions)
		{
			redisUtil.lSet(Constant.authority.REDIS_ROLE_PERMIT + permission.getRoleId(),
					permission.getResourceDataId());
		}
		LOGGER.info("权限角色数据存储完毕。。。。。");
	}

	/**
	 * 获取map<url,List<RoleId_MenuId>>
	 * </p>
	 * 
	 * @author chenguang
	 * @date 2020年12月27日下午10:41:06
	 * @param permissions
	 * @return
	 */
	public Map<String, List<String>> getPermissionRoleMap(List<Permission> permissions)
	{
		Map<String, List<String>> map = new HashMap<String, List<String>>();
		List<String> listUrl = new ArrayList<String>();
		for (Permission permission : permissions)
		{
			if (Util.blank.isNotBlank(permission.getUrl()))
			{
				if (!listUrl.contains(permission.getUrl()))
				{
					listUrl.add(permission.getUrl());
				}
			}
		}
		for (String url : listUrl)
		{
			List<String> roles = new ArrayList<String>();
			for (Permission permission : permissions)
			{
				if (Util.blank.isNotBlank(permission.getUrl()) && permission.getUrl().equals(url))
				{
					roles.add(permission.getResourceDataId() + "_" + permission.getRoleId());
				}
			}
			map.put(url, roles);
		}
		return map;
	}

	/**
	 * 存储权限资源类型的菜单数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月30日下午2:19:59
	 *       </p>
	 * @throws Exception
	 * </p>
	 */
	public void storeMenu() throws Exception
	{
		List<Menu> list = menuService.findByType(MenuType.URL.getCode());
		for (Menu menu : list)
		{
			MenuData menuData = new MenuData();
			BeanUtils.copyProperties(menu, menuData);
			redisUtil.del(Constant.authority.REDIS_MENU + menu.getRouter());
			redisUtil.set(Constant.authority.REDIS_MENU + menu.getRouter(), menuData);
		}
	}

	/**
	 * 刷新菜单数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-05 12:26:20
	 *       </p>
	 * @param menu
	 * @param originalUrl
	 *                    </p>
	 */
	public void refreshMenu(Menu menu, String originalUrl)
	{
		MenuData menuData = new MenuData();
		BeanUtils.copyProperties(menu, menuData);
		redisUtil.del(Constant.authority.REDIS_MENU + originalUrl);
		redisUtil.set(Constant.authority.REDIS_MENU + menu.getRouter(), menuData);
	}

	/**
	 * 删除权限资源
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年12月3日上午8:33:14
	 *       </p>
	 * @param menuId
	 * </p>
	 */
	public void removeMenu(String menuId)
	{
		Menu menu = menuService.getOne(menuId);
		redisUtil.del(Constant.authority.REDIS_MENU + menu.getRouter()); // 删除redis中的资源数据
		List<Permission> permissionList = permissionService
				.findByDelFlagAndResourceDataIdContaining(Constant.operate.YES, menuId);
		List<String> resourceDataIds = new ArrayList<String>();
		resourceDataIds.add(menuId);
		permissionService.deleteByResourceDataId(resourceDataIds); // 删除mysql中该资源对应的所有权限数据
		Map<String, List<Permission>> map = permissionList.stream()
				.collect(Collectors.groupingBy(Permission::getRoleId, Collectors.toList()));
		map.forEach((k, v) ->
		{ // 删除redis中对应的权限数据
			this.removePermissionRole(k, v);
			this.removeRolePermit(k, v);
		});
	}

	public void addPermissionRole(String url, String roleId, String menuId)
	{
		redisUtil.hset(Constant.authority.REDIS_PERMISSION_ROLE + url, menuId + "_" + roleId, roleId);
	}

	public void addRolePermit(String menuId, String roleId)
	{
		redisUtil.lSet(Constant.authority.REDIS_ROLE_PERMIT + roleId, menuId);
	}

	public void removePermissionRole(String roleId, List<Permission> listPermission)
	{
		for (Permission permission : listPermission)
		{
			if (Util.blank.isNotBlank(permission.getUrl()))
			{
				redisUtil.hdel(Constant.authority.REDIS_PERMISSION_ROLE + permission.getUrl(),
						permission.getResourceDataId() + "_" + permission.getRoleId());
			}
		}
	}

	public void removeRolePermit(String roleId, List<Permission> needToRemove)
	{
		for (Permission permission : needToRemove)
		{
			redisUtil.lRemove(Constant.authority.REDIS_ROLE_PERMIT + roleId, 1, permission.getResourceDataId());
		}
	}

	/**
	 * 移除所有角色对应的权限数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020-06-01 15:46:44
	 *       </p>
	 * @param listPermission
	 *                       </p>
	 */
	public void removePermission(List<Permission> listPermission)
	{
		for (Permission permission : listPermission)
		{
			redisUtil.hdel(Constant.authority.REDIS_PERMISSION_ROLE + permission.getUrl(),
					permission.getResourceDataId() + "_" + permission.getRoleId());
			redisUtil.lRemove(Constant.authority.REDIS_ROLE_PERMIT + permission.getRoleId(), 1,
					permission.getResourceDataId());
		}
	}

	public void removeRoleUser(String userId)
	{
		redisUtil.del(Constant.authority.REDIS_USER_ROLE + userId);
	}

	public void addRoleUser(String userId, List<Object> listRoleId)
	{
		redisUtil.lSet(Constant.authority.REDIS_USER_ROLE + userId, listRoleId);
	}

	/**
	 * 删除角色权限数据(在删除角色的时候会触发)
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-02 21:57:36
	 *       </p>
	 * @param id
	 *            </p>
	 */
	public void removeRolePermit(String id)
	{
		redisUtil.del(Constant.authority.REDIS_ROLE_PERMIT + id);
	}


	public void storeIgnorePermissions() {
		List<Object> ignoreUrls = new ArrayList<>();
		RequestMappingHandlerMapping mapping = applicationContext.getBean(RequestMappingHandlerMapping.class);
		Map<RequestMappingInfo, HandlerMethod> map = mapping.getHandlerMethods();
		map.keySet().forEach(info -> {
			HandlerMethod handlerMethod = map.get(info);
			//方法上的进行处理
			Ignore method = AnnotationUtils.findAnnotation(handlerMethod.getMethod(), Ignore.class);
			Optional.ofNullable(method).ifPresent(inner ->
					info.getPatternsCondition().getPatterns()
							.forEach(url ->  ignoreUrls.add(ReUtil.replaceAll(url, PATTERN, "*")))
			);
			//类上的处理
			Ignore controller = AnnotationUtils.findAnnotation(handlerMethod.getBeanType(), Ignore.class);
			Optional.ofNullable(controller).ifPresent(inner ->
					info.getPatternsCondition().getPatterns()
							.forEach(url -> ignoreUrls.add(ReUtil.replaceAll(url, PATTERN, "*")))
			);
		});
		redisUtil.del(Constant.authority.PUBLIC_IGNORE_PERMISSION);
		redisUtil.lSet(Constant.authority.PUBLIC_IGNORE_PERMISSION, ignoreUrls);
	}

}
