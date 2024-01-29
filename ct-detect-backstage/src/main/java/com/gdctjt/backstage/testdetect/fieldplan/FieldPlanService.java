package com.gdctjt.backstage.testdetect.fieldplan;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.easycvr.channel.IChannelService;
import com.gdctjt.backstage.testdetect.fieldplan.deptfield.IFieldPlanDeptService;
import com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel.FieldPlanChannel;
import com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel.IFieldPlanChannelService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.IVideoRecorderManagerService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.IChannelManagerService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;

import cn.hutool.core.collection.CollectionUtil;

/**
 * @ClassName: FieldPlanService
 * @Description: 外业计划
 * @author durenniu
 * @date 2023-05-17 01:49:26
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class FieldPlanService extends BackService<FieldPlan> implements IFieldPlanService
{
	@Autowired
	private FieldPlanRepository repository;
	@Autowired
	private IFieldPlanChannelService fieldPlanChannelService;
	@Autowired
	private IChannelManagerService channelManagerService;
	@Autowired
	private IFieldPlanDeptService fieldDeptService;
	@Autowired
	private IVideoRecorderManagerService videoRecorderManagerService;
	@Autowired
	private IChannelService channelService;
	
	@Override
	public Page<FieldPlan> listPage(List<String> rangDeptIdOriginList, String name, String deptName, String channelName,
			String createBy, Pageable pageable)
	{
		if (Util.blank.isBlank(rangDeptIdOriginList))
		{
			return new PageImpl<FieldPlan>(new ArrayList<FieldPlan>(0), pageable, 0);
		}
		List<String> idList = fieldDeptService.findFieldPlanIdListByDeptIdIn(rangDeptIdOriginList);
		if (Util.blank.isBlank(idList))
		{
			return new PageImpl<FieldPlan>(new ArrayList<FieldPlan>(0), pageable, 0);
		}
		StringBuffer condition = new StringBuffer();
		String collect = idList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
		condition.append("id in (").append(collect).append(") and ");
		if (Util.blank.isNotBlank(name))
		{
			condition.append("name like '%").append(name).append("%' and ");
		}
		if (Util.blank.isNotBlank(deptName))
		{
			condition.append("deptName like '%").append(deptName).append("%' and ");
		}
		if (Util.blank.isNotBlank(channelName))
		{
			condition.append("channelName like '%").append(channelName).append("%' and ");
		}
		if (Util.blank.isNotBlank(createBy))
		{
			condition.append("createBy like '%").append(createBy).append("%' and ");
		}
		return this.fuzzySearch(null, pageable, condition.toString(), null, null);
	}
	
	
	@Override
	public List<FieldPlan> findByDeptIdInAndRealEndDateAndISChannel(List<String> deptIdList, String name)
	{
		String nowDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		List<String> fieldPlanIdList = fieldDeptService.findFieldPlanIdListByDeptIdIn(deptIdList);
		List<FieldPlan> fieldPlanList = repository.findByIdInAndRealEndDateAndISChannel(fieldPlanIdList, nowDate, name);
		if(CollectionUtil.isNotEmpty(fieldPlanList)) 
		{
			List<String> idList = fieldPlanList.stream().map(FieldPlan::getId).collect(Collectors.toList());
			List<FieldPlanChannel> fieldPlanChannelList = fieldPlanChannelService.findByFieldPlanIdIn(idList);
			if(CollectionUtil.isNotEmpty(fieldPlanChannelList)) 
			{
				// 获取用户能够看到的通道
		        List<String> authorityChannelIdList = channelManagerService.getCurUserDeptAuthorityChannelManagerId(deptIdList);
				List<String> channelIdList = fieldPlanChannelList.stream().map(FieldPlanChannel::getChannelId).filter(o->authorityChannelIdList.contains(o)).collect(Collectors.toList());
				List<ChannelManager> channelManagerList =channelManagerService.findByVideoInfoByIdIn(channelIdList);
				List<ChannelManager> channelManagerSubList = null;
				String channelSize = "";
				List<String> channelIdListSub = null;
				for (FieldPlan fieldPlan : fieldPlanList)
				{
					channelIdListSub = new ArrayList<String>();
					for (FieldPlanChannel fieldPlanChannel : fieldPlanChannelList)
					{
						if(fieldPlan.getId().equals(fieldPlanChannel.getFieldPlanId())) 
						{
							channelIdListSub.add(fieldPlanChannel.getChannelId());
						}
					}
					fieldPlan.setChannelIdList(channelIdListSub);
					channelManagerSubList = channelManagerList.stream().filter(o -> fieldPlan.getChannelIdList().contains(o.getId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(channelManagerSubList)) 
					{
						fieldPlan.setChannelManagerList(channelManagerSubList);
						channelSize = "(" + channelManagerSubList.size() + "/";
						channelManagerSubList = channelManagerSubList.stream().filter(o -> Constant.operate.YES.equals(o.getIsOnline())).collect(Collectors.toList());
						channelSize += channelManagerSubList.size() + ")";
						fieldPlan.setChannelSize(channelSize);
					}
				}
			}
		}
		return fieldPlanList;
	}


	@Override
	public List<FieldPlan> findByDeptIdInAndRealEndDateAndISChannel2(List<String> deptIdList, String name)
	{
		String nowDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
		List<String> fieldPlanIdList = fieldDeptService.findFieldPlanIdListByDeptIdIn(deptIdList);
		List<FieldPlan> fieldPlanList = repository.findByIdInAndRealEndDateAndISChannel(fieldPlanIdList, nowDate, name);
		if(CollectionUtil.isNotEmpty(fieldPlanList)) 
		{
			List<String> idList = fieldPlanList.stream().map(FieldPlan::getId).collect(Collectors.toList());
			List<FieldPlanChannel> fieldPlanChannelList = fieldPlanChannelService.findByFieldPlanIdIn(idList);
			if(CollectionUtil.isNotEmpty(fieldPlanChannelList)) 
			{
				// 获取用户能够看到的通道
		        List<String> authorityChannelIdList = channelManagerService.getCurUserDeptAuthorityChannelManagerId(deptIdList);
				List<String> easycvrChannelIdList = fieldPlanChannelList.stream().map(FieldPlanChannel::getEasycvrChannelId).filter(o->authorityChannelIdList.contains(o)).collect(Collectors.toList());
				List<Channel> channelList = channelService.findByIdIn(easycvrChannelIdList);
				List<Channel> channelSubList = null;
				String channelSize = "";
				List<String> channelIdListSub = null;
				for (FieldPlan fieldPlan : fieldPlanList)
				{
					channelIdListSub = new ArrayList<String>();
					for (FieldPlanChannel fieldPlanChannel : fieldPlanChannelList)
					{
						if(fieldPlan.getId().equals(fieldPlanChannel.getFieldPlanId())) 
						{
							channelIdListSub.add(fieldPlanChannel.getEasycvrChannelId());
						}
					}
					fieldPlan.setChannelIdList(channelIdListSub);
					channelSubList = channelList.stream().filter(o -> fieldPlan.getChannelIdList().contains(o.getId())).collect(Collectors.toList());
					if(CollectionUtil.isNotEmpty(channelSubList)) 
					{
						// 通道排序规则：先按在线状态分组，在线的在前面。再按通道名称首字母排序、升序。
						List<Channel> onLineChannelList = channelSubList.stream().filter(o->Constant.entity.YES.equals(o.getOnline())).sorted(Comparator.comparing(Channel::getName)).collect(Collectors.toList());
						List<Channel> offLineChannelList = channelSubList.stream().filter(o->Constant.entity.NO.equals(o.getOnline())).sorted(Comparator.comparing(Channel::getName)).collect(Collectors.toList());
						onLineChannelList.addAll(offLineChannelList);
						fieldPlan.setEasycvrChannelList(onLineChannelList);
						channelSize = "(监控" + channelSubList.size() + "/在线";
						channelSubList = channelSubList.stream().filter(o -> Constant.operate.YES.equals(o.getOnline())).collect(Collectors.toList());
						channelSize += channelSubList.size() + ")";
						fieldPlan.setChannelSize(channelSize);
					}
				}
			}
		}
		return fieldPlanList;
	}
	
	
}
