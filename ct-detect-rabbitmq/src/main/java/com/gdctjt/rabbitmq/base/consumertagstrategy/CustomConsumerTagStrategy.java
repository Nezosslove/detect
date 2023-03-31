package com.gdctjt.rabbitmq.base.consumertagstrategy;

import java.net.InetAddress;

import org.springframework.amqp.support.ConsumerTagStrategy;

/**
 * 自定义消费者标签策略
 * @author chenguang
 * @date 2019-11-03 14:32:35
 */
public class CustomConsumerTagStrategy implements ConsumerTagStrategy {

	@Override
	public String createConsumerTag(String queue) {
		String tag = getInetAddress();
		return tag+"_"+queue;
	}

	/**
	 * 获取本机Ip
	 * @author chenguang </p>
	 * @date 2019-11-02 10:26:08 </p>
	 * @return </p>
	 */
	@SuppressWarnings({ "static-access", "unused" })
	private String getInetAddress() {
		InetAddress ia = null;
		try {
			ia = ia.getLocalHost();
			String localname = ia.getHostName();
			String localip = ia.getHostAddress();
			//System.out.println("本机名称是：" + localname);
			//System.out.println("本机的ip是 ：" + localip);
			return localip;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "emptyIP";
	}
}
