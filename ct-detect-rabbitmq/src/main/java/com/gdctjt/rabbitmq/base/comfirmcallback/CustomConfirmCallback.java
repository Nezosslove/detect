package com.gdctjt.rabbitmq.base.comfirmcallback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate.ConfirmCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.gdctjt.rabbitmq.base.configureradapter.PublisherConfigurerAdapter;

/**
 * 生产者端的消息确认回调(只确认消息是否到达exchange中)
 * @author chenguang
 * @date 2019-11-03 11:05:01
 */
@Component
public class CustomConfirmCallback implements ConfirmCallback {
	
    private final static Logger logger = LoggerFactory.getLogger(CustomConfirmCallback.class);
    @Autowired
    private PublisherConfigurerAdapter publisherConfigurerAdapter;
	
	@Override
	public void confirm(CorrelationData correlationData, boolean ack, String cause) {
		if(ack)
		{
			logger.info("标识Id为'"+ correlationData.getId() +"'的消息已发送至交换机中");
			publisherConfigurerAdapter.removeMessage(correlationData.getId());
		}
		else
		{
			logger.warn("标识Id为'"+ correlationData.getId() +"'的消息发送至交换机中失败");
		}
	}
}
