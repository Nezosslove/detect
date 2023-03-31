package com.gdctjt.rabbitmq.base.messagehandler;

import com.gdctjt.rabbitmq.base.entity.MessageEntity;

/**
 * 消息接收处理器(抽象类)
 * @author chenguang
 * @date 2019-11-02 14:08:19
 */
public interface MessageHandler {

	/**
	 * 消息处理类
	 * @author chenguang </p>
	 * @date 2019-11-02 14:18:08 </p>
	 * @param message </p>
	 */
	void handleMessage(MessageEntity<?> message) throws Exception;
	
	/**
	 * 获取当前处理器对应的交换机名称
	 * @author chenguang </p>
	 * @date 2019-11-02 14:37:10 </p>
	 * @return </p>
	 */
    String getHandlerExchangeName();
}
