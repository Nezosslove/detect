package com.gdctjt.rabbitmq.base.configureradapter;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessagePostProcessor;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import com.google.gson.Gson;

import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.gdctjt.rabbitmq.base.entity.MessageEntity;
import com.gdctjt.rabbitmq.base.messagepostorocessor.CustomMessagePostProcessor;

/**
 * 生产者适配器
 * @author chenguang
 * @date 2019-11-02 15:41:48
 */
public class PublisherConfigurerAdapter {
	
	private Logger logger = LoggerFactory.getLogger(PublisherConfigurerAdapter.class);
	
	private RabbitTemplate rabbitTemplate;
	
	private MessagePostProcessor messagePostProcessor = new CustomMessagePostProcessor();
	
	Gson gson = new Gson();
	
	private Map<String, Message> map = new HashMap<String, Message>();
	
	/**
	 * 消息发送
	 * @author chenguang </p>
	 * @date 2019-11-02 18:12:51 </p>
	 * @param exchange 交换机名称(不能为空)</p>
	 * @param routingKey 路由key(可为空)</p>
	 * @param messageEntity 消息实体</p>
	 * @throws AmqpException </p>
	 */
	public void convertAndSend(String exchange, String routingKey, MessageEntity<?> messageEntity) throws AmqpException{
		routingKey = setRoutingKey(routingKey);
		CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString().replace("-", ""));
		MessageProperties messageProperties = new MessageProperties();
		messageProperties.setContentType(MessageProperties.CONTENT_TYPE_JSON);                  // ContentType强制设置成'application/json'
		//messageProperties.setExpiration("60000");                                             // String类型,但是是毫秒 队列与消息都设置了超时时间的情况小，哪个超时时间短哪个就有效 
		messageProperties.setCorrelationId(correlationData.getId());                            // 设置唯一标识Id
		messageProperties.getHeaders().put(DetectRabbitMQConstant.HEADER_EXCHANGE_FLAG, exchange);    // 将交换机名称记录在消息头中
		Message message = new Message(gson.toJson(messageEntity).getBytes(), messageProperties);// 封装
		doSend(exchange, routingKey, message, correlationData);
	}
	
	/**
	 * 消息发送(设置延时队列的发送时间)
	 * @author chenguang </p>
	 * @date 2019-11-07 09:03:42 </p>
	 * @param exchange 交换机名称(不能为空)</p>
	 * @param routingKey 路由key(可为空)</p>
	 * @param messageEntity 消息实体 </p>
	 * @param delay 延时时间(不能为空,单位:毫秒) </p>
	 * @throws AmqpException </p>
	 */
	public void convertAndSend(String exchange, String routingKey, MessageEntity<?> messageEntity,Integer delay) throws AmqpException{
		routingKey = setRoutingKey(routingKey);
		CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString().replace("-", ""));
		MessageProperties messageProperties = new MessageProperties();
		messageProperties.setContentType(MessageProperties.CONTENT_TYPE_JSON);                  // ContentType强制设置成'application/json'
		messageProperties.setCorrelationId(correlationData.getId());                            // 设置唯一标识Id
		messageProperties.getHeaders().put(DetectRabbitMQConstant.HEADER_EXCHANGE_FLAG, exchange);    // 将交换机名称记录在消息头中
		messageProperties.setDelay(delay);                                                      // 设置延时队列的延时时间
		Message message = new Message(gson.toJson(messageEntity).getBytes(), messageProperties);// 封装
		if(delay == null || delay == 0)
		{
			logger.error("延时队列的延时时间不能为空或为0");
		}
		else
		{
			doSend(exchange, routingKey, message, correlationData);
		}
		
	}

	
	/**
	 * 消息发送
	 * @author chenguang </p>
	 * @date 2019-11-07 09:12:00 </p>
	 * @param exchange
	 * @param routingKey
	 * @param message
	 * @param messagePostProcessor2
	 * @param correlationData </p>
	 */
	private void doSend(String exchange, String routingKey, Message message,CorrelationData correlationData) {
		map.put(correlationData.getId(), message);                                          // 将消息记录在map中
		rabbitTemplate.convertAndSend(exchange, routingKey, message, messagePostProcessor, correlationData);
	}

	/**
	 * 同一个消息发送成功或发送失败两次后将消息从map中删除
	 * @author chenguang </p>
	 * @date 2019-11-05 09:17:35 </p>
	 * @param id </p>
	 */
	public void removeMessage(String id) {
		map.remove(id);
	}

	/**
	 * 设置路由key(判空)
	 * @author chenguang </p>
	 * @date 2019-11-07 09:16:12 </p>
	 * @param routingKey
	 * @return </p>
	 */
	private String setRoutingKey(String routingKey) {
		return routingKey == null ? "" : routingKey;
	}
	
	public void setRabbitTemplate(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}
}
