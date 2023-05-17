package com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import org.springframework.stereotype.Repository;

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
	List<ChannelManager> findByVideoRecorderManagerIdInAndDelFlag(@NotNull List<String> videoRecorderManagerIdList,
			String delFlag);
	
}
