package com.gdctjt.backstage.sys.mobile.appversion;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.controller.BackController;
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
import com.gdctjt.feign.upload.file.AttachmentVO;
import com.gdctjt.feign.upload.file.IFileFeign;
import com.google.gson.Gson;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * app版本管理
 * @author xiaoqiang
 * @date 2020年6月8日
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/sys/bs/mobile/appversion")
@Api(tags = {"app版本管理"})
public class AppVersionController extends BackController<AppVersion> {

	private final IAppVersionService appVersionService;
	private final IFileFeign fileFeign;
	private final IAppUpdateService appUpdateService;
	private final IUserService userService;
	private final IRoleService roleService;

	@GetMapping(value = "listJson")
	@ResponseBody
	@ApiOperation(value = "列表")
	public RestPageResult listJson (String search, String platform, String versionNum, Date startCreateDate, Date endCreateDate, String createBy, GridPageInfo gridPageInfo){
		Page<AppVersion> page = appVersionService.listJson(search,platform, versionNum, startCreateDate, endCreateDate,  createBy ,buildPageRequest(gridPageInfo));
		return toList(page);
	}
	
	@PostMapping(value = "/add")
	@ApiOperation(value = "添加")
	public RestResult<?> add(){
		AppVersion appVersion = new AppVersion();
		List<ZtreeEntity> userTree = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roleTree = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		Map<String, Object> extMap = new HashMap<>(2);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toAddEditExt(appVersion, extMap);
	}
	
	@GetMapping(value = "/show")
	@ApiOperation(value = "查看")
	public RestResult<?> show(@RequestParam("id") String  id) {
		AppVersion appVersion = this.appVersionService.getOne(id);
		List<ZtreeEntity> userTree = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roleTree = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		List<AppUpdate> appUpdateList = this.appUpdateService.findByObjectId(id);
		if (Util.blank.isNotBlank(appUpdateList))
		{
			List<String> roleIdList = appUpdateList.stream().map(AppUpdate::getRoleId).distinct().collect(Collectors.toList());
			appVersion.setRoleIds(CollectionUtil.isNotEmpty(roleIdList) ? StrUtil.join(StrUtil.COMMA, roleIdList) : "");
			if (CollectionUtil.isNotEmpty(roleIdList))
			{
				roleTree.forEach(tree -> {if(roleIdList.contains(tree.getId())){tree.setChecked(true);}});
			}
			List<String> userIdList = appUpdateList.stream().map(AppUpdate::getUserId).collect(Collectors.toList());
			appVersion.setUserIds(CollectionUtil.isNotEmpty(userIdList) ? StrUtil.join(StrUtil.COMMA, userIdList) : "");
			if (CollectionUtil.isNotEmpty(userIdList))
			{
				userTree.forEach(tree -> {if(userIdList.contains(tree.getId())){tree.setChecked(true);}});
			}
			appVersion.setScopeType(appUpdateList.get(0).getScopeType());
		}
		Map<String, Object> extMap = new HashMap<>(2);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toShowExt(appVersion, extMap);
	}

