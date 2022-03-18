package com.gdctjt.core.aspect;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.ElementKind;
import javax.validation.Path.Node;

import org.apache.commons.lang3.time.StopWatch;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.AccessLog;
import com.gdctjt.core.model.RestFailure;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;

import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;

/**
 * 资源访问日志拦截器.
 * @author liyuci
 * @date 2018-02-04 11:02:04
 */
@Slf4j
@Configuration
@Aspect
public class SystemResourceAccessLogConfig
{

	@Autowired(required = false)
    private ApplicationContext applicationContext;
	@Autowired(required = false)
	private ObjectMapper objectMapper;
	
	@Around("within(@org.springframework.stereotype.Controller *) && @annotation(apiOperation)")
	public Object access(final ProceedingJoinPoint joinPoint, ApiOperation apiOperation) throws Throwable
	{
		StopWatch clock = new StopWatch();
		clock.start();
		AccessLog accessLog = new AccessLog();
		HttpServletRequest request = Util.request.getRequest();
		// 登录的用户账号
		String userAccount = getUserAccount(request);
		accessLog.setUserAccount(userAccount);
		// 请求地址
		String requestUrl = request.getRequestURI();
		accessLog.setRequestUrl(requestUrl);

		// 子系统id
		String subSystemId = getSubSystemId(requestUrl);
		accessLog.setSubSystemId(subSystemId);
		// 请求属于哪个Controller
		String className = joinPoint.getSignature().getDeclaringTypeName();
		accessLog.setClassName(className);
		// 请求的Controller方法
		// 请求的方法描述信息
		String methodDesc = apiOperation.value();
		accessLog.setMethodDesc(methodDesc);
		// 请求的方式，如GET、POST、PUT、DELETE等
		String requestMethod = request.getMethod();
		accessLog.setRequestMethod(requestMethod);

		// 请求参数的对应值
		Enumeration<String> paramName = request.getParameterNames();
		StringBuilder params = new StringBuilder();
		while(paramName.hasMoreElements())
		{
			String name = paramName.nextElement();
			String value = request.getParameter(name);
			params.append(name).append("=").append(value).append("&");
		}
		// 去除最后一个“&”
		if(params.toString().length() > 0)
		{
			accessLog.setParams(params.toString().substring(0, params.toString().length() - 1));
		}
		else
		{
			accessLog.setParams("");
		}
		
		// Ip地址
		String ipAddress = Util.request.getIpAddr(request);
		accessLog.setIpAddress(ipAddress);
		
		Exception e = null;
		Object obj = null;
		try
		{
			// 调用Controller
			obj = joinPoint.proceed();
		}
		catch(Exception ex)
		{
			e = ex;
		}
		finally
		{
			clock.stop();
			// 处理其它异常信息
			obj = handleOtherException(e, obj);
			outputAccessLog(accessLog, joinPoint, apiOperation, clock, obj, e);
		}
		return obj;
	}
	
	/**
	 * 处理其它异常信息.
	 * 用途一：Service的方法参数校验.
	 * 用途二：其它没有返回值的后台报错提示信息.
	 * @author liyuci
	 * @date 2022-03-14 14:40:08
	 * @param e	  
	 * @return    是否通过PrintWriter返回了RestResult信息
	 */
	public Object handleOtherException(Exception e, Object obj) throws Exception
	{
		// 如果调用Controller报错并且没有返回值时，默认为：失败.
		if(obj == null)
		{
			obj = RestResult.failure();
		}
		if(e instanceof ConstraintViolationException)
		{
			RestResult<List<RestFailure>> restResult = RestResult.failure(RestCode.VALIDATEREQUESTARGUMENTFAILURE);
			// Service的类名称
			String className = "";
			// Service的方法名称
			String method = "";
			ConstraintViolationException exception = (ConstraintViolationException)e;
			// 一般情况下Service的校验注解会在接口方法和实现方法中同时使用，遇到校验错误时，会出现两条错误信息（仅参数名称不一样，新的为：argX）.
	        Set<ConstraintViolation<?>> constraintViolationSet = exception.getConstraintViolations();
	        for(ConstraintViolation<?> constraintViolation : constraintViolationSet)
	        {
	        	if(Util.blank.isNotBlank(method))
	        	{
	        		break;
	        	}
	        	className = constraintViolation.getRootBean().getClass().getSimpleName();
	        	Iterator<Node> nodeIterator = constraintViolation.getPropertyPath().iterator();
	        	while(nodeIterator.hasNext())
	        	{
	        		Node node = nodeIterator.next();
	        		if(node.getKind().equals(ElementKind.METHOD))
	        		{
	        			method = node.getName();
	        			break;
	        		}
	        	}
	        }
	        String msgs = exception.getMessage();
	        if(msgs.contains(method + "."))
	        {
	        	msgs = msgs.replaceAll(method + ".", "");
	        }
	        // 拆分msgs字符串，如：arg0: 不能为空, fileName: 不能为空
	        if(Util.blank.isNotBlank(msgs))
	        {
	        	String[] arrMsg = msgs.split(", ");
	        	List<RestFailure> listRestFailure = new ArrayList<>();
	        	RestFailure restFailure = null;
	        	for(String msg : arrMsg)
	        	{
	        		restFailure = new RestFailure();
	        		if(Util.blank.isNotBlank(msg) && msg.contains(": "))
	        		{
	        			String[] arrKeyMsg = msg.split(": ");
	        			if(arrKeyMsg.length == 1)
	        			{
	        				restFailure.setKey(arrKeyMsg[0]);
	        				restFailure.setMsg(arrKeyMsg[0]);
	        			}
	        			else if(arrKeyMsg.length > 1)
	        			{
	        				// 去除重复的接口参数argX的报错信息.
	        				if(arrKeyMsg[0].contains("arg"))
	        				{
	        					continue;
	        				}
	        				restFailure.setKey(arrKeyMsg[0]);
	        				restFailure.setMsg(arrKeyMsg[1] + "【" + className + "." + method + "(...)方法的参数】");
	        			}
	        		}
	        		else
	        		{
	        			restFailure.setMsg(msg);
	        		}
	        		listRestFailure.add(restFailure);
	        	}
	        	restResult.setData(listRestFailure);
	        }
	        obj = restResult;
		}
		return obj;
	}

