package com.gdctjt.backstage.sys.mobile.appversion;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.PredicateUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.gdctjt.backstage.core.constant.AppSystemTypeEnum;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.core.util.TokenUtil;
import com.gdctjt.backstage.sys.bs.role.IRoleService;
import com.gdctjt.backstage.sys.bs.role.Role;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.sys.mobile.appupdate.AppUpdate;
import com.gdctjt.backstage.sys.mobile.appupdate.IAppUpdateService;
import com.gdctjt.backstage.sys.mobile.ioscode.IIosCodeService;
import com.gdctjt.backstage.sys.mobile.ioscode.IosCode;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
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
@RequestMapping(value = "/sys/bs/version/ios")
@Api(tags = { "IOS版本管理" })
@SuppressWarnings("rawtypes")
public class AppIOSVersionController extends BackController<AppVersion>
{

	private final IAppVersionService appVersionService;
	private final IAppUpdateService appUpdateService;
	private final IUserService userService;
	private final IIosCodeService iosCodeService;
	private final IRoleService roleService;
	private final TokenUtil tokenUtil;
	
	@Value("${business.ioslink:https://apps.apple.com/redeem?ctx=apps&code=}")
	private String ioslink;
	
	@PostMapping(value = "listPage")
	@ResponseBody
	@ApiOperation(value = "列表")
	public RestPageResult listPage(String search, String platform, String versionNum, Date startCreateDate,
			Date endCreateDate, String createBy, GridPageInfo gridPageInfo)
	{
		Page<AppVersion> page = appVersionService.listJson(search, AppSystemTypeEnum.IOS.getValue(), versionNum, startCreateDate, endCreateDate,
				createBy, buildPageRequest(gridPageInfo));
		return toList(page);
	}

	@PostMapping(value = "add")
	@ApiOperation(value = "添加ios版本数据")
	public RestResult<?> add()
	{
		AppVersion appVersion = new AppVersion();
		appVersion.setPlatform(AppSystemTypeEnum.IOS.getValue());
		appVersion.setDownloadLink(ioslink);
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
		Map<String, Object> extMap = new HashMap<>(2);
		extMap.put("userTree", userTree);
		extMap.put("roleTree", roleTree);
		return toAddEditExt(appVersion, extMap);
	}

	@PostMapping(value = "/save")
	@ApiOperation(value = "保存")
	public RestResult save(@RequestBody AppVersion appVersion)
	{
		// 版本名称校验
//		String regex = "(?!\\\\.)(\\\\d+(\\\\.\\\\d+)+)(?![\\\\d\\\\.])$";
		// 版本号校验
		String regex = "^([1-9]\\d|[1-9])(\\.([1-9]\\d|\\d)){2}$";
		boolean matches = appVersion.getVersionNum().matches(regex);
		if (!matches)
		{
			return toOpFailure("版本号不符合规则");
		}
		int getFlag = iosCodeService.countByDelFlag();
		if (getFlag < 300)
		{
			// 删除剩余的未消费的和已消费的全部兑换码
			iosCodeService.removeByVersionNum();
			return toOpFailure("兑换码数量不足，请重新上传兑换码");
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
			return toOpSuccess();
		}
		return toOpFailure();
	}


	@PostMapping(value = "getLastEntity")
	@ApiOperation(value = "获取最新的实体")
	@Ignore
	public RestResult<AppVersion> getLastEntity()
	{
		AppUpdate appUpdate = appUpdateService.findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(AppSystemTypeEnum.IOS.getValue(), getUserId());
		AppVersion appVersion = null;
		if (ObjectUtil.isNotNull(appUpdate))
		{
			appVersion = appVersionService.getOne(appUpdate.getObjectId());
		}
		return RestResult.ok(appVersion);
	}

