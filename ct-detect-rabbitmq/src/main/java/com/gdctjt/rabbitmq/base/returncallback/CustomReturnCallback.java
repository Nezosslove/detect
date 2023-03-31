package com.gdctjt.rabbitmq.base.returncallback;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate.ReturnCallback;
/**
 * 生产者端的消息确认回调(只在消息路由到exchange但未路由到队列中时会触发,如routingkey写错了之类的,现在暂时没用到.O(∩_∩)O)
 * @author chenguang
 * @date 2019-11-03 11:27:25
 */
public class CustomReturnCallback implements ReturnCallback {

	@Override
	public void returnedMessage(Message message, int replyCode, String replyText, String exchange, String routingKey) {
		System.out.println("ReturnCallback:"+message.getMessageProperties().getCorrelationId()+"   "+ replyCode+ "   " + replyText+"    "+exchange + "    "+routingKey);
	}

}
