package com.gdctjt.report.core.listener;

import com.gdctjt.report.core.event.ReportEvent;

/**
 * 监听器的事件处理器接口.
 * @author yekuncai
 * @date 2022-04-14 15:20:19
 */
public interface EventHandler
{

	void handle(ReportEvent event);
}
