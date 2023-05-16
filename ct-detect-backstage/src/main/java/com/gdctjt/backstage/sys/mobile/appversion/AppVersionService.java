package com.gdctjt.backstage.sys.mobile.appversion;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * android版本控制 service
 * @author xiaoqiang
 * @date 2020年6月8日
 */
@Service
@RequiredArgsConstructor
public class AppVersionService extends BaseService<AppVersion> implements IAppVersionService
{

	private final IUserService userService;
	private final AppVersionRepository appVersionRepository;


	@Override
	public Page<AppVersion> listJson(String search, String platform, String versionNum, Date startCreateDate, Date endCreateDate, String createBy, Pageable pageable) {
		StringBuilder condition = new StringBuilder();
		if (StrUtil.isNotBlank(platform))
		{
			condition.append("platform like '%").append(platform.trim()).append("%' and ");
		}
		if (StrUtil.isNotBlank(versionNum))
		{
			condition.append("versionNum like '%").append(versionNum.trim()).append("%' and ");
		}
		if (StrUtil.isNotBlank(createBy))
		{
			List<String> userIds = this.userService.findIdsByUserNameLike(createBy.trim());
			if (CollectionUtil.isEmpty(userIds))
			{
				return new PageImpl<>(new ArrayList<>(), pageable, 0);
			}
			condition.append("createUserId in ('").append(StrUtil.join("','", userIds)).append("') and ");
		}
		if (ObjectUtil.isNotNull(startCreateDate))
		{
			condition.append("DATE_FORMAT(createDate,'%Y-%m-%d') >= '").append(DateUtil.format(startCreateDate, "yyyy-MM-dd")).append("' and ");
		}
		if (ObjectUtil.isNotNull(endCreateDate))
		{
			condition.append("DATE_FORMAT(createDate,'%Y-%m-%d') <= '").append(DateUtil.format(endCreateDate, "yyyy-MM-dd")).append("' and ");
		}
		return this.fuzzySearch(search, pageable, condition.toString(), null, null);
	}


	@Override
	public AppVersion findLatest(String platform)
	{
		return appVersionRepository.findFirstByPlatformAndDelFlagOrderByCreateDateDesc(platform, Constant.operate.YES);
	}

}
