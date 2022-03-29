package com.gdctjt.backstage.sys.bs.permission;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.dictionary.Dictionary;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
import com.gdctjt.backstage.sys.bs.menu.IMenuService;
import com.gdctjt.backstage.sys.bs.menu.Menu;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.MenuType;
import com.gdctjt.core.model.PermitDetail;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * 权限service
 * 
 * @author chenguang
 * @date 2019-06-25 14:25:32
 */
@Service
@Slf4j
public class PermissonService extends BaseService<Permission> implements IPermissionService
{

	@Autowired
	private PermissionRepository permissionRepository;
	@Autowired
	private IDictionaryService dictionaryService;
	@Autowired
	private IMenuService menuService;
	@Autowired
	private IUserRoleService userRoleService;
	@Autowired
	private IUserService userService;
	@Autowired
	private IDeptService deptService;
	@Autowired
	private IUserDeptService userDeptService;
	@Autowired
	@Lazy
	private SecurityResourceInit securityResourceInit;

	@Override
	public List<String> findByRoleId(String roleId)
	{
		String delFlag = Constant.operate.YES;
		List<String> resourceDataIds = new ArrayList<String>();
		List<Permission> listPermission = permissionRepository.findByRoleIdAndDelFlag(roleId, delFlag);
		for (Permission permission : listPermission)
		{
			resourceDataIds.add(permission.getResourceDataId());
		}
		return resourceDataIds;
	}