	@PostMapping(value = "getCode")
	@ResponseBody
	@ApiOperation(value = "获取兑换码")
	@ApiImplicitParams({ @ApiImplicitParam(name = "versionNum", value = "版本号", required = true),
			@ApiImplicitParam(name = "updateType", value = "是否主动更新，1是0否", required = true) })
	public RestResult getIosCode(String versionNum, String updateType)
	{
		AppVersion version = appVersionService.findLatest(AppSystemTypeEnum.IOS.getValue());
		String versionNumOld = versionNum.replace(".", "");
		Integer versionNumOldInt = Integer.valueOf(versionNumOld);
		String versionNumNew = version.getVersionNum();
		String versionNumOnline = versionNumNew.replace(".", "");
		Integer versionNumNewInt = Integer.valueOf(versionNumOnline);
		// app版本号是否大于等于最新版本号，大于等于就不更新
		if (versionNumOldInt >= versionNumNewInt)
		{
			return RestResult.ok(version);
		}
		// 判断用户是否主动更新，不是主动更新要判断权限，是主动更新跳过权限判断
		if (Constant.entity.NO.equals(updateType))
		{
			// 被动更新
			AppUpdate appUpdate = appUpdateService.findFirstByObjectTypeAndUserIdOrderByCreateDateDesc(AppSystemTypeEnum.IOS.getValue(), getUserId());
			AppVersion appVersion = appVersionService.getOne(appUpdate.getObjectId());
			if(appVersion.getVersionNum().equals(versionNum)) 
			{
				return RestResult.ok(version);
			}
		}
		IosCode iosCode = iosCodeService.findFirstByDelFlagAndGetFlag();
		version.setIosCode(iosCode.getIosCode());
		return RestResult.ok(version);
	}

	@PostMapping(value = "removeCode")
	@ResponseBody
	@ApiOperation(value = "移除兑换码")
	public RestResult removeIosCode(String code)
	{
		iosCodeService.removeIosCode(code);
		return RestResult.ok();
	}

	@PostMapping(value = "batchUpload")
	@ResponseBody
	@ApiOperation(value = "批量上传兑换码")
	public RestResult batchUpload(MultipartFile[] files) throws Exception
	{
		int getFlag = iosCodeService.countByDelFlag();
		if (getFlag < 30)
		{
			// 删除剩余的未消费的和已消费的全部兑换码
			iosCodeService.removeByVersionNum();
		}
		for (MultipartFile multipartFile : files)
		{
			List<List<Object>> item = ExcelUtils.readExcel(ExcelInUtils.getWorkbookFromExcel(multipartFile), 0);
			List<IosCode> list = new ArrayList<IosCode>(item.size());
			for (List<Object> objects : item)
			{
				IosCode iosCode = new IosCode();
				if (objects.get(0) != null)
				{
					String valueOf = String.valueOf(objects.get(0));
					valueOf.substring(0, valueOf.length() - 2);
					iosCode.setIosCode(valueOf);
				}
				iosCode.setGetFlag(Constant.entity.YES);
				list.add(iosCode);
			}
			iosCodeService.batchInsert(list);
		}
		return RestResult.ok();
	}
	
	@PostMapping(value = "/open/token")
	@ResponseBody
	@ApiOperation(value = "生成下载文件的token.")
	public RestResult<String> token()
	{
		return RestResult.ok(RestCode.OK, tokenUtil.getToken());
	}
	
	@PostMapping(value = "/open/getErWeiMa")
	@ResponseBody
	@ApiOperation(value = "二维码")
	public RestResult getErWeiMa(String dt)
	{
		if (StrUtil.isBlank(dt) || !tokenUtil.validateKey(dt))
		{
			return RestResult.customError("token校验失败！");
		}
		String iosDownloadLink = "";
		AppVersion appVersion = appVersionService.findLatest(AppSystemTypeEnum.IOS.getValue());
		if (BaseUtils.blank.isNotBlank(appVersion))
		{
			IosCode iosCode = null;
			if (BaseUtils.blank.isNotBlank(appVersion.getVersionNum()))
			{
				iosCode = iosCodeService.findFirstByDelFlagAndGetFlag();
				iosCodeService.removeIosCode(iosCode.getIosCode());
				iosDownloadLink = appVersion.getDownloadLink() + iosCode.getIosCode();
			}
			return RestResult.ok(iosDownloadLink);
		}
		return RestResult.ok(iosDownloadLink);
	}
	

}
