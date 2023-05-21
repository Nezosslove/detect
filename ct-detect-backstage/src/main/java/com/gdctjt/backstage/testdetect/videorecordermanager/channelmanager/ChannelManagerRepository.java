package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.stereotype.Repository;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 通道管理
 * @author xiaoqiang
 * @date 2023年5月12日
 */
@Repository
public interface ChannelManagerRepository extends IBaseRepository<ChannelManager, String>
{

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param videoRecorderManagerId
	 * @param delFlag
	 * @return List<ChannelManager>
	 */
	List<ChannelManager> findByVideoRecorderManagerIdAndDelFlag(@NotBlank String videoRecorderManagerId, String delFlag);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月15日
	 * @param videoRecorderManagerIdList
	 * @param delFlag
	 * @return List<ChannelManager>
	 */
	List<ChannelManager> findByVideoRecorderManagerIdInAndDelFlagOrderByChannelName(@NotNull List<String> videoRecorderManagerIdList,
			String delFlag);
	
	/**
	 * @MethodName: findByIdInAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param idList
	 * @param delFlag
	 * @return List<ChannelManager>
	 * @date 2023-05-18 09:56:16
	 */
	List<ChannelManager> findByIdInAndDelFlag(List<String> idList, String delFlag);

	/**
	 * 批量查询通道信息
	 * @author leiyunhong
	 * @date 2023-05-19 16:55:15
	 * @param videoRecorderManagerIdList 录像机ids
	 * @param delFlag 删除标识
	 */
	List<ChannelManager> findByVideoRecorderManagerIdInAndDelFlagOrderByChannelCode(@NotNull List<String> videoRecorderManagerIdList, String delFlag);
	
}
