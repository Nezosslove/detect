package com.gdctjt.backstage.testdetect.videorecordermanager.monitoringobject;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

import org.springframework.stereotype.Repository;

/**
 * 通道管理关联的监控对象
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Repository
public interface MonitoringObjectRepository extends IBaseRepository<MonitoringObject, String>
{

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param channelManagerIdList
	 * @param delFlag
	 * @return List<MonitoringObject>
	 */
	List<MonitoringObject> findByChannelManagerIdInAndDelFlag(List<String> channelManagerIdList, String delFlag);

	/**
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
	 * @date 2023-06-29 16:32:19
	 * @param instrumentIdList 设备ids
	 * @param delFlag 删除标识
	 */
	List<MonitoringObject> findByInstrumentIdInAndDelFlag(List<String> instrumentIdList, String delFlag);
}