	@Override
	public void save(String roleId, List<PermitDetail> listPermitDetail)
	{
		boolean isDelFlag = false;
		boolean isSaveFlag = false;
		try
		{
			String delFlag = Constant.operate.YES;
			List<Permission> originalPermissionList = permissionRepository.findByRoleIdAndDelFlag(roleId, delFlag); // 原始的权限数据
			Map<String, Permission> permissionMap = new HashMap<>(); // 原始权限的菜单id - 原始权限对象
			List<String> newPermits = new ArrayList<>();
			for (Permission permission : originalPermissionList)
			{
				permissionMap.put(permission.getResourceDataId(), permission);
			}
			List<Permission> permissionEntitys = new ArrayList<>();
			if (!listPermitDetail.isEmpty()) // 从前台传入的权限数据不能为空
			{
				for (PermitDetail permitDetail : listPermitDetail)
				{
					newPermits.add(permitDetail.getId()); // 收集新权限数据的menuId
					if (!permissionMap.containsKey(permitDetail.getId()))
					{// 当前角色不存在该权限,则添加
						Permission permission = new Permission();
						permission.setRoleId(roleId);
						permission.setResourceDataId(permitDetail.getId());
						if (permitDetail.getType().equals(Constant.authority.MODULE)
								|| permitDetail.getType().equals(Constant.authority.SYSTEM))
						{// 模块或者系统
							permission.setType(permitDetail.getType());
						}
						else
						{// url或者btns，统一当作url
							permission.setType(Constant.authority.URL);
							permission.setUrl(permitDetail.getUrl());
							securityResourceInit.addPermissionRole(permitDetail.getUrl(), roleId, permitDetail.getId()); // 将新的权限角色关系加入redis中
							securityResourceInit.addRolePermit(permitDetail.getId(), roleId); // 将新的角色权限关系加入到redis中
						}
						permissionEntitys.add(permission);
						isSaveFlag = true;
					}
				}
			}
			if (isSaveFlag)
			{
				batchInsert(permissionEntitys);
			}
			List<String> ids = new ArrayList<>();
			List<Permission> needToRemove = new ArrayList<Permission>();
			for (Map.Entry<String, Permission> entry : permissionMap.entrySet())
			{
				if (!newPermits.contains(entry.getKey()))
				{// 新的角色权限不存在该权限关系,则删除
					Permission permission = entry.getValue();
					ids.add(permission.getId());
					isDelFlag = true;
					needToRemove.add(permission);
				}
			}
			if (isDelFlag)
			{ // 有需要删除的权限数据
				permissionRepository.removePermissionHardByIds(ids); // 删除数据库的权限数据
				securityResourceInit.removePermissionRole(roleId, needToRemove); // 移除redis中的权限角色数据
				securityResourceInit.removeRolePermit(roleId, needToRemove); // 移除redis中的角色权限数据

			}
		}
		catch (Exception e)
		{
			log.error(e.getMessage());
		}
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	public void addMember(String roleId, List<String> userIds) throws Exception
	{
		List<UserRole> existUserRoles = userRoleService.findByRoleId(roleId);
		List<String> existUserIds = existUserRoles.stream().map(UserRole::getUserId).collect(Collectors.toList());
		List<UserRole> needToAdd = new ArrayList<UserRole>();
		List<String> needToRemove = new ArrayList<String>();
		List<String> needToRefresh = new ArrayList<String>();
		for (String userId : userIds)
		{
			if (!existUserIds.contains(userId))
			{
				needToRefresh.add(userId);
				UserRole userRole = new UserRole();
				userRole.setRoleId(roleId);
				userRole.setUserId(userId);
				needToAdd.add(userRole);
			}
		}
		for (String userId : existUserIds)
		{
			if (!userIds.contains(userId))
			{
				needToRefresh.add(userId);
				needToRemove.add(userId);
			}
		}
		userRoleService.batchInsert(needToAdd); // 批量添加
		existUserRoles.stream().filter(userRole ->
		{ // 删除
			return needToRemove.contains(userRole.getUserId());
		}).forEach(userRole ->
		{
			userRoleService.deleteById(userRole.getId());
		});
		securityResourceInit.refreshUserRole(needToRefresh);
	}

	@Override
	public void removeMember(String roleId, List<String> userIds) throws Exception
	{
		userIds.forEach(userId ->
		{
			userRoleService.deleteByRoleIdAndUserId(roleId, userId);
		});
		securityResourceInit.refreshUserRole(userIds);
	}

	@Override
	public List<Permission> listUrlPermission()
	{
		String delFlag = Constant.operate.YES;
		String type_url = Constant.authority.URL;
		List<String> type = new ArrayList<String>();
		type.add(type_url);
		return permissionRepository.findByDelFlagAndTypeIn(delFlag, type);
	}

	@Override
	public List<String> findByTypeAndRoleIdIn(List<String> roleIds, String type)
	{
		String delFlag = Constant.operate.YES;
		return permissionRepository.findByDelFlagAndTypeAndRoleIdIn(delFlag, type, roleIds);
	}

	@Transactional
	@Override
	public void removeByRoleId(String roleIds)
	{
		String[] arr = roleIds.split(StrUtil.COMMA);
		//roleId列表
		List<String> roleIdList = Arrays.asList(arr);
		//获取roleId列表对应的权限
		List<Permission> permissionList = permissionRepository.findByRoleIdInAndDelFlag(roleIdList, Constant.operate.YES);
		//按roleId分组
		Map<String, List<Permission>> map = permissionList.stream().collect(Collectors.groupingBy(Permission::getRoleId));
		for(Map.Entry<String, List<Permission>> entry : map.entrySet())
		{
			securityResourceInit.removePermissionRole(entry.getKey(), entry.getValue());
		}
		permissionRepository.removeByRoleIdIn(roleIdList);
	}

	private List<Permission> findAllByRoleId(String roleId)
	{
		return permissionRepository.findByRoleIdAndDelFlag(roleId, Constant.operate.YES);
	}

	@Override
	@Async
	public void updatePermission(String menuId, String operateBtns, String tableBtns, String oldOperateBtns,
			String oldTableBtns)
	{
		if ((Util.blank.isBlank(oldOperateBtns) || oldOperateBtns.equals(""))
				&& (Util.blank.isBlank(oldTableBtns) || oldTableBtns.equals("")))
		{
			return;
		}
		Set<String> oldBtns = new HashSet<String>();
		Set<String> newBtns = new HashSet<String>();
		if (Util.blank.isNotBlank(operateBtns) && !operateBtns.equals(""))
		{ // 新的功能按钮不为空
			newBtns.addAll(Arrays.asList(operateBtns.split(",")));
		}
		if (Util.blank.isNotBlank(tableBtns) && !tableBtns.equals(""))
		{ // 新的表格按钮不为空
			newBtns.addAll(Arrays.asList(tableBtns.split(",")));
		}
		List<String> needToDeletePermissions = compare(menuId, newBtns, oldBtns);
		if (!needToDeletePermissions.isEmpty())
		{
			permissionRepository.deleteByResourceDataIdIn(needToDeletePermissions);
			List<Permission> listPermission = permissionRepository.findByResourceDataIdIn(needToDeletePermissions);
			securityResourceInit.removePermission(listPermission);
		}
	}

	/**
	 * 比较获取需要删除的按钮权限
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-10-29 14:08:42
	 *       </p>
	 * @param menuId
	 * @param newBtns
	 * @param oldBtns
	 * @return
	 *         </p>
	 */
	private List<String> compare(String menuId, Set<String> newBtns, Set<String> oldBtns)
	{
		List<String> needToDeletePermissions = new ArrayList<String>();
		if (!newBtns.isEmpty())
		{
			for (String oldBtn : oldBtns)
			{
				if (!newBtns.contains(oldBtn))
				{
					needToDeletePermissions.add(menuId + oldBtn);
				}
			}
		}
		else
		{
			for (String oldBtn : oldBtns)
			{
				needToDeletePermissions.add(menuId + oldBtn);
			}
		}
		return needToDeletePermissions;
	}

	@Override
	public void deleteByResourceDataId(List<String> listMenuId)
	{
		// redis数据库中的数据会在其他地方调用删除，此处只进行mysql数据库的清空 具体调用 menuService -> removeMenu
		for (String menuId : listMenuId)
		{
			permissionRepository.deleteByResourceDataIdContaining(menuId);
		}
	}

	@Override
	public List<Permission> listPermission()
	{
		List<String> type = new ArrayList<String>();
		type.add(Constant.authority.URL);
		return permissionRepository.findByDelFlagAndTypeIn(Constant.operate.YES, type);
	}

	@Override
	public Map<String, Object> getTree(String roleId)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		List<ZtreeEntity> list = new ArrayList<ZtreeEntity>();
		List<Permission> permissionList = permissionRepository.findByRoleIdAndDelFlag(roleId, Constant.operate.YES); // 查询该角色对应的所有权限
		List<String> permissionMenuIdList = permissionList.stream().map(Permission::getResourceDataId)
				.collect(Collectors.toList()); // 对应权限的所有菜单id及资源id
		List<Menu> menuList = menuService.listEffectiveMenu(); // 查询所有有效的菜单
		List<Dictionary> btnList = dictionaryService.findByParentIdsContainingAndTypeNot(
				dictionaryService.listByValue(Constant.authority.TYPE_OPERATEBTN).get(0).getId()); // operateBtn一定是目录结构节点且只有一个,查询operateBtn节点下的所有按钮字典数据
		for (Menu menu : menuList)
		{
			if (!menu.getType().equals(MenuType.URL.getCode()))
			{// 模块或系统类型
				list.add(getMenuZtreeEntity(menu, permissionMenuIdList));
			}
			else
			{// url请求类型
				list.add(getResourceZtreeEntity(menu, permissionMenuIdList));
				if (StrUtil.isNotBlank(menu.getOperateBtns()))
				{ // 功能按钮项不为空
					list.addAll(getBtnZtreeEntity(menu, btnList, permissionMenuIdList));
				}
			}
		}
		map.put("list", renderAsTree(list));
		return map;
	}

