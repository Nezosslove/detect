package com.gdctjt.feign.backstage.channel;

import com.gdctjt.core.model.RestResult;
import com.gdctjt.feign.backstage.videorecordermanager.IVideoRecorderManagerFeign;
import feign.hystrix.FallbackFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * 
 * @author xiaoqiang
 * @date 2023年5月21日
 */
@Component
public class ChannelFeignFallback implements FallbackFactory<IChannelFeign>
{

	private static final Logger LOGGER = LoggerFactory.getLogger(ChannelFeignFallback.class);

	@Override
	public IChannelFeign create(Throwable arg0)
	{
		return new IChannelFeign()
		{
			@Override
			public RestResult channelsconfig()
			{
				ChannelFeignFallback.LOGGER.info("获取通道信息:", arg0);
				return null;
			}
		};
	}

}
