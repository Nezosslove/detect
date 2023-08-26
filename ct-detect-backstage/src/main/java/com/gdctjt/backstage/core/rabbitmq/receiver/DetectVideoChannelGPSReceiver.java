package com.gdctjt.backstage.core.rabbitmq.receiver;

import java.io.IOException;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.constant.DetectRedisConstant;
import com.gdctjt.backstage.core.hikvision.vo.GPSDataVO;
import com.gdctjt.core.utils.Util;
import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.gdctjt.redis.util.RedisUtil;
import com.google.gson.Gson;
import com.rabbitmq.client.Channel;

import lombok.extern.slf4j.Slf4j;

/**
 * @ClassName: DetectVideoChannelGPSReceiver
 * @Description: TODO
 * @author durenniu
 * @date 2023-06-12 12:12:57
 */
@Slf4j
@Component
public class DetectVideoChannelGPSReceiver
{
	@Autowired
	private RedisUtil redisUtil;
	
	@RabbitListener(queues = DetectRabbitMQConstant.DETECT_VIDEO_CHANNEL_GPS_QUEUE)
	public void process(Message message, Channel channel) throws IOException
	{
		boolean result = false;
		try
		{
			String json = new String(message.getBody());
			if(Util.blank.isNotBlank(json))
			{
				log.info("DetectVideoChannelGPSReceiver消费Json【"+ json +"】");
				messgeHandler(json);
			}
			result = true;
		}
		catch(Exception e)
		{
			result = false;
			e.printStackTrace();
		}
		finally
		{
			// 采用手动应答模式
			if(channel.isOpen())
			{
				if(result)
				{
					channel.basicAck(message.getMessageProperties().getDeliveryTag(), false);
				}
				else
				{
					// 消息消费时出问题了，需要将消息重回队列中（TODO 重回队列可能会导致队列阻塞）
					channel.basicNack(message.getMessageProperties().getDeliveryTag(), false, false);
				}
			}
		}
	}

	private void messgeHandler(String json)
	{
		GPSDataVO dataVO = JSONObject.parseObject(json, GPSDataVO.class);
		String key = DetectRedisConstant.VIDEO_CHANNEL_GPS_KEY + dataVO.getDeviceId();
		redisUtil.set(key, new Gson().toJson(dataVO));
	}
}
