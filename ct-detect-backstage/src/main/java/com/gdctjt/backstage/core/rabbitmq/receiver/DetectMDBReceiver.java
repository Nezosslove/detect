package com.gdctjt.backstage.core.rabbitmq.receiver;

import com.gdctjt.backstage.testdetect.mechanicalequipment.MechanicalSimpleVO;
import com.gdctjt.core.utils.Util;
import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.rabbitmq.client.Channel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * detect_mdb_queue消费者
 * @author yekuncai
 * @date 2023/3/31 10:36
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DetectMDBReceiver
{
	private final RabbitTemplate rabbitTemplate;

	@SuppressWarnings("static-access")
	@RabbitListener(queues = DetectRabbitMQConstant.DETECT_MDB_QUEUE)
	public void process(Message message, Channel channel) throws IOException
	{
		boolean result = false;
		try
		{
			String json = new String(message.getBody());
			if(Util.blank.isNotBlank(json))
			{
				log.info("DetectMDBReceiver消费Json【"+ json +"】");

				MechanicalSimpleVO mechanicalSimpleVO = new MechanicalSimpleVO();
			}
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
}
