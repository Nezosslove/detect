package com.gdctjt.core.model;

import java.io.Serializable;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.core.enums.RestCode;

/**
 * RestController方法通用的返回类型
 * 
 * @author liyuci
 * @date 2018-02-07 21:00:25
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestResult<T> implements Serializable
{

	private static final long serialVersionUID = 1L;
	/**
	 * 返回编码.
	 */
	@JSONField(ordinal = 1)
	private int code;

	/**
	 * 返回消息.
	 */
	@JSONField(ordinal = 2)
	private String msg;

	/**
	 * 返回数据.
	 */
	@JSONField(ordinal = 3, serialzeFeatures = SerializerFeature.WriteMapNullValue)
	private T data;

	public RestResult()
	{
		// throw new UnsupportedOperationException();
	}

	public RestResult(int code, String msg)
	{
		this.code = code;
		this.msg = msg;
	}

	public RestResult(int code, String msg, T data)
	{
		this.code = code;
		this.msg = msg;
		this.data = data;
	}

	public int getCode()
	{
		return code;
	}

	public void setCode(int code)
	{
		this.code = code;
	}

	public String getMsg()
	{
		return msg;
	}

	public void setMsg(String msg)
	{
		this.msg = msg;
	}

	public Object getData()
	{
		return data;
	}

	public void setData(T data)
	{
		this.data = data;
	}

	public static <T> RestResult<T> ok()
	{
		return new RestResult<T>(RestCode.OK.getCode(), RestCode.OK.getMessage());
	}

	public static <T> RestResult<T> failure()
	{
		return new RestResult<T>(RestCode.FAILURE.getCode(), RestCode.FAILURE.getMessage());
	}

	public static <T> RestResult<T> failure(String msg)
	{
		return new RestResult<T>(RestCode.FAILURE.getCode(), msg);
	}

	public static <T>RestResult<T> ok(RestCode errorCode)
	{
		return new RestResult<T>(errorCode.getCode(), errorCode.getMessage());
	}

	public static <T> RestResult<T> ok(RestCode errorCode, T data)
	{
		return new RestResult<T>(errorCode.getCode(), errorCode.getMessage(), data);
	}

	public static <T> RestResult<T> ok(T data)
	{
		return new RestResult<T>(RestCode.OK.getCode(), RestCode.OK.getMessage(), data);
	}

	public static <T> RestResult<T> failure(RestCode errorCode)
	{
		return new RestResult<T>(errorCode.getCode(), errorCode.getMessage());
	}

	/**
	 * 自定义成功提示
	 * 
	 * @author durenniu
	 * @date 2020-08-09 14:17:55
	 * @return
	 */
	public static <T> RestResult<T> customSuccess(String msg)
	{
		return new RestResult<T>(RestCode.SUCCESS.getCode(), msg);
	}

	/**
	 * 自定义错误提示.
	 * 
	 * @author liyuci
	 * @date 2019-07-29 08:52:49
	 * @param msg
	 * @return
	 */
	public static <T> RestResult<T> customError(String msg)
	{
		return new RestResult<T>(RestCode.CUSTOM_ERROR.getCode(), msg);
	}

	/**
	 * 根据删除树节点的状态返回相应的提示信息.
	 * 
	 * @author liyuci
	 * @date 2018-05-14 10:00:02
	 * @param removeFlag
	 * @return
	 */
	public static <T>RestResult<T> removeTreeNode(boolean removeFlag)
	{
		int code = RestCode.OK.getCode();
		String msg = "";
		if (removeFlag == false)
		{
			code = RestCode.TREE_REMOVE_FAILURE.getCode();
			msg = RestCode.TREE_REMOVE_FAILURE.getMessage();
		}
		return new RestResult<T>(code, msg);
	}

	public static <T> RestResult<T> moveTreeNode(boolean moveFlag)
	{
		int code = RestCode.OK.getCode();
		String msg = "";
		if (moveFlag == false)
		{
			code = RestCode.TREE_MOVE_FAILURE.getCode();
			msg = RestCode.TREE_MOVE_FAILURE.getMessage();
		}
		return new RestResult<T>(code, msg);
	}

	public static <T> RestResult<T> success()
	{
		return new RestResult<T>(RestCode.SUCCESS.getCode(), RestCode.SUCCESS.getMessage());
	}

	public static <T> RestResult<T> success(T data)
	{
		return new RestResult<T>(RestCode.SUCCESS.getCode(), RestCode.SUCCESS.getMessage(), data);
	}

	@Override
	public String toString()
	{
		return "RestResult(code=" + this.code + ", msg=" + this.msg + ", data=" + JSON.toJSONString(this.data) + ")";
	}

}
