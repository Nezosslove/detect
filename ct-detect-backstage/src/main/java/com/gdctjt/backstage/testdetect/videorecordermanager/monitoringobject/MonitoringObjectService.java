package com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 通道管理关联的监控对象
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class MonitoringObjectService extends BackService<MonitoringObject> implements IMonitoringObjectService
{
	@Autowired
	private IInstrumentService instrumentService;
	@Autowired
	private MonitoringObjectRepository monitoringObjectRepository;

	@Override
	public List<MonitoringObject> findByChannelManagerIdIn(List<String> channelManagerIdList)
	{
		List<MonitoringObject> monitoringObjectList = monitoringObjectRepository.findByChannelManagerIdInAndDelFlag(channelManagerIdList, Constant.entity.YES);
		if (Util.blank.isNotBlank(monitoringObjectList))
		{			
			List<String> instrumentIdList = monitoringObjectList.stream().map(MonitoringObject::getInstrumentId).collect(Collectors.toList());
			List<Instrument> instructionList = instrumentService.findByIdIn(instrumentIdList);
			if (Util.blank.isNotBlank(instructionList))
			{
				Map<String, String> map = instructionList.stream().collect(Collectors.toMap(Instrument::getId, Instrument::getCode));
				for (MonitoringObject monitoringObject : monitoringObjectList)
				{
					if (map.containsKey(monitoringObject.getInstrumentId()))
					{
						monitoringObject.setInstrumentName(map.get(monitoringObject.getInstrumentId()));
					}
				}
			}
		}
		return monitoringObjectList;
	}

	@Override
	public void saveMonitoringObject(ChannelManager channelManager, List<String> instrumentIdList)
	{
		this.removeByChannelManagerIdIn(Arrays.asList(channelManager.getId()));
		if (Util.blank.isNotBlank(instrumentIdList))
		{
			List<MonitoringObject> monitoringObjectList = new ArrayList<MonitoringObject>(instrumentIdList.size());
			for (String instrumentId : instrumentIdList)
			{
				MonitoringObject monitoringObject = new MonitoringObject();
				monitoringObject.setChannelManagerId(channelManager.getId());
				monitoringObject.setInstrumentId(instrumentId);
				monitoringObjectList.add(monitoringObject);
			}
			this.batchInsert(monitoringObjectList);
		}
	}

	@Override
	public void removeByChannelManagerIdIn(List<String> channelManagerIdList)
	{
		monitoringObjectRepository.removeByChannelManagerIdIn(channelManagerIdList);
	}

	@Override
	public List<MonitoringObject> findByInstrumentIdIn(List<String> instrumentIdList)
	{
		return monitoringObjectRepository.findByInstrumentIdInAndDelFlag(instrumentIdList, Constant.entity.YES);
	}
}
