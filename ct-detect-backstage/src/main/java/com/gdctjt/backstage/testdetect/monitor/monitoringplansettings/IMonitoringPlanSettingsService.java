package com.gdctjt.backstage.testdetect.monitor.monitoringplansettings;

import java.util.List;

import javax.validation.constraints.NotEmpty;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.core.model.ZtreeEntity;

/**
 * @ClassName: IMonitoringPlanSettingsService
 * @Description: 监控平面图设置
 * @author durenniu
 * @date 2023-05-17 01:49:36
 */
public interface IMonitoringPlanSettingsService extends IBackService<MonitoringPlanSettings>
{

	/**
	 * @MethodName: getTree
	 * @Description: TODO
	 * @author durenniu
	 * @param rangDeptIdOriginList
	 * @return List<ZtreeEntity>
	 * @date 2023-05-17 04:54:27
	 */
	List<ZtreeEntity> getTree(List<String> rangDeptIdOriginList);

	/**
	 * @MethodName: getVideoRecorderManager
	 * @Description: 获取场所录像机和通道
	 * @author durenniu
	 * @param laboratoryManagerId
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-17 05:00:50
	 */
	List<VideoRecorderManager> getVideoRecorderManager(@NotEmpty String laboratoryManagerId);

	/**
	 * @MethodName: list
	 * @Description: TODO
	 * @author durenniu
	 * @param floorAreaSettingId
	 * @return List<MonitoringPlanSettings>
	 * @date 2023-05-17 05:03:32
	 */
	List<MonitoringPlanSettings> list(@NotEmpty String floorAreaSettingId);

	
	/**
	 * @MethodName: getSiteMonitoringTree
	 * @Description: TODO
	 * @author durenniu
	 * @param rangDeptIdOriginList
	 * @return List<ZtreeEntity>
	 * @date 2023-05-18 11:35:05
	 */
	List<ZtreeEntity> getSiteMonitoringTree(List<String> rangDeptIdOriginList);

	/**
	 * @MethodName: siteMonitoringlist
	 * @Description: TODO
	 * @author durenniu
	 * @param floorAreaSettingId
	 * @return List<MonitoringPlanSettings>
	 * @date 2023-05-18 11:38:11
	 */
	List<MonitoringPlanSettings> siteMonitoringlist(@NotEmpty String floorAreaSettingId);
	
	/**
	 * @MethodName: findByLaboratoryManagerId
	 * @Description: TODO
	 * @author durenniu
	 * @param laboratoryManagerId
	 * @return List<MonitoringPlanSettings>
	 * @date 2023-05-19 05:16:35
	 */
	List<MonitoringPlanSettings> findByLaboratoryManagerIdIn(List<String> laboratoryManagerIdList);

	/**
	 * @MethodName: getAppList
	 * @Description: TODO
	 * @author durenniu
	 * @param rangDeptIdOriginList
	 * @param search
	 * @return List<LaboratoryManager>
	 * @date 2023-06-14 10:39:14
	 */
	List<LaboratoryManager> getAppList(List<String> rangDeptIdOriginList, String search);

	/**
	 * @author: xiaoqiang
	 * @param laboratoryManagerId 
	 * @date: 2024年1月26日 上午11:02:08
	 * @return List<EasycvrChannelVO>
	 */
	List<EasycvrChannelVO> getVideoRecorderManager2(String laboratoryManagerId);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 上午11:05:20
	 * @param floorAreaSettingId
	 * @return List<MonitoringPlanSettings>
	 */
	List<MonitoringPlanSettings> list2(@NotEmpty String floorAreaSettingId);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午2:07:29
	 * @param rangDeptIdOriginList
	 * @return List<ZtreeEntity>
	 */
	List<ZtreeEntity> getSiteMonitoringTree2(List<String> rangDeptIdOriginList);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午2:26:36
	 * @param rangDeptIdOriginList
	 * @param search
	 * @return List<LaboratoryManager>
	 */
	List<LaboratoryManager> getAppList2(List<String> rangDeptIdOriginList, String search);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午3:23:25
	 * @param floorAreaSettingId
	 * @return
	 * @return List<MonitoringPlanSettings>
	 * @throws
	 */
	List<MonitoringPlanSettings> siteMonitoringlist2(@NotEmpty String floorAreaSettingId);

}
