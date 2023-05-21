package com.gdctjt.backstage.core.hikvision.services;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate.ReturnCallback;
import org.springframework.stereotype.Service;

/**
 * .
 * @author liyuci
 * @date 2022-11-11 01:25:49
 */
@Service
public class RabbitMQReturnCallbackService implements ReturnCallback
{
	@Override
	public void returnedMessage(Message message, int replyCode, String replyText, String exchange, String routingKey)
	{
		// TODO Auto-generated method stub
		
	}
}
