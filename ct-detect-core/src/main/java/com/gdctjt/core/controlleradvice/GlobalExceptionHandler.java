package com.gdctjt.core.controlleradvice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.ElementKind;
import javax.validation.Path.Node;
import javax.validation.ValidationException;

import org.apache.commons.lang3.StringUtils;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestFailure;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;

/**
 * 全局异常处理.
 * @author liyuci
 * @date 2021-01-24 16:55:40
 */
@RestControllerAdvice
public class GlobalExceptionHandler
{
	/**
	 * 校验RestController方法参数为实体类的异常处理.
	 * @author liyuci
	 * @date 2021-01-26 13:42:30
	 * @param exception
	 * @return
	 */
	@ExceptionHandler({BindException.class})
    public RestResult<List<RestFailure>> entityValidExceptionHandler(BindException exception)
	{
		List<RestFailure> listRestFailure = new ArrayList<>();
		RestResult<List<RestFailure>> restResult = null;
        List<ObjectError> allErrors = exception.getBindingResult().getAllErrors();
        if(Util.blank.isNotBlank(allErrors))
        {
        	restResult = RestResult.failure(RestCode.VALIDATEREQUESTARGUMENTFAILURE);
        	RestFailure restFailure = null;
        	for(ObjectError objectError : allErrors)
        	{
        		if(Util.blank.isNotBlank(objectError.getArguments()))
        		{
        			String[] arrCode = ((DefaultMessageSourceResolvable)objectError.getArguments()[0]).getCodes();
            		if(Util.blank.isNotBlank(arrCode) && arrCode.length > 0 
            				&& Util.blank.isNotBlank(objectError.getDefaultMessage()))
            		{
            			restFailure = new RestFailure();
            			// 重新设置错误信息及获取输入的值
            			String msg = objectError.getDefaultMessage();
            			if(Util.blank.isNotBlank(msg) && msg.contains("Exception"))
            			{
            				msg = "数据格式错误";
            			}
            			if(objectError instanceof FieldError)
        				{
        					FieldError fieldError = (FieldError)objectError;
        					// 获取数据格式类型
        					String[] codes = fieldError.getCodes();
        					// 数据格式有误时才输出期望的类型信息
        					if(msg.contains("数据格式错误") && Util.blank.isNotBlank(codes) && codes.length >= 2
        							&& codes[codes.length - 2].contains("."))
        					{
        						msg += "，期望类型为：" + codes[codes.length - 2].substring(codes[codes.length - 2].lastIndexOf(".") + 1);
        					}
        					// 提示数据为空时，不输出当前值信息
        					if(!msg.contains("不能为空") && !msg.contains("不能为null"))
        					{
        						msg += "，当前值为：" + fieldError.getRejectedValue();
        					}
        				}
            			restFailure.setKey(arrCode[arrCode.length - 1]);
            			restFailure.setMsg(msg);
            			listRestFailure.add(restFailure);
            		}
        		}
        	}
        	restResult.setData(listRestFailure);
        }
        return restResult;
    }
	
	/**
	 * 校验RestController方法参数为基本类型的异常处理.
	 * @author liyuci
	 * @date 2021-02-22 12:04:47
	 * @param exception
	 * @return
	 */
	@ExceptionHandler({ValidationException.class})
	public RestResult<List<RestFailure>> methodArgumentNotValidExceptionHandler(ValidationException exception)
	{
		//类方法名称
		String classMethod = "";
        Set<ConstraintViolation<?>> constraintViolationSet = null;
        if(exception instanceof ConstraintViolationException)
        {
        	constraintViolationSet = ((ConstraintViolationException)exception).getConstraintViolations();
        }
        // 获取方法名称
        for(ConstraintViolation<?> constraintViolation : constraintViolationSet)
        {
        	Iterator<Node> nodeIterator = constraintViolation.getPropertyPath().iterator();
        	while(nodeIterator.hasNext())
        	{
        		Node node = nodeIterator.next();
        		if(node.getKind().equals(ElementKind.METHOD))
        		{
        			classMethod = node.getName();
        			break;
        		}
        	}
        }
        RestResult<List<RestFailure>> restResult = RestResult.failure(RestCode.VALIDATEREQUESTARGUMENTFAILURE);
        String msgs = exception.getMessage();
        // 去除报错参数名称的方法名前缀信息
        if(Util.blank.isNotBlank(classMethod)
        		&& Util.blank.isNotBlank(msgs))
        {
        	msgs = msgs.replaceAll(classMethod + ".", "");
        }
        // 如：fileSuffix: 不能为空, fileName: 不能为空, mobile: 不能为空，根据规则先按照“, ”进行分割再按照“: ”进行字段提示分割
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
        				restFailure.setKey(arrKeyMsg[0]);
        				restFailure.setMsg(arrKeyMsg[1]);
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
		return restResult;
	}
	
