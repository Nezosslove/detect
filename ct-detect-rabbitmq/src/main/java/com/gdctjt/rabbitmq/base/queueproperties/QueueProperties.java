package com.gdctjt.rabbitmq.base.queueproperties;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.gdctjt.rabbitmq.base.entity.DeclareEntity;

@Component
public class QueueProperties {

	private List<DeclareEntity> queue = new ArrayList<>();
	/**
	 * 是否激活监听器,默认true,false则不监听队列
	 */
	private boolean activeListener = true;
    /**
     * 是否进行队列声明,默认为true,false则不进行队列和交换机的binding声明
     */
	private boolean activeDeclare=true;
	public List<DeclareEntity> getQueue() {
		return queue;
	}

	public void setQueue(List<DeclareEntity> queue) {
		this.queue = queue;
	}

	public boolean isActiveListener() {
		return activeListener;
	}

	public void setActiveListener(boolean activeListener) {
		this.activeListener = activeListener;
	}

	public boolean isActiveDeclare() {
		return activeDeclare;
	}

	public void setActiveDeclare(boolean activeDeclare) {
		this.activeDeclare = activeDeclare;
	}

}
