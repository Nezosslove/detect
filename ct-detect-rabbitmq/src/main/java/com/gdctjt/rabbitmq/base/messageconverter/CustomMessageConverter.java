package com.gdctjt.rabbitmq.base.messageconverter;

import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.support.converter.MessageConversionException;
import org.springframework.amqp.support.converter.MessageConverter;

/**
 * 自定义接收消息转换器
 * @author chenguang
 * @date 2019-11-02 14:44:57
 */
public class CustomMessageConverter implements MessageConverter {

	@Override
	public Message toMessage(Object object, MessageProperties messageProperties) throws MessageConversionException {
		return new Message(object.toString().getBytes(), messageProperties);
	}
	
	@Override
	public Object fromMessage(Message message) throws MessageConversionException { // 不提取消息，直接原样返回
	    return message;
	}

}