	private List<ZtreeEntity> renderAsTree(List<ZtreeEntity> list)
	{
		List<ZtreeEntity> result = new ArrayList<ZtreeEntity>();
		for (ZtreeEntity ztreeEntity : list)
		{
			for (ZtreeEntity child : list)
			{
				if (ztreeEntity.getId().equals(child.getParentId()))
				{
					ztreeEntity.setChild(child);
				}
			}
		}
		for (ZtreeEntity ztreeEntity : list)
		{
			if (ztreeEntity.getType().equals(Constant.authority.SYSTEM))
			{
				result.add(ztreeEntity);
			}
		}
		return result;
	}

	/**
	 * 将权限资源对象下的按钮封装成ZtreeEntity对象
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月24日上午11:32:28
	 *       </p>
	 * @param menu
	 * @param btnList
	 * @param permissionMenuIdList
	 * @return
	 * </p>
	 */
	private List<ZtreeEntity> getBtnZtreeEntity(Menu menu, List<Dictionary> btnList, List<String> permissionMenuIdList)
	{
		List<ZtreeEntity> list = new ArrayList<ZtreeEntity>();
		Set<String> btnSet = new HashSet<String>();
		String url = menu.getRouter();
		String urlPrefix = menu.getRouter().substring(0, url.lastIndexOf("/") + 1);// 获取链接的前缀
		if (StrUtil.isNotBlank(menu.getOperateBtns()))
		{
			btnSet.addAll(Arrays.asList(menu.getOperateBtns().split(",")));
		}
		for (Dictionary dictionary : btnList)
		{
			if (btnSet.contains(dictionary.getDisplayValue()))
			{
				String url1 = urlPrefix + dictionary.getDisplayValue();
				ZtreeEntity ztreeEntity = new ZtreeEntity();
				String id = menu.getId() + dictionary.getDisplayValue();
				ztreeEntity.setId(id);
				ztreeEntity.setParentId(menu.getId());
				ztreeEntity.setText(dictionary.getDisplayName());
				ztreeEntity.setType(Constant.authority.BTNS);
				ztreeEntity.setActionUrl(url1);
				ztreeEntity.setChildren(new ArrayList<ZtreeEntity>());
				if (permissionMenuIdList.contains(id))
				{
					ztreeEntity.setChecked(true);
				}
				list.add(ztreeEntity);
			}
		}
		return list;
	}

