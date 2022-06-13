package com.gdctjt.report.core.listener;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.ApplicationListener;

import com.gdctjt.report.core.event.ReportEvent;

/**
 * 填报表的全局事件监听器，即所有业务事件均需要在这里统一分发处理.
 * @author yekuncai
 * @date 2022-04-14 15:23:55
 */
public class GlobalEventListener implements ApplicationListener<ReportEvent>
{
	// 事件及事件的处理器
	private Map<String, EventHandler> handlers = new HashMap<>();

	@Override
	public void onApplicationEvent(ReportEvent event)
	{
		String reportClassName = event.getReportClassName();
		// 根据事件的报表类名称reportClassName,找到对应的事件处理器
		EventHandler eventHandler = this.handlers.get(reportClassName);
		if(eventHandler == null)
		{
			return;
		}
		eventHandler.handle(event);
	}

	public void addHandler(String reportClassName, EventHandler eventHandler)
	{
		handlers.put(reportClassName, eventHandler);
	}
}
