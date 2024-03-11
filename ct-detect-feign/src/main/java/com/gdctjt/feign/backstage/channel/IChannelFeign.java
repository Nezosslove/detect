package com.gdctjt.feign.backstage.channel;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.backstage.videorecordermanager.VideoRecorderManagerFeignFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 
 * @author xiaoqiang
 * @date 2023年5月21日
 */
@RequestMapping(value = "/easycvr/channel")
@FeignClient(value = "ct-detect-backstage", fallbackFactory = ChannelFeignFallback.class)
public interface IChannelFeign
{    
	/**
	 * 更新录像机和通道是否在线
	 * @author xiaoqiang
	 * @date 2023年5月21日
	 * @return RestResult
	 */
	@PostMapping(value="/common/channelsconfig")
	RestResult channelsconfig();
}
