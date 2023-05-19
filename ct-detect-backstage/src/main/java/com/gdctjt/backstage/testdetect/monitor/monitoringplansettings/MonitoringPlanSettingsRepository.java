package com.gdctjt.backstage.testdetect.monitor.monitoringplansettings;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

import org.springframework.stereotype.Repository;

/**
 * @ClassName: MonitoringPlanSettingsRepository
 * @Description: 监控平面图设置
 * @author durenniu
 * @date 2023-05-17 01:49:45
 */
@Repository
public interface MonitoringPlanSettingsRepository extends IBaseRepository<MonitoringPlanSettings, String>
{
	/**
	 * @MethodName: findByFloorAreaSettingIdAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param floorAreaSettingId
	 * @param delFlag
	 * @return List<MonitoringPlanSettings>
	 * @date 2023-05-18 09:52:48
	 */
	List<MonitoringPlanSettings> findByFloorAreaSettingIdAndDelFlag(String floorAreaSettingId, String delFlag);
	
	/**
	 * @MethodName: findByFloorAreaSettingIdInAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param floorAreaSettingId
	 * @param delFlag
	 * @return List<MonitoringPlanSettings>
	 * @date 2023-05-18 10:41:21
	 */
	List<MonitoringPlanSettings> findByFloorAreaSettingIdInAndDelFlag(List<String> floorAreaSettingId, String delFlag);
	
	/**
	 * @MethodName: findByLaboratoryManagerIdAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param laboratoryManagerId
	 * @param delFlag
	 * @return List<MonitoringPlanSettings>
	 * @date 2023-05-19 05:16:07
	 */
	List<MonitoringPlanSettings> findByLaboratoryManagerIdInAndDelFlag(List<String> laboratoryManagerIdList, String delFlag);
}
