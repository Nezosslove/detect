package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;

import com.gdctjt.backstage.core.netsdkcommon.INetSDKService;
import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.videorecordermanager.VideoRecorderManager;
import com.gdctjt.core.model.RestResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 通道管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
public interface IChannelManagerService extends IBackService<ChannelManager>
{

	/**
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param pageable
	 * @return Page<ChannelManager>
	 */
	Page<ChannelManager> listJson(String search, Pageable pageable);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param videoRecorderManagerId 录像机管理id
	 * @return List<ChannelManager>
	 */
	List<ChannelManager> findByVideoRecorderManagerId(@NotBlank String videoRecorderManagerId);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param channelManager
	 * @return void
	 */
	void save(ChannelManager channelManager);
	
	/**
	 * 保存拉流代理
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param id 通道id
	 * @param app 应用名，可为空，默认录像机管理id
	 * @param stream 流id，可为空，默认通道管理id
	 * @return boolean
	 */
	boolean saveStreamProxy(String id, String app, String stream);
	
	/**
	 * 保存回放的拉流代理
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param id 通道id
	 * @param app 应用名，可为空，默认录像机管理id
	 * @param stream 流id，可为空，默认通道管理id
	 * @param userId 用户id
	 * @param startTime 开始时间
	 * @param endTime 结束时间
	 * @return boolean
	 */
	boolean savePlaybackStreamProxy(String id, String app, String stream, String userId, LocalDateTime startTime, LocalDateTime endTime);
	
	/**
	 * 删除拉流代理
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param ids 通道ids
	 * @return void
	 */
	boolean delStreamProxy(List<String> ids);

	/**
	 * 删除
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param idList
	 * @return void
	 */
	void removeChannelManagerByIdList(@NotNull List<String> idList);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param videoRecorderManagerIdList
	 * @return List<ChannelManager>
	 */
	List<ChannelManager> findByVideoRecorderManagerIdIn(@NotNull List<String> videoRecorderManagerIdList);

	/**
	 * 直播
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param id 通道id
	 * @return String 摄像头播放地址
	 */
	String live(@NotBlank String id);

	/**
	 * 回放
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param id 通道id
	 * @param userId 用户id 
	 * @param endTime 
	 * @param startTime 
	 * @return String 摄像头播放地址
	 */
	String playback(@NotBlank String id, String userId, LocalDateTime startTime, LocalDateTime endTime);

	/**
	 * 视频回放文件列表
	 * @author leiyunhong
	 * @date 2023-07-11 11:05:28
	 * @param id 通道id
	 * @param startDate 开始时间
	 * @param stopDate 结束时间
	 */
	RestResult backList(String id, String startDate, String stopDate);
	
	/**
	 * @MethodName: findByIdInAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param idList
	 * @return List<ChannelManager>
	 * @date 2023-05-18 09:56:40
	 */
	List<ChannelManager> findByIdIn(List<String> idList);

	/**
	 * 通过通道id批量获取摄像头信息
	 * @author xiaoqiang
	 * @date 2023年5月18日
	 * @param idList
	 * @return List<ChannelManager>
	 */
	List<ChannelManager> findByVideoInfoByIdIn(List<String> idList);

	/**
	 * 根据录像机ids批量查询
	 * @author leiyunhong
	 * @date 2023-05-19 17:07:38
	 * @param videoRecorderManagerIdList 录像机ids
	 */
	List<ChannelManager> findByVideoRecorderManagerIdInOrderByChannelCode(@NotNull List<String> videoRecorderManagerIdList);
	
	
	/**
	 * @MethodName: updateIsOnline
	 * @Description: 更新通道是否在线
	 * @author durenniu void
	 * @date 2023-06-12 02:36:50
	 */
	void updateIsOnline();
	
	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年6月12日
	 * @param id
	 * @return
	 * @return ChannelManager
	 */
	ChannelManager getOne(@NotBlank String id);

	/**
	 * 
	 * @author xiaoqiang
	 * @date 2023年7月7日
	 * @param deptIdList
	 * @return
	 * @return List<String>
	 */
	List<String> getCurUserDeptAuthorityChannelManagerId(List<String> deptIdList);
	
    /**
	 * 云台控制
	 * @author leiyunhong
	 * @date 2023-07-03 11:45:35
	 * @param id 通道id
	 * @param command 控制指令
	 * @param stop 云台停止动作或开始动作：0-开始；1-停止
	 */
	RestResult<?> ptzControl(String id, String command, String stop);

	/**
	 * 获取sdk服务接口
	 * @author leiyunhong
	 * @date 2023-07-03 11:57:05
	 * @param videoRecorderManager 录像机管理
	 * @param channelManager 通道管理
	 */
	INetSDKService getSDKService(VideoRecorderManager videoRecorderManager, ChannelManager channelManager);

	/**
	 * 抓拍图片
	 * @author leiyunhong
	 * @date 2023-07-03 13:57:12
	 * @param id
	 */
	Object getPic(String id);
}