	@GetMapping(value = "/edit")
	@ApiOperation(value = "编辑")
	public RestResult<?> edit(@RequestParam("id") String  id){
		AppVersion appVersion = this.appVersionService.getOne(id);
		List<ZtreeEntity> userTree = this.userService.list().stream().map(User::toZtree).collect(Collectors.toList());
		List<ZtreeEntity> roleTree = this.roleService.list().stream().map(Role::toZtree).collect(Collectors.toList());
		List<AppUpdate> appUpdateList = this.appUpdateService.findByObjectId(id);
		if (Util.blank.isNotBlank(appUpdateList))
		{
			List<String> roleIdList = appUpdateList.stream().filter(app -> StrUtil.isNotBlank(app.getRoleId())).map(AppUpdate::getRoleId).distinct().collect(Collectors.toList());
			appVersion.setRoleIds(CollectionUtil.isNotEmpty(roleIdList) ? StrUtil.join(StrUtil.COMMA, roleIdList) : "");
			if (CollectionUtil.isNotEmpty(roleIdList))
			{
				roleTree.forEach(tree -> {if(roleIdList.contains(tree.getId())){tree.setChecked(true);}});
			}
			List<String> userIdList = appUpdateList.stream().filter(app -> StrUtil.isNotBlank(app.getUserId())).map(AppUpdate::getUserId).collect(Collectors.toList());
			appVersion.setUserIds(CollectionUtil.isNotEmpty(userIdList) ? StrUtil.join(StrUtil.COMMA, userIdList) : "");
			if (CollectionUtil.isNotEmpty(userIdList))
			{
				userTree.forEach(tree -> {if(userIdList.contains(tree.getId())){tree.setChecked(true);}});
			}
			appVersion.setScopeType(appUpdateList.get(0).getScopeType());
		}
		Map<String, Object> extMap = new HashMap<>(2);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toAddEditExt(appVersion, extMap);
	}
	
	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody AppVersion appVersion){
		// 版本名称校验
//		String regex = "^([1-9]\\d|[1-9])(\\.([1-9]\\d|\\d)){2}$";
//		boolean matches = appVersion.getVersionName().matches(regex);
//		if (!matches)
//		{
//			return new RestResult<>(500, "版本名称不符合规则");
//		}
//		if (appVersion.getVersionNum().length() > 8)
//		{
//			return new RestResult<>(500, "版本号长度最多8位");
//		}
		AppUpdate appUpdate = new AppUpdate();
		BeanUtil.copyProperties(appVersion, appUpdate);
		appVersion = this.appVersionService.saveOrUpdate(appVersion);
		appUpdate.setObjectId(appVersion.getId());
		appUpdate.setObjectType(appVersion.getPlatform());
		this.appUpdateService.save(appUpdate);
		return toShow(appVersion);
	}
	
	@DeleteMapping(value = "remove")
	@ApiOperation(value = "删除")
	public RestResult<?> remove(@RequestParam("ids") String  ids) {
		this.appUpdateService.removeByIds(ids);
		boolean removeByIds = appVersionService.removeByIds(ids);
		if (removeByIds) {
			return RestResult.success();
		}
		return RestResult.failure();
	}

	@GetMapping(value = "getUrl")
	@ApiOperation(value = "下载链接")
	public RestResult<AppVersion> getUrl(String sessionId){
		List<AttachmentVO> minioList = fileFeign.findBySessionId(sessionId).getData();
		AppVersion androidVersionManage = new AppVersion();
		if(Util.blank.isNotBlank(minioList))
		{
			String attStr = new Gson().toJson(minioList.get(0));
			JSONObject attJson = JSONObject.parseObject(attStr);
			AttachmentVO attVO = JSONObject.toJavaObject(attJson, AttachmentVO.class);
			if((Util.blank.isNotBlank(attVO)) && Util.blank.isNotBlank(attVO.getBucketName()) && Util.blank.isNotBlank(attVO.getFileName())){
				String url = "/" + attVO.getBucketName() + "/" + attVO.getFileName();
				androidVersionManage.setHref(url);
			}
		}
		return RestResult.ok(androidVersionManage);
	}
	
	@PostMapping(value = "getLastEntity")
	@ApiOperation(value = "获取最新的实体")
	@Ignore
	public RestResult<AppVersion> getLastEntity(){
		String userId = getUserId();
		AppUpdate appUpdate = appUpdateService.findFirstByUserIdOrderByCreateDateDesc(userId);
		AppVersion appVersion = new AppVersion();
		if (ObjectUtil.isNotNull(appUpdate))
		{
			appVersion = appVersionService.getOne(appUpdate.getObjectId());
		}
		return RestResult.ok(appVersion);
	}
}
