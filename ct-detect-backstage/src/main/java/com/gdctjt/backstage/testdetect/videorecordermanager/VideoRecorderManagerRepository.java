package com.gdctjt.backstage.testdetect.videorecordermanager;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Repository
public interface VideoRecorderManagerRepository extends IBaseRepository<VideoRecorderManager, String>
{
	/**
	 * @MethodName: findByIsOutMonitorAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param isOutMonitor
	 * @param delFlag
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-17 02:52:47
	 */
	List<VideoRecorderManager> findByIsOutMonitorAndDelFlag(String isOutMonitor, String delFlag);
	
	/**
	 * @MethodName: findByDeptIdAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param laboratoryManagerId
	 * @param delFlag
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-18 09:43:24
	 */
	List<VideoRecorderManager> findByLaboratoryManagerIdAndDelFlagOrderByCreateDateDesc(String laboratoryManagerId, String delFlag);
	
	/**
	 * @MethodName: findByIdInAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param idList
	 * @param delFlag
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-18 09:55:54
	 */
	List<VideoRecorderManager> findByIdInAndDelFlag(List<String> idList, String delFlag);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月18日
	 * @param deptIdList
	 * @param delFlag
	 * @return List<VideoRecorderManager>
	 */
	List<VideoRecorderManager> findByLaboratoryManagerIdInAndDelFlagOrderByCreateDateDesc(List<String> laboratoryManagerIdList, String delFlag);

	/**
	 * 录像机列表查询
	 * @author leiyunhong
	 * @date 2023-05-19 16:51:02
	 * @param laboratoryManagerIdList 录像机ids
	 * @param delFlag 删除标识
	 */
	@Query(value = "SELECT * FROM bs_video_recorder_manager WHERE laboratory_manager_id in ?1 and del_flag = ?2 ORDER BY CONVERT(`name` USING GBK) ", nativeQuery = true)
	List<VideoRecorderManager> findByLaboratoryManagerIdInAndDelFlagOrderByNameAsc(List<String> laboratoryManagerIdList, String delFlag);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年7月7日
	 * @param laboratoryManagerIdList
	 * @param isOutMonitor
	 * @param delFlag
	 * @return List<VideoRecorderManager>
	 */
	List<VideoRecorderManager> findByLaboratoryManagerIdInAndIsOutMonitorAndDelFlag(
			List<String> laboratoryManagerIdList, String isOutMonitor, String delFlag);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年7月7日
	 * @param laboratoryManagerIdList
	 * @param yES
	 * @return
	 * @return List<String>
	 */
	@Query(value = "select id from bs_video_recorder_manager where laboratory_manager_id in :laboratoryManagerIdList and del_flag =:delFlag", nativeQuery = true)
	List<String> findIdByLaboratoryManagerIdInAndDelFlag(@Param("laboratoryManagerIdList")List<String> laboratoryManagerIdList, @Param("delFlag")String delFlag);
}
