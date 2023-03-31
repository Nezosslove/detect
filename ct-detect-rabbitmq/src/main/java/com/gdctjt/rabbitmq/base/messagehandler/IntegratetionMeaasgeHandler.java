package com.gdctjt.rabbitmq.base.messagehandler;

import java.util.ArrayList;
import java.util.List;

import org.springframework.amqp.core.Message;

import com.google.gson.Gson;

import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.gdctjt.rabbitmq.base.entity.MessageEntity;

/**
 * 集成性消息处理器
 * @author chenguang
 * @date 2019-11-02 14:20:34
 */
public class IntegratetionMeaasgeHandler {

	private final List<MessageHandler> messageHandlers;
	
	public IntegratetionMeaasgeHandler(List<MessageHandler> messageHandlers) {
		this.messageHandlers = new ArrayList<MessageHandler>(messageHandlers);
	}

	public void handleMessage(Message message) throws Exception {
		String exchangeName = getExchangeName(message);
		for (MessageHandler messageHandler : messageHandlers)
		{
			if(exchangeName.equals(messageHandler.getHandlerExchangeName())) // 对消息进行处理器匹配
			{
				messageHandler.handleMessage(new Gson().fromJson(new String(message.getBody()), MessageEntity.class));                       // 处理消息
			}
		}
	}

	/**
	 * 获取转发当前信息的交换机名称
	 * @author chenguang </p>
	 * @date 2019-11-02 14:28:56 </p>
	 * @param message
	 * @return </p>
	 */
	private String getExchangeName(Message message) {
		String exchangeName = (String) message.getMessageProperties().getHeaders().get(DetectRabbitMQConstant.HEADER_EXCHANGE_FLAG);
		return exchangeName;
	}
}