	/**
	 * 校验RestController方法参数类型转换的异常处理.
	 * @author liyuci
	 * @date 2022-03-01 14:40:35
	 * @param exception
	 * @return
	 */
	@ExceptionHandler({MethodArgumentTypeMismatchException.class})
	public RestResult<List<RestFailure>> methodArgumentTypeMismatchValidExceptionHandler(MethodArgumentTypeMismatchException exception)
	{
		List<RestFailure> listRestFailure = new ArrayList<>();
		RestResult<List<RestFailure>> restResult = RestResult.failure(RestCode.VALIDATEREQUESTARGUMENTFAILURE);
		StringBuilder msg = new StringBuilder();
		msg.append("数据格式错误");
		if(Util.blank.isNotBlank(exception.getRequiredType())
				&& Util.blank.isNotBlank(exception.getRequiredType().getSimpleName()))
		{
			msg.append("，期望类型为：" + exception.getRequiredType().getSimpleName());
		}
		msg.append("，当前值为：");
		msg.append(exception.getValue());
		RestFailure restFailure = new RestFailure();
		restFailure.setKey(exception.getName());
		restFailure.setMsg(msg.toString());
		listRestFailure.add(restFailure);
		restResult.setData(listRestFailure);
		return restResult;
	}
	
	/**
	 * 校验RestController请求方式的异常处理.
	 * @author liyuci
	 * @date 2022-03-04 12:06:05
	 * @param exception
	 * @return
	 */
	@ExceptionHandler({HttpRequestMethodNotSupportedException.class})
	public RestResult<List<RestFailure>> methodNotSupportedExceptionHandler(HttpRequestMethodNotSupportedException exception)
	{
		List<RestFailure> listRestFailure = new ArrayList<>();
		RestResult<List<RestFailure>> restResult = RestResult.failure(RestCode.METHODNOTSUPPORTED);
		StringBuilder msg = new StringBuilder();
		msg.append("请求方式错误");
		if(Util.blank.isNotBlank(exception.getSupportedMethods()))
		{
			
			msg.append("，期望方式为：[" + StringUtils.join(exception.getSupportedMethods(), ",") + "]");
		}
		msg.append("，当前方式为：");
		msg.append(exception.getMethod());
		RestFailure restFailure = new RestFailure();
		restFailure.setMsg(msg.toString());
		listRestFailure.add(restFailure);
		restResult.setData(listRestFailure);
		return restResult;
	}
	
	/**
	 * 处理请求方法参数中使用了@RequestParam注解的异常信息.
	 * @author liyuci
	 * @date 2022-03-07 16:05:11
	 * @param e
	 * @param request
	 * @return
	 */
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public RestResult<List<RestFailure>> paramErrorHandler(MissingServletRequestParameterException exception) 
	{
		List<RestFailure> listRestFailure = new ArrayList<>();
		RestResult<List<RestFailure>> restResult = RestResult.failure(RestCode.VALIDATEREQUESTARGUMENTFAILURE);
		RestFailure restFailure = new RestFailure();
		restFailure.setKey(exception.getParameterName());
		restFailure.setMsg("不能为空");
		listRestFailure.add(restFailure);
		restResult.setData(listRestFailure);
		return restResult;
	}

	/**
	 * 处理Post方法的@RequestBody注解的实体类属性校验错误.
	 * @author liyuci
	 * @date 2022-03-07 16:05:03
	 * @param e
	 * @return
	 */
	@ExceptionHandler({MethodArgumentNotValidException.class})
	public RestResult<List<RestFailure>> validException(MethodArgumentNotValidException exception)
	{
		List<RestFailure> listRestFailure = new ArrayList<>();
		List<FieldError> errors = exception.getBindingResult().getFieldErrors();
		StringBuilder msg = null;
		RestFailure restFailure = null;
		for(FieldError fieldError : errors)
		{
			restFailure = new RestFailure();
			msg = new StringBuilder();
			msg.append(fieldError.getDefaultMessage());
			if(!msg.toString().contains("不能为空") && !msg.toString().contains("不能为null"))
			{
				msg.append("，当前值为：" + fieldError.getRejectedValue());
			}
			restFailure.setKey(fieldError.getField());
			restFailure.setMsg(msg.toString());
			listRestFailure.add(restFailure);
		}
		RestResult<List<RestFailure>> restResult = RestResult.failure(RestCode.VALIDATEREQUESTARGUMENTFAILURE);
		restResult.setData(listRestFailure);
		return restResult;
	}
	
//	/**
//	 * 全局异常捕捉处理
//	 * @author chenguang </p>
//	 * @date 2019-09-12 16:10:48 </p>
//	 * @param ex
//	 * @return </p>
//	 */
//    @ResponseBody
//    @ExceptionHandler(value = Exception.class)
//    @ResponseStatus(value=HttpStatus.INTERNAL_SERVER_ERROR)
//    public RestResult errorHandler(Exception ex) {
//    	HttpServletRequest request = Util.request.getRequest();
//        Map<String, Object> map = new HashMap<String, Object>();
//        ex.printStackTrace();
//        map.put("异常类型", ex.getClass());
//        map.put("url", request.getRequestURI());
//        RestResult restResult = RestResult.failure(RestCode.INTERFACE_EXCEPTION);
//        restResult.setData(map);
//        return restResult;
//    }
	
}
