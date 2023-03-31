package com.gdctjt.rabbitmq.base.constant;

import com.gdctjt.rabbitmq.base.entity.DeclareEntity;

/**
 * 消息队列常量
 * @author chenguang
 * @date 2019-11-07 09:25:32
 */
public class DetectRabbitMQConstant
{

	/**
	 * 消息头中的交换机名称标记
	 */
	public static String HEADER_EXCHANGE_FLAG = "exchange";

	public static final String EXCHANGE_TYPE_FANOUT = "fanout"; // fanout交换机

	public static final String EXCHANGE_TYPE_DIRECT = "direct"; // direct交换机

	public static final String EXCHANGE_TYPE_TOPIC = "topic"; // topic交换机

	/******************minio消息队列********************/
	public final static String DETECT_MDB_EXCHANGE = "detect_mdb_exchange";

	public final static String DETECT_MDB_QUEUE = "detect_mdb_queue";

	public final static String DETECT_MDB_KEY = "detect_mdb_routing_key";

}