	/**
	 * 将权限资源对象封装成ZtreeEntity对象
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月24日上午11:23:36
	 *       </p>
	 * @param menu
	 * @param permissionMenuIdList
	 * @return
	 * </p>
	 */
	private ZtreeEntity getResourceZtreeEntity(Menu menu, List<String> permissionMenuIdList)
	{
		ZtreeEntity ztreeEntity = new ZtreeEntity();
		ztreeEntity.setId(menu.getId());
		ztreeEntity.setParentId(menu.getParentId());
		ztreeEntity.setText(menu.getName());
		ztreeEntity.setActionUrl(menu.getRouter());
		ztreeEntity.setType(Constant.authority.URL);
		ztreeEntity.setChildren(new ArrayList<ZtreeEntity>());
		if (permissionMenuIdList.contains(menu.getId()))
		{
			ztreeEntity.setChecked(true);
		}
		return ztreeEntity;
	}

	/**
	 * 将Menu对象封装成ZtreeEntity对象
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2020年11月24日上午10:51:26
	 *       </p>
	 * @param menu
	 * @param permissionMenuIdList
	 * @return
	 * </p>
	 */
	private ZtreeEntity getMenuZtreeEntity(Menu menu, List<String> permissionMenuIdList)
	{
		ZtreeEntity ztreeEntity = new ZtreeEntity();
		ztreeEntity.setId(menu.getId());
		ztreeEntity.setParentId(menu.getParentId());
		ztreeEntity.setParentIds(menu.getParentIds());
		ztreeEntity.setText(menu.getName());
		ztreeEntity.setCode(menu.getCode());
		ztreeEntity.setActionUrl(menu.getRouter());
		ztreeEntity.setIconSkin(menu.getIcon());
		ztreeEntity.setType(menu.getType().equals("1") ? Constant.authority.SYSTEM : Constant.authority.MODULE);
		ztreeEntity.setChildren(new ArrayList<ZtreeEntity>());
		if (permissionMenuIdList.contains(menu.getId()))
		{
			ztreeEntity.setChecked(true);
		}
		return ztreeEntity;
	}

