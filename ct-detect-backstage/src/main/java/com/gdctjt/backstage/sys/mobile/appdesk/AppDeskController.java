package com.gdctjt.backstage.sys.mobile.appdesk;

import com.gdctjt.backstage.core.constant.AppSystemTypeEnum;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.backstage.sys.mobile.appdeskshow.AppDeskShow;
import com.gdctjt.backstage.sys.mobile.appdeskshow.AppDeskShowService;
import com.gdctjt.core.model.BaseEntity;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * app工作台 视图层
 * 
 * @author durenniu
 * @date 2019年7月31日
 */
@RestController
@RequestMapping("/sys/bs/mobile/appDesk")
@RequiredArgsConstructor
@Api(tags = { "app工作台模块" })
@Validated
public class AppDeskController extends BackController<AppDesk>
{
	private final IAppDeskService appDeskService;
	private final IUserService userService;
	private final IRoleService roleService;
	private final IUserRoleService roleUserService;
	private final AppDeskShowService appDeskShowService;


	@GetMapping(value = "/getTree")
	@ApiOperation(value = "获取app工作台")
	public RestResult<?> getAppDeskTree(@RequestParam(value = "appSystemType", defaultValue = "android") String appSystemType)
	{
		List<ZtreeEntity> tree = this.appDeskService.findAppDeskZtree(appSystemType);
		Map<String, Object> map = new HashMap<>();
		map.put("tree", TreeUtil.toTree(tree));
		return toOpExt(map);
	}

