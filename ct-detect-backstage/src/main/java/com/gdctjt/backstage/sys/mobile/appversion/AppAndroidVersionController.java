package com.gdctjt.backstage.sys.mobile.appversion;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.PredicateUtils;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.enums.AppSystemTypeEnum;
import com.gdctjt.backstage.core.util.TokenUtil;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.mobile.appupdate.AppUpdate;
import com.gdctjt.backstage.sys.mobile.appupdate.IAppUpdateService;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.file.IFileFeign;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;

/**
 * app版本管理
 * 
 * @author xiaoqiang
 * @date 2020年6月8日
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/sys/bs/version/android")
@Api(tags = { "app版本管理" })
@SuppressWarnings("rawtypes")
public class AppAndroidVersionController extends BackController<AppVersion>
{

	private final IAppVersionService appVersionService;
	private final IAppUpdateService appUpdateService;
	private final IUserService userService;
	private final IRoleService roleService;
	private final TokenUtil tokenUtil;
	private final IFileFeign fileFeign;

	@PostMapping(value = "listPage")
	@ResponseBody
	@ApiOperation(value = "列表")
	public RestPageResult listPage(String search, String platform, String versionNum, Date startCreateDate,
			Date endCreateDate, String createBy, GridPageInfo gridPageInfo)
	{
		Page<AppVersion> page = appVersionService.listJson(search, AppSystemTypeEnum.ANDROID.getValue(), versionNum, startCreateDate, endCreateDate,
				createBy, buildPageRequest(gridPageInfo));
		return toList(page);
	}

	@PostMapping(value = "add")
	@ApiOperation(value = "添加ios版本数据")
	public RestResult<?> add()
	{
		AppVersion appVersion = new AppVersion();
		appVersion.setPlatform(AppSystemTypeEnum.ANDROID.getValue());
		List<ZtreeEntity> userTree = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roleTree = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		Map<String, Object> extMap = new HashMap<>(2);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toAddEditExt(appVersion, extMap);
	}

	@GetMapping(value = "/show")
	@ApiOperation(value = "查看")
	public RestResult<?> show(@RequestParam("id") String id)
	{
		AppVersion appVersion = this.appVersionService.getOne(id);
		List<ZtreeEntity> userTree = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roleTree = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		List<AppUpdate> appUpdateList = this.appUpdateService.findByObjectId(id);
		if (Util.blank.isNotBlank(appUpdateList))
		{
			List<String> roleIdList = appUpdateList.stream().map(AppUpdate::getRoleId).distinct().collect(Collectors.toList());
			CollectionUtils.filter(roleIdList, PredicateUtils.notNullPredicate());
			appVersion.setRoleIds(CollectionUtil.isNotEmpty(roleIdList) ? StrUtil.join(StrUtil.COMMA, roleIdList) : "");
			if (CollectionUtil.isNotEmpty(roleIdList))
			{
				roleTree.forEach(tree -> {if(roleIdList.contains(tree.getId())){tree.setChecked(true);}});
			}
			List<String> userIdList = appUpdateList.stream().map(AppUpdate::getUserId).collect(Collectors.toList());
			CollectionUtils.filter(userIdList, PredicateUtils.notNullPredicate());
			appVersion.setUserIds(CollectionUtil.isNotEmpty(userIdList) ? StrUtil.join(StrUtil.COMMA, userIdList) : "");
			if (CollectionUtil.isNotEmpty(userIdList))
			{
				userTree.forEach(tree ->
				{
					if (userIdList.contains(tree.getId()))
					{
						tree.setChecked(true);
					}
				});
			}
		}
		Map<String, Object> extMap = new HashMap<>(2);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toShowExt(appVersion, extMap);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑")
	public RestResult<?> edit(@RequestParam("id") String id)
	{
		AppVersion appVersion = this.appVersionService.getOne(id);
		List<ZtreeEntity> userTree = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roleTree = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		List<AppUpdate> appUpdateList = this.appUpdateService.findByObjectId(id);
		if (Util.blank.isNotBlank(appUpdateList))
		{
			List<String> roleIdList = appUpdateList.stream().map(AppUpdate::getRoleId).distinct().collect(Collectors.toList());
			CollectionUtils.filter(roleIdList, PredicateUtils.notNullPredicate());
			appVersion.setRoleIds(CollectionUtil.isNotEmpty(roleIdList) ? StrUtil.join(StrUtil.COMMA, roleIdList) : "");
			if (CollectionUtil.isNotEmpty(roleIdList))
			{
				roleTree.forEach(tree -> {if(roleIdList.contains(tree.getId())){tree.setChecked(true);}});
			}
			List<String> userIdList = appUpdateList.stream().filter(app -> StrUtil.isNotBlank(app.getUserId()))
					.map(AppUpdate::getUserId).collect(Collectors.toList());
			CollectionUtils.filter(userIdList, PredicateUtils.notNullPredicate());
			appVersion.setUserIds(CollectionUtil.isNotEmpty(userIdList) ? StrUtil.join(StrUtil.COMMA, userIdList) : "");
			if (CollectionUtil.isNotEmpty(userIdList))
			{
				userTree.forEach(tree ->
				{
					if (userIdList.contains(tree.getId()))
					{
						tree.setChecked(true);
					}
				});
			}
		}
		Map<String, Object> extMap = new HashMap<>(1);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toAddEditExt(appVersion, extMap);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody AppVersion appVersion)
	{
		if (appVersion.getVersionNum().length() > 8)
		{
			return new RestResult<>(500, "版本号长度最多8位");
		}
		String userIds = appVersion.getUserIds();
		String roleIds = appVersion.getRoleIds();
		appVersion = this.appVersionService.saveOrUpdate(appVersion);
		appVersion.setUserIds(userIds);
		appVersion.setRoleIds(roleIds);
		this.appUpdateService.save(appVersion);
		return toShow(appVersion);
	}

	@DeleteMapping(value = "remove")
	@ApiOperation(value = "删除")
	public RestResult<?> remove(@RequestBody List<String> ids)
	{
		boolean removeByIds = appVersionService.removeByIds(ids);
		if (removeByIds)
		{
			this.appUpdateService.removeByObjectIdIn(ids);
			return RestResult.success();
		}
		return RestResult.failure();
	}

	@PostMapping(value = "getLastEntity")
	@ApiOperation(value = "获取最新的实体")
	@Ignore
	public RestResult<AppVersion> getLastEntity()
	{
		AppUpdate appUpdate = appUpdateService.findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(AppSystemTypeEnum.ANDROID.getValue(), getUserId());
		AppVersion appVersion = null;
		if (ObjectUtil.isNotNull(appUpdate))
		{
			appVersion = appVersionService.getOne(appUpdate.getObjectId());
			RestResult<Map<String,List<String>>> result = fileFeign.getPreviewUrlMap(Arrays.asList(appVersion.getSessionId()));
			if(200 == result.getCode()) 
			{
				Map<String, List<String>> map = result.getData();
				if(map.containsKey(appVersion.getSessionId())) 
				{
					List<String> list = map.get(appVersion.getSessionId());
					if(CollectionUtil.isNotEmpty(list)) 
					{
						appVersion.setDownloadLink(list.get(0));
					}
				}
			}
		}
		return RestResult.ok(appVersion);
	}
	
	@PostMapping(value = "/open/androidDownloadLink")
	@ResponseBody
	@ApiOperation(value = "二维码")
	public RestResult getAndroidErWeiMa(String dt)
	{
		if (StrUtil.isBlank(dt) || !tokenUtil.validateKey(dt))
		{
			return RestResult.customError("token校验失败！");
		}
		AppVersion appVersion = appVersionService.findLatest(AppSystemTypeEnum.ANDROID.getValue());
		return toShow(appVersion);
	}
}
