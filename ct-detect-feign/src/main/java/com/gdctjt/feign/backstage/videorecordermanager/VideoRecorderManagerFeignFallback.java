package com.gdctjt.feign.backstage.videorecordermanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.gdctjt.core.model.RestResult;

import feign.hystrix.FallbackFactory;

/**
 * 
 * @author xiaoqiang
 * @date 2023年5月21日
 */
@Component
public class VideoRecorderManagerFeignFallback implements FallbackFactory<IVideoRecorderManagerFeign>
{

	private static final Logger LOGGER = LoggerFactory.getLogger(VideoRecorderManagerFeignFallback.class);

	@Override
	public IVideoRecorderManagerFeign create(Throwable arg0)
	{
		return new IVideoRecorderManagerFeign()
		{
			@Override
			public RestResult updateIsOnline()
			{
				VideoRecorderManagerFeignFallback.LOGGER.info("更新录像机和通道是否在线失败:", arg0);
				return null;
			}
		};
	}

}