	@GetMapping(value = "/add")
	@ApiOperation(value = "添加app工作台信息")
	public RestResult<?> add()
	{
		Map<String, Object> map = new HashMap<>(4);
		List<ZtreeEntity> users = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roles = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		map.put("users", users);
		map.put("roles", roles);
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("appSystemType", "appSystemType");
		return toAddEditExt(new AppDesk(), fieldNameAndDictValueMap, map);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑app工作台信息.")
	public RestResult<?> edit(@NotBlank @RequestParam("id")String id)
	{
		Map<String, Object> map = new HashMap<>(4);
		List<ZtreeEntity> users = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roles = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		AppDesk appDesk = this.appDeskService.getOne(id);
		map.put("users", users);
		map.put("roles", roles);
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("appSystemType", "appSystemType");
		return toAddEditExt(appDesk, fieldNameAndDictValueMap, map);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或者更新app工作台信息")
	public RestResult<?> save(@RequestBody AppDeskDTO appDesk)
	{
		AppDesk desk = new AppDesk();
		BeanUtils.copyProperties(appDesk, desk);
		desk.setUserIds(appDesk.getUser());
		desk = appDeskService.saveOrUpdate(desk);
		List<String> userList;
		List<String> roleUserId;
		List<AppDeskShow> deskShowList = new ArrayList<>();
		if (Util.blank.isNotBlank(desk.getUserIds()))
		{
			// userIds不为空时，先删除show表中该功能的所有旧数据，然后再新增该功能的新数据
			userList = Arrays.asList(desk.getUserIds().split(","));
			this.appDeskShowService.deleteByChildrenMenuIdIn(Collections.singletonList(desk.getId()));
			for (String s : userList)
			{
				AppDeskShow deskShow = new AppDeskShow();
				deskShow.setIsShow(desk.getIsShow());
				deskShow.setUserIds(s);
				deskShow.setChildrenMenuId(desk.getId());
				deskShowList.add(deskShow);
			}
			this.appDeskShowService.batchUpdate(deskShowList);
		} 
		else if (Util.blank.isNotBlank(desk.getRoleIds()))
		{
			// role不为空时，先删除show表中该功能的所有旧数据，然后再新增该功能的新数据
			List<String> roleUserList = Arrays.asList(desk.getRoleIds().split(","));
			roleUserId = (this.roleUserService.findByRoleIdIn(roleUserList)).parallelStream().map(UserRole::getUserId)
					.collect(Collectors.toList());
			this.appDeskShowService.deleteByChildrenMenuIdIn(Collections.singletonList(desk.getId()));
			for (String s : roleUserId)
			{
				AppDeskShow deskShow = new AppDeskShow();
				deskShow.setIsShow(desk.getIsShow());
				deskShow.setUserIds(s);
				deskShow.setChildrenMenuId(desk.getId());
				deskShowList.add(deskShow);
			}
			this.appDeskShowService.batchUpdate(deskShowList);
		} else
		{
			// 所有人可见，先删除show表中该功能的所有旧数据，然后再新增该功能的新数据
			List<String> userIdAll = this.userService.list().parallelStream().map(User::getId)
					.collect(Collectors.toList());
			this.appDeskShowService.deleteByChildrenMenuIdIn(Collections.singletonList(desk.getId()));
			for (String s : userIdAll)
			{
				AppDeskShow deskShow = new AppDeskShow();
				deskShow.setIsShow(desk.getIsShow());
				deskShow.setUserIds(s);
				deskShow.setChildrenMenuId(desk.getId());
				deskShowList.add(deskShow);
			}
			this.appDeskShowService.batchUpdate(deskShowList);
		}
		if (Util.blank.isNotBlank(desk))
		{
			return toOpSuccess();
		}
		else
		{
			return toOpFailure();
		}
	}

	@ApiImplicitParam(name = "id", value = "主键id", paramType = "query")
	@PostMapping(value = "/remove")
	public RestResult remove(@NotBlank @RequestParam("id") String id)
	{
		List<AppDesk> appDesks = this.appDeskService.findByParentIdOrId(id);
		List<String> idList = appDesks.parallelStream().map(BaseEntity::getId).collect(Collectors.toList());
		this.appDeskShowService.deleteByChildrenMenuIdIn(idList);
		boolean removeFlag = appDeskService.removeByIds(id);
		return removeFlag ? toOpSuccess() : toOpFailure();
	}

	@GetMapping(value = "/getAppDeskShow")
	@ApiOperation(value = "获取app权限默认工作台")
	public RestResult<Map<String, Object>> getAppDeskShow(GridPageInfo pageInfo)
	{
		List<String> roleUserList = getUserRoles();
		Map<String, Object> map = new HashMap<>();
		List<AppDesk> list = this.appDeskShowService.findByIsShowAndUserIds(getUserId(), roleUserList,
				buildPageRequest(pageInfo));
		map.put("list", list);
		return toOpExt(map);
	}

	@GetMapping(value = "/getAppDeskPermission")
	@ApiOperation(value = "获取app权限工作台")
	public RestResult<Map<String, Object>> getAppDeskPermission(@NotBlank @RequestParam("appSystemType") String appSystemType)
	{
		if (Util.blank.isBlank(appSystemType))
		{
			appSystemType = AppSystemTypeEnum.ANDROID.getValue();
		} else if (appSystemType.equals(AppSystemTypeEnum.IOS.getValue()))
		{
			appSystemType = AppSystemTypeEnum.ANDROID.getValue();
		}
		String userId = this.getUserId();
		List<String> roleUserList = getUserRoles();
		GridPageInfo pageInfo = new GridPageInfo();
		pageInfo.setPageSize(100);
		pageInfo.setPageNum(1);
		// list为获取到当前用户有权限的数据
		List<AppDesk> list = this.appDeskService.search(userId, roleUserList, appSystemType,
				buildPageRequest(pageInfo));
		List<AppDesk> parent = new ArrayList<>();
		// 如果子权限有父权限没有的权限，将子权限赋值给父权限
		// ids存储获取到本人有权限的数据的id
		List<String> ids = list.parallelStream().map(BaseEntity::getId).collect(Collectors.toList());
		for (AppDesk appDesk : list)
		{
			// 该数据不能为一级树（'parentId'为'root'）并且当前用户没有该数据的父级树权限
			if (!"root".equals(appDesk.getParentId()) && !ids.contains(appDesk.getParentId()))
			{
				AppDesk newAppDesk = this.appDeskService.getOne(appDesk.getParentId());
				// 获取父权限的userIds
				List<String> userPId = Util.blank.isNotBlank(newAppDesk.getUserIds())
						? Arrays.asList(newAppDesk.getUserIds().split(","))
						: null;
				// 获取子权限的userIds
				List<String> userCId = Util.blank.isNotBlank(appDesk.getUserIds())
						? Arrays.asList(appDesk.getUserIds().split(","))
						: null;
				// 获取父权限的role
				List<String> rolePId = Util.blank.isNotBlank(newAppDesk.getRoleIds())
						? Arrays.asList(newAppDesk.getRoleIds().split(","))
						: null;
				// 获取子权限的role
				List<String> roleCId = Util.blank.isNotBlank(appDesk.getRoleIds())
						? Arrays.asList(appDesk.getRoleIds().split(","))
						: null;
				if (Util.blank.isNotBlank(userPId) || Util.blank.isNotBlank(userCId))
				{
					newAppDesk.setUserIds(Objects.requireNonNull(combine(userPId, userCId)).parallelStream().filter(i -> !i.isEmpty())
							.collect(Collectors.joining(",")));
				}
				if (Util.blank.isNotBlank(rolePId) || Util.blank.isNotBlank(roleCId))
				{
					newAppDesk.setRoleIds(Objects.requireNonNull(combine(rolePId, roleCId)).parallelStream().filter(i -> !i.isEmpty())
							.collect(Collectors.joining(",")));
				}
				appDeskService.saveOrUpdate(newAppDesk);
			}
		}
		for (AppDesk appDesk : list)
		{
			if ("root".equals(appDesk.getParentId()))
			{
				parent.add(appDesk);
			}
		}
		parent.sort(order());
		for (AppDesk rootAppMenu : parent)
		{
			List<AppDesk> listChildAppMenu = getListChildrenAppMenu(rootAppMenu.getId(), list);
			rootAppMenu.setChildrenMenu(listChildAppMenu);
		}
		Map<String, Object> map = new HashMap<>();
		map.put("list", parent);
		return toOpExt(map);
	}

	@PostMapping(value = "/dragDrop")
	@ApiOperation(value = "拖拽菜单信息")
	public RestResult<?> dragDrop(@RequestBody ZtreeEntity ztreeEntity)
	{
		return RestResult.moveTreeNode(dragDropTree(ztreeEntity));
	}

	/**
	 *  排序
	 * @author zhangke
	 * @date 2021/7/9 14:36
	 */
	private Comparator<AppDesk> order()
	{
		return (o1, o2) ->
		{
			if (!o1.getSortOrder().equals(o2.getSortOrder()))
			{
				return (int) (o1.getSortOrder() - o2.getSortOrder());
			}
			return 0;
		};
	}

	/**
	 *  合并并去重
	 * @author zhangke
	 * @date 2021/7/9 14:36
	 */
	private List<String> combine(List<String> listA, List<String> listB)
	{
		if (Util.blank.isBlank(listA) && Util.blank.isNotBlank(listB))
		{
			return listB;
		}
		if (Util.blank.isBlank(listB) && Util.blank.isNotBlank(listA))
		{
			return listA;
		}
		if (Util.blank.isBlank(listA) && Util.blank.isBlank(listB))
		{
			return null;
		}
		return Stream.of(listA, listB).flatMap(Collection::stream).distinct()
				.collect(Collectors.toList());
	}

	private List<AppDesk> getListChildrenAppMenu(String id, List<AppDesk> allAppMenu)
	{
		List<AppDesk> listChildAppMenu = new ArrayList<>();
		for (AppDesk appMenu : allAppMenu)
		{
			appMenu.setUserIds("");
			if (appMenu.getParentId().contains(id))
			{
				listChildAppMenu.add(appMenu);
			}
		}
		for (AppDesk childMenu : listChildAppMenu)
		{
			childMenu.setChildrenMenu(getListChildrenAppMenu(childMenu.getId(), allAppMenu));
		}
		return listChildAppMenu;
	}
}
