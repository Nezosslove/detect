package com.gdctjt.rabbitmq.base.messagehandler;

import com.gdctjt.rabbitmq.base.entity.MessageEntity;

public class OneHandler implements MessageHandler {

	private static final String HANDLER_TYPE = "fanout.exchange1";
	
	@Override
	public void handleMessage(MessageEntity<?> message) {
          System.out.println("OneHandler");
	}

	@Override
	public String getHandlerExchangeName() {
		return HANDLER_TYPE;
	}

}
