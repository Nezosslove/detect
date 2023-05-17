package com.gdctjt.backstage.testdetect.videorecordermanager;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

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
}
