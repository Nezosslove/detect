package com.gdctjt.task.job.task.videorecordermanager;

import com.gdctjt.feign.backstage.channel.IChannelFeign;
import com.gdctjt.feign.backstage.videorecordermanager.IVideoRecorderManagerFeign;
import com.gdctjt.task.core.basetask.ITask;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component("channelsConfigTask")
public class ChannelsConfigTask implements ITask
{
	@Autowired
	private IChannelFeign channelFeign;

	@Override
	public void run(String params)
	{
		log.info("*********************开始获取通道信息**************");
		this.channelFeign.channelsconfig();
		log.info("********************结束获取通道信息********");
	}
}


