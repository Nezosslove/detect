package com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.validation.constraints.NotBlank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;

import cn.hutool.core.collection.CollectionUtil;

/**
 * @ClassName: FieldPlanChannelService
 * @Description: 外业计划通道关联表
 * @author durenniu
 * @date 2023-05-17 11:59:13
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class FieldPlanChannelService extends BackService<FieldPlanChannel> implements IFieldPlanChannelService
{
	@Autowired
	private FieldPlanChannelRepository repository;

	@Override
	public void save(String id, List<String> channelIdList)
	{
		// 删除旧数据
		List<FieldPlanChannel> list = repository.findByFieldPlanIdAndDelFlag(id, Constant.operate.YES);
		if(!list.isEmpty()) 
		{
			List<String> listId = list.stream().map(FieldPlanChannel::getId).collect(Collectors.toList());
			this.removeByIds(listId);
		}
		if(CollectionUtil.isNotEmpty(channelIdList)) 
		{
			list = new ArrayList<FieldPlanChannel>(channelIdList.size());
			FieldPlanChannel channel = null;
			for (String channelId : channelIdList)
			{
				channel = new FieldPlanChannel();
				channel.setFieldPlanId(id);
				channel.setEasycvrChannelId(channelId);
				list.add(channel);
			}
			repository.saveAll(list);
		}
	}

	@Override
	public List<FieldPlanChannel> findByFieldPlanId(String fieldPlanId)
	{
		return repository.findByFieldPlanIdAndDelFlag(fieldPlanId, Constant.operate.YES);
	}

	@Override
	public List<String> findChannelIdListByFieldPlanId(String fieldPlanId)
	{
		return repository.findChannelIdListByFieldPlanId(fieldPlanId, Constant.operate.YES);
	}

	@Override
	public void removeByFieldPlanId(List<String> fieldPlanIdList)
	{
		repository.removeByFieldPlanId(fieldPlanIdList);		
	}

	@Override
	public List<FieldPlanChannel> findByFieldPlanIdIn(List<String> fieldPlanIdList)
	{
		return repository.findByFieldPlanIdInAndDelFlag(fieldPlanIdList, Constant.operate.YES);
	}

	@Override
	public List<String> findEasycvrChannelIdByFieldPlanId(@NotBlank String fieldPlanId)
	{
		return repository.findEasycvrChannelIdByFieldPlanId(fieldPlanId);
	}
	
	
}
