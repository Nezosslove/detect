package com.gdctjt.report.core.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
//import com.gdctjt.core.entity.BpmOpinionVO;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.BlankUtil;
import com.gdctjt.core.utils.Util;
//import com.gdctjt.feign.activiti.IActivitiFeign;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;

/**
 * .
 * @author liyuci
 * @date 2018-04-18 08:54:34
 */
@Slf4j
@Component
public class BaseUtil extends Util implements ApplicationContextAware
{

	private static ApplicationContext applicationContext = null;

	/**
	 * http请求工具类.
	 */
	public static HttpUtils httpUtils = new HttpUtils();

	/**
	 * applicationContext工具类.
	 */
	public static AppContextUtil appContext = null;

	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException
	{
		if(BaseUtil.applicationContext == null)
		{
			BaseUtil.applicationContext = applicationContext;
		}
		appContext = new AppContextUtil(BaseUtil.applicationContext);
	}

	/**
	 * 向墨迹天气api发送post请求，获取天气信息.
	 * @author yekuncai
	 * @date 2019-05-08 08:38:15
	 * @param path 路径
	 * @param cityId 城市id
	 * @param token token
	 * @return
	 */
	@SuppressWarnings("static-access")
	public static JSONObject gainWeather(String path, String cityId, String token)
	{
		String host = "http://aliv13.data.moji.com";
		String method = "POST";
		String appcode = "62d6ba3472324d97b89df70d8b3eb0ae";
		Map<String, String> headers = new HashMap<String, String>();
		// 最后在header中的格式(中间是英文空格)为Authorization:APPCODE
		// 83359fd73fe94948385f570e3c139105
		headers.put("Authorization", "APPCODE " + appcode);
		// 根据API的要求，定义相对应的Content-Type
		headers.put("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
		Map<String, String> querys = new HashMap<String, String>();
		Map<String, String> bodys = new HashMap<String, String>();
		bodys.put("cityId", cityId);
		bodys.put("token", token);

		try
		{
			if (Util.blank.isNotBlank(path) && Util.blank.isNotBlank(cityId) && Util.blank.isNotBlank(token))
			{
				HttpResponse response = BaseUtil.httpUtils.doPost(host, path, method, headers, querys, bodys);
				// 获取response的body
				String entity = EntityUtils.toString(response.getEntity());
				if(Util.blank.isNotBlank(entity))
				{
					JSONObject data = JSONObject.parseObject(entity).getJSONObject("data");
					return data;
				}
			}
		}
		catch(Exception e)
		{
			log.error(e.getMessage());
		}
		return new JSONObject();
	}
	
	/**
	 * 
	 * 获取指定年月的最后一天
	 * @author xiaoqiang
	 * @date 2021年1月21日
	 * @param yearMonth 202006
	 * @return Date
	 */
	public static Date getLastDayOfMonth(String yearMonth) {
        Calendar calendar = Calendar.getInstance();
        int month = Integer.parseInt(yearMonth.substring(4, 6));
        int year = Integer.parseInt(yearMonth.substring(0, 4));
        calendar.set(Calendar.YEAR, year);
        // 设置月份
        calendar.set(Calendar.MONTH, month - 1);
        // 获取某月最大天数
        int lastDay = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        // 设置日历中月份的最小天数
        calendar.set(Calendar.DAY_OF_MONTH, lastDay);
        return calendar.getTime();
    }
	
	/**
	 * 
	 * 获取指定年月的第一天
	 * @author xiaoqiang
	 * @date 2021年1月21日
	 * @param yearMonth 202006
	 * @return String
	 */
	public static Date getFirstDayOfMonth(String yearMonth) {
        Calendar calendar = Calendar.getInstance();
        int month = Integer.parseInt(yearMonth.substring(4, 6));
        int year = Integer.parseInt(yearMonth.substring(0, 4));
        calendar.set(Calendar.YEAR, year);
        // 设置月份
        calendar.set(Calendar.MONTH, month - 1);
        // 获取某月最小天数
        int firstDay = calendar.getActualMinimum(Calendar.DAY_OF_MONTH);
        // 设置日历中月份的最小天数
        calendar.set(Calendar.DAY_OF_MONTH, firstDay);
        return calendar.getTime();
    }

	public static String validateAndFormatAmount(BigDecimal amount)
	{
		String formatAmount = "";
		if(!Objects.isNull(amount)
				&& amount.compareTo(BigDecimal.ZERO) != 0)
		{
			DecimalFormat df = new DecimalFormat("#,##0");
			formatAmount = df.format(amount);
		}
		return formatAmount;
	}

	public static String validateAndFormatAmountNumPoint(BigDecimal amount)
	{
		String formatAmount = "";
		if(!Objects.isNull(amount)
				&& amount.compareTo(BigDecimal.ZERO) != 0)
		{
			DecimalFormat df = new DecimalFormat("#,##0.00");
			formatAmount = df.format(amount);
		}
		return formatAmount;
	}

//	/**
//	 * 获取审批意见Map
//	 * @author liuxuxin
//	 * @date 2022-03-23 13:52:55
//	 * @param bpmInstId BPM流程实例id
//	 * @param activitiFeign 工作流Feign
//	 */
//	public static Map<String, String> getOpinion(String bpmInstId, IActivitiFeign activitiFeign)
//	{
//		Map<String, String> opinionMap = new HashMap<String, String>();
//		RestResult restResult = activitiFeign.listBusinessOpinion(bpmInstId, null);
//		if(BlankUtil.isNotBlank(restResult) && restResult.getCode() == RestCode.OK.getCode() && BlankUtil.isNotBlank(restResult.getData()))
//		{
//			String voJson = JSON.toJSONString(restResult.getData());
//			List<BpmOpinionVO> bpmOpinionVOList = JSON.parseObject(voJson, new TypeReference<List<BpmOpinionVO>>(){});
//			StringBuilder sb = new StringBuilder();
//			for(BpmOpinionVO opi : bpmOpinionVOList)
//			{
//				sb.setLength(0);
//				// 有驳回的情况，需要把所有意见拼接
//				String beforeOPI = opinionMap.get(opi.getActNodeTitle());
////				String opinion = opi.getOpinion();
//				if(BlankUtil.isNotBlank(beforeOPI))
//				{
//					sb.append(beforeOPI).append("\n").append(opi.getUserName())
//							.append("[").append(opi.getApproveDate()).append("]");
//				}
//				else
//				{
//					sb.append(opi.getUserName()).append("[").append(opi.getApproveDate()).append("]");
//				}
////				if(BlankUtil.isNotBlank(opinion))
////				{
////					sb.append(" ").append(opinion);
////					if(!opinion.contains("。"))
////					{
////						sb.append("。");
////					}
////				}
//				opinionMap.put(opi.getActNodeTitle(), sb.toString());
//			}
//		}
//		return opinionMap;
//	}

}
