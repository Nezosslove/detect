package com.gdctjt.rabbitmq.base.entity;


import java.io.Serializable;

/**
 * 消息实体类
 * @author chenguang
 * @date 2019-11-01 08:40:44
 */
public class MessageEntity<T> implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 4004591127253966805L;
	/**
	 * 
	 */
    private T t;

    public T getT() {
        return t;
    }

    public void setT(T t) {
        this.t = t;
    }
}
