package com.gdctjt.backstage.testdetect.videorecordermanager;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.IChannelManagerService;
import com.gdctjt.core.utils.Util;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.constraints.NotNull;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class VideoRecorderManagerService extends BackService<VideoRecorderManager> implements IVideoRecorderManagerService
{
	@Autowired
	private IChannelManagerService channelManagerService;
	
	@Override
	public Page<VideoRecorderManager> listJson(String search, String deptName, String name, String ip, String brandModel,
			List<String> rangDeptIdOriginList, Pageable pageable)
	{
		if (Util.blank.isBlank(rangDeptIdOriginList))
		{
			return new PageImpl<VideoRecorderManager>(new ArrayList<VideoRecorderManager>(0), pageable, 0);
		}
		StringBuffer condition = new StringBuffer();
		String collect = rangDeptIdOriginList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
		condition.append("deptId in (").append(collect).append(") and ");
		if (Util.blank.isNotBlank(deptName))
		{
			condition.append("deptName like '%").append(deptName).append("%' and ");
		}
		if (Util.blank.isNotBlank(name))
		{
			condition.append("name like '%").append(name).append("%' and ");
		}
		if (Util.blank.isNotBlank(ip))
		{
			condition.append("ip like '%").append(ip).append("%' and ");
		}
		if (Util.blank.isNotBlank(brandModel))
		{
			condition.append("brandModel like '%").append(brandModel).append("%' and ");
		}
		return this.fuzzySearch(search, pageable, condition.toString(), null, null);
	}

	@Override
	public void removeVideoRecorderManager(@NotNull List<String> idList)
	{
		this.removeByIds(idList);
		List<ChannelManager> channelManagerList = channelManagerService.findByVideoRecorderManagerIdIn(idList);
		if (Util.blank.isNotBlank(channelManagerList))
		{
			List<String> channelManagerIdList = channelManagerList.stream().map(ChannelManager::getId).collect(Collectors.toList());
			channelManagerService.removeChannelManagerByIdList(channelManagerIdList);
		}
	}
	
}
