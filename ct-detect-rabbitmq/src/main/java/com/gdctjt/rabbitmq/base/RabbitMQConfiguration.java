package com.gdctjt.rabbitmq.base;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.core.RabbitTemplate.ConfirmCallback;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.gdctjt.rabbitmq.base.configureradapter.ConsumerConfigurerAdapter;
import com.gdctjt.rabbitmq.base.configureradapter.PublisherConfigurerAdapter;
import com.gdctjt.rabbitmq.base.entity.DeclareEntity;
import com.gdctjt.rabbitmq.base.queueproperties.QueueProperties;
import com.gdctjt.rabbitmq.base.messagehandler.IntegratetionMeaasgeHandler;
import com.gdctjt.rabbitmq.base.returncallback.CustomReturnCallback;

@Configuration
public class RabbitMQConfiguration {
	
	@Autowired
	public ConnectionFactory factory;
	@Autowired
	private QueueProperties queueProperties;
	@Autowired(required=false)
	private IntegratetionMeaasgeHandler integratetionMeaasgeHandler;
	@Autowired
	private ConfirmCallback confirmCallback; 
	
	@Bean
	public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
		return new RabbitAdmin(connectionFactory);
	}
	
	@Bean
	public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
		RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
		rabbitTemplate.setConfirmCallback(confirmCallback);
		rabbitTemplate.setMandatory(true);
		rabbitTemplate.setReturnCallback(new CustomReturnCallback());
		return rabbitTemplate;
	}
	
	@Bean
	public ConsumerConfigurerAdapter consumerConfigurerAdapter() {
		List<String> queue = new ArrayList<String>();
		List<DeclareEntity> listDeclareEntity = queueProperties.getQueue();
		for (DeclareEntity declareEntity : listDeclareEntity)
		{ // 设置要监听的队列
			if(declareEntity.isListen())
			{
				if(declareEntity.isBroadcast())
				{
					String queueName = declareEntity.getQueue()+UUID.randomUUID().toString().replace("-", "");
					declareEntity.setQueue(queueName);
					queue.add(queueName);
				}
				else
				{
					queue.add(declareEntity.getQueue());
				}
				
			}
		}
		ConsumerConfigurerAdapter configurerAdapter = new ConsumerConfigurerAdapter();
		if(integratetionMeaasgeHandler != null)
		{
			configurerAdapter.setIntegratetionMeaasgeHandler(integratetionMeaasgeHandler);
		}
		configurerAdapter.setQueue(queue);
		return configurerAdapter;
	}
	
	@Bean
	public PublisherConfigurerAdapter publisherConfigurerAdapter(ConnectionFactory connectionFactory) {
		PublisherConfigurerAdapter configurerAdapter = new PublisherConfigurerAdapter();
		configurerAdapter.setRabbitTemplate(rabbitTemplate(connectionFactory));
		return configurerAdapter;
	}
}
