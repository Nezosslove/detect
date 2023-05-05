package com.gdctjt.rabbitmq.base.configureradapter;

import java.util.List;

import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.util.Assert;

import com.gdctjt.rabbitmq.base.messageconverter.CustomMessageConverter;
import com.gdctjt.rabbitmq.base.messagehandler.IntegratetionMeaasgeHandler;

/**
 * 消费者适配器
 * @author chenguang
 * @date 2019-11-02 15:41:37
 */
public class ConsumerConfigurerAdapter {

	private IntegratetionMeaasgeHandler integratetionMeaasgeHandler;
	
	private List<String> queue;
	
	private MessageConverter messageConverter = new CustomMessageConverter();

	public IntegratetionMeaasgeHandler getIntegratetionMeaasgeHandler() {
		return integratetionMeaasgeHandler;
	}

	public void setIntegratetionMeaasgeHandler(IntegratetionMeaasgeHandler integratetionMeaasgeHandler) {
		Assert.notNull(integratetionMeaasgeHandler, "集成消息处理器不能为空");
		this.integratetionMeaasgeHandler = integratetionMeaasgeHandler;
	}

	public List<String> getQueue() {
		return queue;
	}

	public void setQueue(List<String> queue) {
		this.queue = queue;
	}

	public MessageConverter getMessageConverter() {
		return messageConverter;
	}

}
