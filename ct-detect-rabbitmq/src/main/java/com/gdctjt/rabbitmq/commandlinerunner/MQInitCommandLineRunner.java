package com.gdctjt.rabbitmq.commandlinerunner;

import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.listener.SimpleMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.adapter.MessageListenerAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;

import com.gdctjt.rabbitmq.base.configureradapter.ConsumerConfigurerAdapter;
import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import com.gdctjt.rabbitmq.base.consumertagstrategy.CustomConsumerTagStrategy;
import com.gdctjt.rabbitmq.base.entity.DeclareEntity;
import com.gdctjt.rabbitmq.base.queueproperties.QueueProperties;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.amqp.core.AcknowledgeMode;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.CustomExchange;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;

@Configuration
public class MQInitCommandLineRunner implements CommandLineRunner{
	@Autowired
    private RabbitAdmin rabbitAdmin;
	@Autowired
	private ConsumerConfigurerAdapter consumerConfigurerAdapter;
	@Autowired
	private QueueProperties queueProperties;
	@Autowired
	private ApplicationContext applicationContext;
	@Autowired
	public ConnectionFactory factory;
	
	@Override
	public void run(String... args) throws Exception {
		if(queueProperties.isActiveDeclare())
		{
			declare(); // 声明队列,交换机，以及binding关系
		}
		else
		{
			List<DeclareEntity> listDeclareEntity = queueProperties.getQueue();
			for (DeclareEntity declareEntity : listDeclareEntity) 
			{
				if (declareEntity.getQueue() != null && declareEntity.getQueue() != "") 
				{
					Map<String, Object> map = new HashMap<String, Object>();
			    	map.put("createDate", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())); // 设置交换机及队列的创建时间
			    	map.put("x-message-ttl", declareEntity.getQueueTTL()); // 消息队列设置消息的过期时间
			    	rabbitAdmin.declareQueue(new Queue(declareEntity.getQueue(), true,false,false,map));
				}
			}
		}
		if(queueProperties.isActiveListener())
		{
			System.out.println("注册监听器");
			registerListener(); // 注册监听器
		}
	}

	/**
	 * AcknowledgeMode.NONE 自动确认，等效于 autoAck=true
	 * 
	 * AcknowledgeMode.MANUAL 手动确认，等效于 autoAck=false
	 * 
	 * AcknowledgeMode.AUTO 根据方法的执行情况来决定是否是确认还是拒绝（是否重新入queue）
	 * 1: 如果消息成功被消费了，则自动确认
	 * 2： 
	 *    (1)当抛出AmqpRejectAndDontRequeueException异常的时候，则消息会被拒绝，且requeue=false
	 *    (2)当抛出ImmediateAcknowledgeAmqpException异常，则消息会被确认
	 *    (3)其他的异常，则消息会被拒绝，且requeue=true（如果此时只有一个消费者监听该队列，则有发生死循环的风险）
	 *       其中，requeue=true可以通过setDefaultRequeueRejected（默认为true）去设置
	 *    
	 *    要想了解更新详细的代码，则可以分析SimpleMessageListenerContainer.doReceiveAndExecute方法
	 */
	/**
	 * 队列监听器必须动态注入,且在队列和交换机声明后，否则会出现该队列不存在的监听异常
	 * @author chenguang </p>
	 * @date 2019-11-03 15:31:07 </p> </p>
	 */
	@SuppressWarnings("unused")
	private void registerListener() {
		if (!consumerConfigurerAdapter.getQueue().isEmpty())
		{
			int size = consumerConfigurerAdapter.getQueue().size();
			String[] queue = new String[size];
			consumerConfigurerAdapter.getQueue().toArray(queue);
			MessageListenerAdapter adapter = new MessageListenerAdapter(consumerConfigurerAdapter.getIntegratetionMeaasgeHandler()); // 适配器
			adapter.setMessageConverter(consumerConfigurerAdapter.getMessageConverter());  // 自定义转换器 
			
			DefaultListableBeanFactory defaultListableBeanFactory = (DefaultListableBeanFactory) applicationContext.getAutowireCapableBeanFactory();
			//创建bean信息.  
			BeanDefinitionBuilder beanDefinitionBuilder = BeanDefinitionBuilder.genericBeanDefinition(SimpleMessageListenerContainer.class);
			beanDefinitionBuilder.addPropertyValue("connectionFactory", factory);
			beanDefinitionBuilder.addPropertyValue("queueNames", queue);
			beanDefinitionBuilder.addPropertyValue("consumerTagStrategy", new CustomConsumerTagStrategy());
			beanDefinitionBuilder.addPropertyValue("messageListener", adapter);
			beanDefinitionBuilder.addPropertyValue("defaultRequeueRejected", false);
			beanDefinitionBuilder.addPropertyValue("acknowledgeMode", AcknowledgeMode.AUTO);
			beanDefinitionBuilder.addPropertyValue("concurrentConsumers", 1); // 消费者数量设置为1
			//beanDefinitionBuilder.addPropertyValue("acknowledgeMode", AcknowledgeMode.AUTO);
			beanDefinitionBuilder.setInitMethodName("start"); //设置这个bean的init方法
			beanDefinitionBuilder.setDestroyMethodName("stop"); // 设置这个bean的destory方法
			defaultListableBeanFactory.registerBeanDefinition("simpleMessageListenerContainer", beanDefinitionBuilder.getBeanDefinition());
			SimpleMessageListenerContainer container = applicationContext.getBean(SimpleMessageListenerContainer.class);
			container.start();
		}
	}

	/**
	 * 队列 交换机 bingding声明
	 * @author chenguang </p>
	 * @date 2019-11-04 10:33:49 </p> </p>
	 */
	private void declare() {
		//创建Exchange（可重复执行，不会重复创建）
    	//以下代码都可以重复执行 
		List<DeclareEntity> listDeclareEntity = queueProperties.getQueue();
		for (DeclareEntity declareEntity : listDeclareEntity)
		{
			Map<String, Object> map = new HashMap<String, Object>();
	    	map.put("createDate", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())); // 设置交换机及队列的创建时间
	    	if(declareEntity.isDelayed())
	    	{ // 创建延时交换机
	    		map.put("x-delayed-type", declareEntity.getExchangeType());
	    		rabbitAdmin.declareExchange(new CustomExchange(declareEntity.getExchange(), "x-delayed-message", true, false, map));
	    	}
	    	else
	    	{
	    		if (declareEntity.getExchangeType().equals(DetectRabbitMQConstant.EXCHANGE_TYPE_FANOUT))
	    		{ // fanout
	    			rabbitAdmin.declareExchange(new FanoutExchange(declareEntity.getExchange(), true, false,map));
				}
	    		else if (declareEntity.getExchangeType().equals(DetectRabbitMQConstant.EXCHANGE_TYPE_TOPIC))
	    		{ // topic
					rabbitAdmin.declareExchange(new TopicExchange(declareEntity.getExchange(), true, false, map));
				}
	    		else if (declareEntity.getExchangeType().equals(DetectRabbitMQConstant.EXCHANGE_TYPE_DIRECT))
	    		{ // direct
					rabbitAdmin.declareExchange(new DirectExchange(declareEntity.getExchange(), true, false, map));
				}
	    		else 
	    		{ // 不在三种交换机范围内，不进行声明
					continue;
				}
			}
	    	map.put("x-message-ttl", declareEntity.getQueueTTL()); // 消息队列设置消息的过期时间,默认为1800秒
	    	if(declareEntity.isBroadcast())
	    	{// 判断是否为广播队列
	    		rabbitAdmin.declareQueue(new Queue(declareEntity.getQueue(), true,true,true,map)); // 排他性设置为true，自动删除设置为true
	    	}
	    	else
	    	{
	    		rabbitAdmin.declareQueue(new Queue(declareEntity.getQueue(), true,false,false,map));
	    	}
	    	
	    	if(declareEntity.isDelayed())
	    	{// 创建延时交换机的绑定关系
	    		rabbitAdmin.declareBinding(BindingBuilder.bind(new Queue(declareEntity.getQueue())).to(new CustomExchange(declareEntity.getExchange(),"x-delayed-message")).with(declareEntity.getRoutingKey()).noargs());
	    	}
	    	else
	    	{
	    		if (declareEntity.getExchangeType().equals(DetectRabbitMQConstant.EXCHANGE_TYPE_FANOUT))
	    		{
	    			rabbitAdmin.declareBinding(BindingBuilder.bind(new Queue(declareEntity.getQueue())).to(new FanoutExchange(declareEntity.getExchange())));
				}
	    		else if (declareEntity.getExchangeType().equals(DetectRabbitMQConstant.EXCHANGE_TYPE_TOPIC))
	    		{
	    			rabbitAdmin.declareBinding(BindingBuilder.bind(new Queue(declareEntity.getQueue())).to(new TopicExchange(declareEntity.getExchange())).with(declareEntity.getRoutingKey()));
				}
	    		else if (declareEntity.getExchangeType().equals(DetectRabbitMQConstant.EXCHANGE_TYPE_DIRECT))
	    		{
	    			rabbitAdmin.declareBinding(BindingBuilder.bind(new Queue(declareEntity.getQueue())).to(new DirectExchange(declareEntity.getExchange())).with(declareEntity.getRoutingKey()));
				}
	    		
			}
		}
	}

}