	@Override
	public List<Permission> findByMenuIdContaining(String btnStr)
	{
		return permissionRepository.findByDelFlagAndResourceDataIdContaining(Constant.operate.YES, btnStr);
	}

	@Override
	public List<Permission> findByDelFlagAndResourceDataIdContaining(String delFlag, String resourceDataId)
	{
		return permissionRepository.findByDelFlagAndResourceDataIdContaining(delFlag, resourceDataId);
	}

	@Override
	public void deleteBtnsByResourceId(String id, List<String> delBtns)
	{
		List<String> ids = delBtns.stream().map(btn ->
		{
			return id + btn;
		}).collect(Collectors.toList());
		List<Permission> needToRemove = permissionRepository.findByResourceDataIdIn(ids);
		Map<String, List<Permission>> removeMap = needToRemove.stream()
				.collect(Collectors.groupingBy(Permission::getRoleId, Collectors.toList()));
		permissionRepository.deleteByResourceDataIdIn(ids); // 删除数据库中的信息
		for (Map.Entry<String, List<Permission>> entry : removeMap.entrySet())
		{
			securityResourceInit.removePermissionRole(entry.getKey(), entry.getValue()); // 移除redis中的权限角色数据
			securityResourceInit.removeRolePermit(entry.getKey(), entry.getValue()); // 移除redis中的角色权限数据
		}
	}

	@Override
	public List<User> getUserRole(String roleId)
	{
		List<UserRole> listUserRole = userRoleService.findByRoleId(roleId);
		List<String> userIds = listUserRole.stream().map(UserRole::getUserId).collect(Collectors.toList());
		List<User> listUser = userService.findByDelFlag(Constant.operate.YES);
		listUser = listUser.stream().map(user ->
		{
			if (userIds.contains(user.getId()))
			{
				user.setCheck(true);
			}
			else
			{
				user.setCheck(false);
			}
			return user;
		}).collect(Collectors.toList());
		return listUser;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ZtreeEntity> getUserTree(String roleId)
	{
		List<ZtreeEntity> list = new ArrayList<ZtreeEntity>();
		List<UserRole> listUserRole = userRoleService.findByRoleId(roleId);
		List<Dept> listDept = deptService.listDept();
		List<User> listUser = userService.findByDelFlag(Constant.operate.YES);
		List<UserDept> listUserDept = userDeptService.listByDelFlag(Constant.operate.YES);
		List<String> checkedUserId = listUserRole.stream().map(UserRole::getUserId).collect(Collectors.toList());
		list.addAll(listDept.stream().map(dept -> dept.toZtree()).collect(Collectors.toList()));
		list.addAll(listUser.stream().map(user ->
		{
			ZtreeEntity userTreeNode = new ZtreeEntity();
			userTreeNode.setText(user.getUsername());
			userTreeNode.setId(user.getId());
			userTreeNode.setType("user");
			userTreeNode.setChecked(checkedUserId.contains(user.getId()));
			userTreeNode.setParentId(listUserDept.stream().filter(userDept ->
			{
				return userDept.getUserId().equals(user.getId());
			}).findFirst().get().getDeptId());
			return userTreeNode;
		}).collect(Collectors.toList()));
		return TreeUtil.toTree(list);
	}

}
