package com.gdctjt.backstage.core.rabbitmq;

import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * rabbitmq配置
 * @author yekuncai
 * @date 2023/3/31 10:36
 */
@Configuration
public class RabbitmqConfig
{
	@Bean
    public RabbitTemplate createRabbitTemplate(ConnectionFactory connectionFactory) 
	{
        RabbitTemplate rabbitTemplate = new RabbitTemplate();
        rabbitTemplate.setConnectionFactory(connectionFactory);
        // 设置开启Mandatory,才能触发回调函数,无论消息推送结果怎么样都强制调用回调函数
        rabbitTemplate.setMandatory(true);

        rabbitTemplate.setConfirmCallback(new RabbitTemplate.ConfirmCallback()
        {
            @Override
            public void confirm(CorrelationData correlationData, boolean ack, String cause)
            {
                if (!ack)
                {
                    //出现异常
                    System.out.println("ConfirmCallback:     " + "相关数据：" + correlationData);
                    System.out.println("ConfirmCallback:     " + "确认情况：" + ack);
                    System.out.println("ConfirmCallback:     " + "原因：" + cause);
                }
            }
        });

        rabbitTemplate.setReturnCallback(new RabbitTemplate.ReturnCallback()
        {
            @Override
            public void returnedMessage(Message message, int replyCode, String replyText, String exchange, String routingKey)
            {
                System.out.println("ReturnCallback:     " + "消息：" + message);
                System.out.println("ReturnCallback:     " + "回应码：" + replyCode);
                System.out.println("ReturnCallback:     " + "回应信息：" + replyText);
                System.out.println("ReturnCallback:     " + "交换机：" + exchange);
                System.out.println("ReturnCallback:     " + "路由键：" + routingKey);
            }
        });

        return rabbitTemplate;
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

}
