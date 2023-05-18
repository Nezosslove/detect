package com.gdctjt.backstage.sys.mobile.appdesk;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.validation.constraints.NotBlank;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.enums.AppSystemTypeEnum;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.bs.userrole.IUserRoleService;
import com.gdctjt.backstage.sys.bs.userrole.UserRole;
import com.gdctjt.backstage.sys.mobile.appdeskshow.AppDeskShowService;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BaseEntity;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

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
	private final IUserRoleService userRoleService;
	private final AppDeskShowService appDeskShowService;


	@GetMapping(value = "/getTree")
	@ApiOperation(value = "获取app工作台")
	public RestResult<?> getAppDeskTree(@RequestParam(value = "appSystemType") String appSystemType)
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
		List<ZtreeEntity> users = this.userService.listByDelFlag(Constant.operate.YES).stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roles = this.roleService.listByDelFlag(Constant.operate.YES).stream().map(Role::toZtree).collect(Collectors.toList());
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
		List<ZtreeEntity> users = userService.listByDelFlag(Constant.operate.YES).stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roles = roleService.listByDelFlag(Constant.operate.YES).stream().map(Role::toZtree).collect(Collectors.toList());
		AppDesk appDesk = appDeskService.findById(id);
		map.put("users", users);
		map.put("roles", roles);
		Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
		fieldNameAndDictValueMap.put("appSystemType", "appSystemType");
		return toAddEditExt(appDesk, fieldNameAndDictValueMap, map);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存或者更新app工作台信息")
	public RestResult<?> save(@Validated @RequestBody AppDesk appDesk)
	{
		setParentIds(appDesk);
		appDesk = appDeskService.saveOrUpdate(appDesk);
		if(StrUtil.isBlank(appDesk.getParentId()))
		{
			appDesk.setParentId(Constant.entity.ROOT);
			appDesk.setParentIds(Constant.entity.ROOT);
		}
		List<String> userIdList;
		if (Util.blank.isNotBlank(appDesk.getUserIds()))
		{
			userIdList = Arrays.asList(appDesk.getUserIds().split(","));
		} 
		else if (Util.blank.isNotBlank(appDesk.getRoleIds()))
		{
			List<String> roleIdList = Arrays.asList(appDesk.getRoleIds().split(","));
			List<UserRole> userRoleList = userRoleService.findByRoleIdIn(roleIdList);
			userIdList = userRoleList.stream().map(UserRole::getUserId).collect(Collectors.toList());
		} else
		{
			List<User> userList = userService.listByDelFlag(Constant.operate.YES);
			userIdList = userList.stream().map(User::getId).collect(Collectors.toList());
		}
		appDeskShowService.saveAll(userIdList, appDesk);
		return toShow(appDesk);
	}

	@PostMapping(value = "/remove")
	@ApiOperation(value = "删除工作台信息")
	public RestResult remove(@NotBlank String id)
	{
		List<AppDesk> appDesks = this.appDeskService.findByParentIdOrId(id);
		List<String> idList = appDesks.stream().map(BaseEntity::getId).collect(Collectors.toList());
		this.appDeskShowService.deleteByChildrenMenuIdIn(idList);
		boolean removeFlag = appDeskService.removeByIds(id);
		return removeFlag ? toOpSuccess() : toOpFailure();
	}

	@Ignore
	@GetMapping(value = "/getAppDeskShow")
	@ApiOperation(value = "获取app权限默认工作台")
	public RestResult<Map<String, Object>> getAppDeskShow()
	{
		Pageable pageable = PageRequest.of(0, 100, Sort.by(Sort.Direction.ASC, Constant.field.FIELD_CREATEDATE));
		List<String> roleUserList = getUserRoles();
		List<AppDesk> list = this.appDeskShowService.findByIsShowAndUserIds(getUserId(),roleUserList, pageable);
		return toList(list);
	}

	@Ignore
	@GetMapping(value = "/getAppDeskPermission")
	@ApiOperation(value = "获取app权限工作台")
	public RestResult<Map<String, Object>> getAppDeskPermission(@RequestParam(value = "appSystemType", defaultValue = "app") String appSystemType)
	{
		//固定为app，防止安卓传入参数
		appSystemType = AppSystemTypeEnum.APP.getValue();
		String userId = this.getUserId();
		List<String> roleUserList = getUserRoles();
		Pageable pageable = PageRequest.of(0, 100, Sort.by(Sort.Direction.ASC, Constant.field.FIELD_CREATEDATE));
		// list为获取到当前用户有权限的数据
		List<AppDesk> list = this.appDeskService.search(userId, roleUserList, appSystemType, pageable);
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
		parent.sort(Comparator.comparing(AppDesk::getSortOrder));

		for (AppDesk rootAppMenu : parent)
		{
			List<AppDesk> listChildAppMenu = getListChildrenAppMenu(rootAppMenu.getId(), list);
			listChildAppMenu.sort(Comparator.comparing(AppDesk::getSortOrder));
			rootAppMenu.setChildrenMenu(listChildAppMenu);
		}
		return toList(parent);
	}

	@PostMapping(value = "/dragDrop")
	@ApiOperation(value = "拖拽菜单信息")
	public RestResult<?> dragDrop(@RequestBody ZtreeEntity ztreeEntity)
	{
		return RestResult.moveTreeNode(dragDropTree(ztreeEntity));
	}

	@GetMapping(value = "/validate/name")
	@ApiOperation(value = "验证名称唯一性.")
	public RestResult<Boolean> validateName(String id, @NotBlank String name)
	{
		return RestResult.ok(appDeskService.validateName(id, name));
	}

	@GetMapping(value = "/validate/code")
	@ApiOperation(value = "验证编码唯一性.")
	public RestResult<Boolean> validateCode(String id, @NotBlank String code)
	{
		return RestResult.ok(appDeskService.validateCode(id, code));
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
