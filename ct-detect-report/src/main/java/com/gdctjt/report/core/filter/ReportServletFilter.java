package com.gdctjt.report.core.filter;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.report.core.event.ReportEvent;
import com.gdctjt.report.core.util.BaseUtil;
import com.google.gson.Gson;

/**
 * 填报表保存提交过滤器
 * @author yekuncai
 * @date 2022-04-14 16:01:32
 */
@Component
@Order(1)
public class ReportServletFilter implements Filter
{
	@Override
	public void destroy()
	{
	}

	@SuppressWarnings({"static-access", "unchecked"})
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterchain) throws IOException, ServletException
	{
		HttpServletRequest httpPRequest = (HttpServletRequest)request;
		String requestURI = httpPRequest.getRequestURI();
		String action = httpPRequest.getParameter("action");
		// 填报表保存提交：uri是/InputServlet，且action=1时
		if("/InputServlet".equals(requestURI) && "1".equals(action))
		{
			String reportClassName = "";
			String data = httpPRequest.getParameter("data");
			String sgid = httpPRequest.getParameter("sgid");
			if(BaseUtil.blank.isNotBlank(data) && BaseUtil.blank.isNotBlank(sgid))
			{
				Map<String, JSONObject> sheetAndTableObjMap = new HashMap<>();
				JSONObject sheetObject = JSONObject.parseObject(data);
				Set<String> sheet1Set = sheetObject.keySet();
				for(String sheetKey : sheet1Set)
				{
					// 设置table
					String tableJson = sheetObject.getString(sheetKey);
					JSONObject tableObject = JSONObject.parseObject(tableJson);
					sheetAndTableObjMap.put(sheetKey, tableObject);

					// 找出第一个reportClassName单元格（如E1），然后获取到该单元格的下一格（如E2）
					Set<String> cellSet = tableObject.keySet();
					TreeSet<String> cellTreeSet = new TreeSet<>(cellSet);
					for(String cellKey : cellTreeSet)
					{
						String cellValue = tableObject.getString(cellKey);
						if("reportClassName".equals(cellValue))
						{
							String letter = cellKey.substring(0, 1);
							String num = cellKey.substring(1, cellKey.length());
							Integer nextNum = Integer.valueOf(num) + 1;
							String nextCellKey = letter + nextNum;
							String reportClassNameStr = tableObject.getString(nextCellKey);
							if(BaseUtil.blank.isNotBlank(reportClassNameStr))
							{
								List<String> reportClassNameList = new Gson().fromJson(reportClassNameStr, List.class);
								reportClassName = reportClassNameList.get(0);
							}
							break;
						}
					}
				}
				if(BaseUtil.blank.isNotBlank(reportClassName))
				{
					// 推送监听事件
					ReportEvent inputReportEvent = new ReportEvent(this);
					inputReportEvent.setReportClassName(reportClassName);
					inputReportEvent.setSgid(sgid);
					inputReportEvent.setData(data);
					inputReportEvent.setSheetAndTableObjMap(sheetAndTableObjMap);
					System.out.println("推送： " + reportClassName + "事件，数据： " + inputReportEvent.toString());
					BaseUtil.appContext.getApplicationContext().publishEvent(inputReportEvent);
				}
			}
		}
		filterchain.doFilter(request, response);
	}

	@Override
	public void init(FilterConfig filterconfig) throws ServletException
	{
	}
}