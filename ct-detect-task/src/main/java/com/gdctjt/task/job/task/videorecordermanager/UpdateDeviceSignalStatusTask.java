package com.gdctjt.task.job.task.videorecordermanager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.gdctjt.feign.backstage.videorecordermanager.IVideoRecorderManagerFeign;
import com.gdctjt.task.core.basetask.ITask;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component("updateVideoRecorderManagerIsOnline")
public class UpdateDeviceSignalStatusTask implements ITask
{
	@Autowired
	private IVideoRecorderManagerFeign videoRecorderManagerFeign;

	@Override
	public void run(String params)
	{
		log.info("*********************开始更新录像机和通道是否在线**************");
		this.videoRecorderManagerFeign.updateIsOnline();
		log.info("********************结束更新录像机和通道是否在线********");
	}
}


