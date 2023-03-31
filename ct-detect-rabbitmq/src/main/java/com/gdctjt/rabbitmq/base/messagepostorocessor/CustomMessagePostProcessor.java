package com.gdctjt.rabbitmq.base.messagepostorocessor;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;

/**
 * 消息前置处理器(生产者发送之前)
 * @author chenguang
 * @date 2019-11-02 18:07:03
 */
public class CustomMessagePostProcessor implements MessagePostProcessor {

	@Override
	public Message postProcessMessage(Message message)
			throws AmqpException {
		//暂时还没想好拿来干嘛
		return message;
	}

}
