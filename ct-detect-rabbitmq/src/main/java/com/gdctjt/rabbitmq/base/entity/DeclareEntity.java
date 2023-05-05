package com.gdctjt.rabbitmq.base.entity;

import com.gdctjt.rabbitmq.base.constant.DetectRabbitMQConstant;

/**
 * 声明类实体(用于声明交换机以及队列的绑定关系)
 * @author chenguang
 * @date 2019-11-03 09:55:34
 */
public class DeclareEntity {
	/**
	 * 交换机名称
	 */
	private String exchange;
	/**
	 * 队列名称
	 */
	private String queue;
	/**
	 * 队列中消息的过期时间(如果消息也设置了过期时间,则过期时间小的生效,默认30min)
	 */
	private Integer queueTTL = 1800000;
	/**
	 * 是否进行广播(如果为true,则该队列将为随机队列，具有排他性和自动删除两个属性)
	 */
	private boolean isBroadcast = false;
	/**
	 * 是否需要监听该队列(默认为false)
	 */
	private boolean listen = false;
	/**
	 * 是否是延时交换机(默认为false)
	 */
	private boolean delayed = false;
	/**
	 * 路由key
	 */
	private String routingKey;
	/**
	 * 交换机类型(默认为fanout)
	 */
	private String exchangeType = DetectRabbitMQConstant.EXCHANGE_TYPE_FANOUT;
	
	/**
	 * 
	 * @param exchange 交换机名</p>
	 * @param queue 队列名</p>
	 * @param queueTTL 队列中消息的过期时间</p>
	 */
	public DeclareEntity(String exchange, String queue, Integer queueTTL) {
		super();
		this.exchange = exchange;
		this.queue = queue;
		this.queueTTL = queueTTL;
	}
	/**
	 * 
	 * @param exchange 交换机</p>
	 * @param queue 队列名</p>
	 */
	public DeclareEntity(String exchange, String queue) {
		super();
		this.exchange = exchange;
		this.queue = queue;
	}

	/**
	 * 
	 * @param exchange 交换机</p>
	 * @param queue 队列名</p>
	 * @param queueTTL 队列中消息的过期时间</p>
	 * @param routingKey 路由key</p>
	 * @param exchangeType 交换机类型</p>
	 */
	public DeclareEntity(String exchange, String queue, Integer queueTTL,String routingKey, String exchangeType) {
		super();
		this.exchange = exchange;
		this.queue = queue;
		if(queueTTL != null && queueTTL > 0)
		{
			this.queueTTL = queueTTL;	
		}
		this.routingKey = routingKey;
		this.exchangeType = exchangeType;
	}
	
	/**
	 * 
	 * @param exchange 交换机名称
	 * @param queue 队列名称
	 * @param queueTTL 队列超时时间
	 * @param delayed 是否延时交换机
	 * @param routingKey 路由key
	 * @param exchangeType 交换机类型
	 */
	public DeclareEntity(String exchange, String queue, Integer queueTTL, boolean delayed, String routingKey,
			String exchangeType) {
		super();
		this.delayed = delayed;
		this.exchange = exchange;
		this.queue = queue;
		if(queueTTL != null && queueTTL > 0)
		{
			this.queueTTL = queueTTL;	
		}
		this.routingKey = routingKey;
		this.exchangeType = exchangeType;
	}
	/**
	 * 
	 * @param exchange 交换机</p>
	 * @param queue 队列名</p>
	 * @param routingKey 路由key</p>
	 * @param exchangeType 交换机类型</p>
	 */
	public DeclareEntity(String exchange, String queue, String routingKey, String exchangeType) {
		super();
		this.exchange = exchange;
		this.queue = queue;
		this.routingKey = routingKey;
		this.exchangeType = exchangeType;
	}
	
	public DeclareEntity(String exchange, String queue, String routingKey,Boolean isBroadcast, String exchangeType) {
		super();
		this.exchange = exchange;
		this.queue = queue;
		this.routingKey = routingKey;
		this.exchangeType = exchangeType;
		if(isBroadcast)
		{// 如果是广播队列，则必须交换机的类型必须是fanout
			this.isBroadcast = isBroadcast;
			this.exchangeType = DetectRabbitMQConstant.EXCHANGE_TYPE_FANOUT;
		}
	}
	public String getExchange() {
		return exchange;
	}
	public void setExchange(String exchange) {
		this.exchange = exchange;
	}
	public String getQueue() {
		return queue;
	}
	public void setQueue(String queue) {
		this.queue = queue;
	}
	public boolean isListen() {
		return listen;
	}
	public void setListen(boolean listen) {
		this.listen = listen;
	}
	public boolean isDelayed() {
		return delayed;
	}
	public void setDelayed(boolean delayed) {
		this.delayed = delayed;
	}
	public Integer getQueueTTL() {
		return queueTTL;
	}
	public void setQueueTTL(Integer queueTTL) {
		this.queueTTL = queueTTL;
	}
	public String getRoutingKey() {
		return routingKey;
	}
	public void setRoutingKey(String routingKey) {
		this.routingKey = routingKey;
	}
	public String getExchangeType() {
		return exchangeType;
	}
	public void setExchangeType(String exchangeType) {
		this.exchangeType = exchangeType;
	}
	public boolean isBroadcast() {
		return isBroadcast;
	}
	public void setBroadcast(boolean isBroadcast) {
		this.isBroadcast = isBroadcast;
	}
	
}
