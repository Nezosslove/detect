package com.gdctjt.backstage.testdetect.videorecordermanager;

import java.util.List;

import javax.validation.constraints.NotNull;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * 录像机管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
public interface IVideoRecorderManagerService extends IBackService<VideoRecorderManager>
{

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param deptName
	 * @param name
	 * @param ip
	 * @param brandModel
	 * @param rangDeptIdOriginList
	 * @param buildNativePageRequest
	 * @return Page<VideoRecorderManager>
	 */
	Page<VideoRecorderManager> listJson(String search, String deptName, String name, String ip, String brandModel,
			List<String> rangDeptIdOriginList, Pageable pageable);

	/**
	 * 删除
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param ids
	 * @return void
	 */
	void removeVideoRecorderManager(@NotNull List<String> idList);
	
	/**
	 * @MethodName: findListAndChannelManagerList
	 * @Description: TODO
	 * @author durenniu
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-17 03:24:08
	 */
	List<VideoRecorderManager> findIsOutMonitorListAndChannelManagerList();
	
	
	/**
	 * @MethodName: findByDeptId
	 * @Description: TODO
	 * @author durenniu
	 * @param deptId
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-18 09:44:57
	 */
	List<VideoRecorderManager> findByDeptIdAndChannelManagerList(String deptId);

	/**
	 * @MethodName: findByIdIn
	 * @Description: TODO
	 * @author durenniu
	 * @param idList
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-18 09:58:16
	 */
	List<VideoRecorderManager> findByIdIn(List<String> idList);

	/**
	 * 获取录像机管理及所属的通道管理
	 * @author xiaoqiang
	 * @date 2023年5月18日
	 * @param deptIdList
	 * @return List<VideoRecorderManager>
	 */
	List<VideoRecorderManager> getChannelTree(List<String> deptIdList);

	/**
	 * 获取录像机管理及所属的通道管理
	 * @author leiyunhong
	 * @date 2023-05-19 16:47:15
	 * @param deptIdList 部门ids
	 * @param instrumentCode 设备编号
	 * @param isPlayback 是否回放
	 */
	List<VideoRecorderManager> getInstrumentChannelTree(List<String> deptIdList, String instrumentCode, Boolean isPlayback);
	
}
