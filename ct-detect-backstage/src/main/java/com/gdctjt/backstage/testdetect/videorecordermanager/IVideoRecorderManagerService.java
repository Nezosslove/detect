package com.gdctjt.backstage.testdetect.videorecordermanager;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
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
	 * @param laboratoryManagerName
	 * @param name
	 * @param ip
	 * @param brandModel
	 * @param laboratoryManagerIdList
	 * @param buildNativePageRequest
	 * @return Page<VideoRecorderManager>
	 */
	Page<VideoRecorderManager> listJson(String search, String laboratoryManagerName, String name, String ip, String brandModel, String modelNumber,
			List<String> laboratoryManagerIdList, Pageable pageable);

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
	 * @param deptIdList 
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-17 03:24:08
	 */
	List<VideoRecorderManager> findIsOutMonitorListAndChannelManagerList(List<String> deptIdList);
	
	
	/**
	 * @MethodName: findByDeptId
	 * @Description: TODO
	 * @author durenniu
	 * @param laboratoryManagerId
	 * @return List<VideoRecorderManager>
	 * @date 2023-05-18 09:44:57
	 */
	List<VideoRecorderManager> findByLaboratoryManagerIdAndChannelManagerList(String laboratoryManagerId);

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
	 * @param laboratoryManagerIdList 场所id
	 * @return List<VideoRecorderManager>
	 */
	List<VideoRecorderManager> getChannelTree(List<String> laboratoryManagerIdList);

	/**
	 * 获取录像机管理及所属的通道管理
	 * @author leiyunhong
	 * @date 2023-05-19 16:47:15
	 * @param deptIdList 
	 * @param instrumentId 设备id
	 * @param isPlayback 是否回放
	 */
	List<VideoRecorderManager> getInstrumentChannelTree(List<String> deptIdList, String instrumentId, Boolean isPlayback);

	/**
	 * 更新录像机和通道是否在线
	 * @author xiaoqiang
	 * @date 2023年5月21日
	 * @return void
	 */
	void updateIsOnline();

	/**
	 * 查询场所的所有录像机通道
	 * @author leiyunhong
	 * @date 2023-06-07 12:03:08
	 * @param laboratoryManagerId 场所id
	 */
	List<ChannelManager> getVideoRecorderManager(String laboratoryManagerId);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年6月12日
	 * @param id
	 * @return
	 * @return VideoRecorderManager
	 */
	VideoRecorderManager getOne(@NotBlank String id);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年7月7日
	 * @param laboratoryManagerIdList
	 * @return
	 * @return List<String>
	 */
	
	List<String> findIdByLaboratoryManagerIdIn(List<String> laboratoryManagerIdList);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月29日 上午9:25:50
	 * @param laboratoryManagerId
	 * @return List<Channel>
	 */
	List<Channel> getVideoRecorderManager2(String laboratoryManagerId);
}
