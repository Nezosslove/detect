package com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject;

import java.util.List;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;

/**
 * 通道管理关联的监控对象
 * @author xiaoqiang
 * @date 2023年5月12日
 */
public interface IMonitoringObjectService extends IBackService<MonitoringObject>
{

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param channelManagerIdList
	 * @return List<MonitoringObject>
	 */
	List<MonitoringObject> findByChannelManagerIdIn(List<String> channelManagerIdList);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param channelManager
	 * @param instrumentIdList 监控对象id
	 * @return void
	 */
	void saveMonitoringObject(ChannelManager channelManager, List<String> instrumentIdList);
	
	/**
	 * 根据通道管理id删除
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param channelManagerIdList
	 * @return void
	 */
	void removeByChannelManagerIdIn(List<String> channelManagerIdList);

	/**
	 * 设备id关联通道
	 * @author leiyunhong
	 * @date 2023-06-29 16:30:14
	 * @param instrumentIdList 设备ids
	 */
	List<MonitoringObject> findByInstrumentIdIn(List<String> instrumentIdList);
	
}
