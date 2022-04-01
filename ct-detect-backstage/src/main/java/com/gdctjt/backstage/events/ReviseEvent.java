package com.gdctjt.backstage.events;

import org.springframework.context.ApplicationEvent;

/**
 * 修订痕迹事件信息.
 * @author liyuci
 * @date 2022-03-19 14:50:07
 */
@SuppressWarnings("serial")
public class ReviseEvent extends ApplicationEvent
{
	// 旧数据：上一次历史数据信息
	private Object oldObj;
	// 新数据：正在保存的数据
	private Object newObj;
	// 用户id
	private String userId;
	// 用户名称
	private String userName;
	
	public ReviseEvent(Object source, Object oldObj, Object newObj, String userId, String userName)
	{
		super(source);
		this.oldObj = oldObj;
		this.newObj = newObj;
		this.userId = userId;
		this.userName = userName;
	}

	public Object getOldObj()
	{
		return oldObj;
	}

	public Object getNewObj()
	{
		return newObj;
	}

	public String getUserId()
	{
		return userId;
	}

	public String getUserName()
	{
		return userName;
	}

}
