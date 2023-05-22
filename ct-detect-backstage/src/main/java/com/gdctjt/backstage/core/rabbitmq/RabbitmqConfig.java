package com.gdctjt.backstage.core.rabbitmq;

import javax.annotation.PostConstruct;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Exchange;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.gdctjt.backstage.core.hikvision.services.RabbitMQConfirmCallbackService;
import com.gdctjt.backstage.core.hikvision.services.RabbitMQReturnCallbackService;
import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;

/**
 * rabbitmq配置
 * @author yekuncai
 * @date 2023/3/31 10:36
 */
@Configuration
public class RabbitmqConfig
{
	@Autowired
	private RabbitTemplate rabbitTemplate;
	@Autowired
	private RabbitMQConfirmCallbackService rabbitMQConfirmCallbackService;
	@Autowired
	private RabbitMQReturnCallbackService rabbitMQReturnCallbackService;
	
	@PostConstruct
    public void init()
	{
        rabbitTemplate.setConfirmCallback(rabbitMQConfirmCallbackService);
        rabbitTemplate.setReturnCallback(rabbitMQReturnCallbackService);
    }
	
    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) 
    {
        RabbitAdmin rabbitAdmin = new RabbitAdmin(connectionFactory);
        rabbitAdmin.setAutoStartup(true);
        return rabbitAdmin;
    }

    /** 
      * 声明交换机
      * @author: yekuncai
      * @date: 2023/3/31 10:36
      * @param  
      * @return: 
      */
    @Bean(DetectRabbitMQConstant.DETECT_MDB_EXCHANGE)
    public Exchange exchangeMDB()
    {
        return ExchangeBuilder.fanoutExchange(DetectRabbitMQConstant.DETECT_MDB_EXCHANGE).durable(true).build();
    }
	
	/** 
	  * 创建消息队列-detect_mdb_queue
	  * @author: yekuncai
	  * @date: 2023/3/31 10:36
	  * @param  
	  * @return: 
	  */
	@Bean(DetectRabbitMQConstant.DETECT_MDB_QUEUE)
	public Queue queueMDB()
	{
		return new Queue(DetectRabbitMQConstant.DETECT_MDB_QUEUE);
	}

    /** 
      * 队列绑定交换机，指定routingKey
      * @author: yekuncai
      * @date: 2023/3/31 10:36
      * @param queue 
      * @param exchange 
      * @return: 
      */
    @Bean
    public Binding bindingMDB(@Qualifier(DetectRabbitMQConstant.DETECT_MDB_QUEUE) Queue queue,
                              @Qualifier(DetectRabbitMQConstant.DETECT_MDB_EXCHANGE) Exchange exchange)
    {
        return BindingBuilder.bind(queue).to(exchange).with(DetectRabbitMQConstant.DETECT_MDB_KEY).noargs();
    }
    
    /**
     * @MethodName: queueMDB
     * @Description: 创建队列-摄像头定位数据
     * @author durenniu
     * @return Queue
     * @date 2023-05-22 10:51:07
     */
    @Bean(DetectRabbitMQConstant.DETECT_VIDEO_CHANNEL_GPS_QUEUE)
	public Queue queueVideoChannelGPSQueue()
	{
		return new Queue(DetectRabbitMQConstant.DETECT_VIDEO_CHANNEL_GPS_QUEUE);
	}

}