	@Around("within(@org.springframework.web.bind.annotation.RestController *) && @annotation(apiOperation)")
	public Object restAccess(final ProceedingJoinPoint joinPoint, ApiOperation apiOperation) throws Throwable
	{
		return access(joinPoint, apiOperation);
	}

	/**
	 * 输出http访问日志信息.
	 * @author liyuci
	 * @date 2018-02-04 14:25:48
	 * @param joinPoint
	 * @param apiOperation
	 * @param request
	 * @param startTime
	 * @param endTime
	 * @throws Exception
	 */
	private void outputAccessLog(AccessLog accessLog, final ProceedingJoinPoint joinPoint, ApiOperation apiOperation, 
			StopWatch clock, Object result, Exception e) throws Exception
	{
		// 获取Controller的方法名称
		accessLog.setMethodName(joinPoint.getSignature().getName());
		// 耗时多少毫秒
		accessLog.setTakeTime(clock.getTime());
		accessLog.setCreateDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
		// 记录报错信息
		if(null != e)
		{
			String msg = stackTraceToString(e.getClass().getName(), e.getMessage(), e.getStackTrace());
			// 请求的报错信息，报错时才会存在值
			accessLog.setExceptionName(e.getClass().getName());
			accessLog.setExceptionMsg(msg);
			String json = objectMapper.writeValueAsString(accessLog);
			log.error(json);
		}
		else
		{
			String json = objectMapper.writeValueAsString(accessLog);
			log.info(json);
		}
	}
	
	private String stackTraceToString(String exceptionName, String exceptionMessage, StackTraceElement[] elements) 
	{
        StringBuilder strbuff = new StringBuilder();
        for (StackTraceElement stet : elements) 
        {
            strbuff.append(stet + "\n");
        }
        String message = exceptionName + ":" + exceptionMessage + "\n\t" + strbuff.toString();
        return message;
    }

	/**
	 * 获取登录用户的账号信息.
	 * @author liyuci
	 * @date 2019-10-27 16:50:41
	 * @param request
	 * @return
	 */
	private String getUserAccount(HttpServletRequest request)
	{
		//
		return null;
	}
	
	/**
	 * 获取子系统id. SpringBoot项目上下文id是否存在：
	 * 1、存在：该id是由“spring.application.name”和“-n”组成的，n是数字，如ct-backstage-1;
	 * 2、不存在：截取请求路径中的第一段路径信息.
	 * @author liyuci
	 * @date 2019-10-28 09:59:07
	 * @return
	 */
	private String getSubSystemId(String requestUrl)
	{
		String subSystemId = "";
		if(this.applicationContext != null)
		{
			String applicationId = this.applicationContext.getId();
			if(Util.blank.isNotBlank(applicationId))
			{
				//是否包含有“-”
				if(applicationId.contains("-"))
				{
					subSystemId = applicationId.substring(0, applicationId.lastIndexOf("-"));
				}
				else
				{
					subSystemId = applicationId;
				}
			}
		}
		else if(Util.blank.isNotBlank(requestUrl))
		{
			//是否以“/”作为开始符
			if(requestUrl.startsWith("/"))
			{
				requestUrl = requestUrl.substring(1);
			}
			//是否还存在“/”
			if(requestUrl.contains("/"))
			{
				subSystemId = requestUrl.substring(0, requestUrl.indexOf("/"));
			}
			else
			{
				subSystemId = requestUrl;
			}
		}
		return subSystemId;
	}
	
}
