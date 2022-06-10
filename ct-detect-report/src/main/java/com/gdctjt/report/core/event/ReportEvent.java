package com.gdctjt.report.core.event;

import java.util.Map;

import org.springframework.context.ApplicationEvent;

import com.alibaba.fastjson.JSONObject;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 填报表监听事件
 * @author yekuncai
 * @date 2022-04-14 14:56:22
 */
@EqualsAndHashCode(callSuper = false)
@Data
public class ReportEvent extends ApplicationEvent
{

	private static final long serialVersionUID = 1L;

	/**
	 * 报表类名称
	 */
	private String reportClassName;

	/**
	 * 填报表缓存id
	 */
	private String sgid;

	/**
	 * 提交的表单参数
	 */
	private String data;

	/**
	 * data参数转换后的数据
	 * key是sheet名称，value是表单数据对象
	 */
	private Map<String, JSONObject> sheetAndTableObjMap;

	@Override
	public String toString()
	{
		return "InputReportEvent [reportClassName=" + this.reportClassName + ", sgid=" + this.sgid + ", data=" + this.data + "]";
	}

	public ReportEvent(Object source)
	{
		super(source);
	}

}
