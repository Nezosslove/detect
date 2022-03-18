package com.gdctjt.core.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;

import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.core.enums.RestCode;

import io.swagger.annotations.ApiModelProperty;

/**
 * RestController方法通用的返回类型
 * 
 * @author liyuci
 * @date 2018-02-07 22:22:57
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RestPageResult implements Serializable
{

	private static final long serialVersionUID = -3511012093385758421L;
	/**
	 * 返回编码
	 */
	@JSONField(ordinal = 1)
	private int code;

	/**
	 * 返回消息
	 */
	@JSONField(ordinal = 2)
	private String msg;

	/**
	 * 第几页
	 */
	@JSONField(ordinal = 3)
	private int pageNum;

	/**
	 * 每页显示多少条数据
	 */
	@JSONField(ordinal = 4)
	private int pageSize;

	/**
	 * 总页数
	 */
	@JSONField(ordinal = 5)
	private long pages;

	/**
	 * 总共多少条数据
	 */
	@JSONField(ordinal = 6)
	private long total;

	/**
	 * 数据列表
	 */
	@ApiModelProperty(value = "数据列表")
	private List<Object> list = new ArrayList<>();

	public List<Object> getList()
	{
		return list;
	}

	public void setList(List<Object> list)
	{
		this.list = list;
	}

	/**
	 * 返回数据
	 */
	@JSONField(ordinal = 7, serialzeFeatures = SerializerFeature.WriteMapNullValue)
	private Object data;

	public RestPageResult()
	{
		// feign返回RestPageResult，调用无参构造器，会报错。
		// throw new UnsupportedOperationException();
	}

	public RestPageResult(int code, String msg)
	{
		this.code = code;
		this.msg = msg;
	}

	public RestPageResult(int code, String msg, int pageNum, int pageSize, long pages, long total, Object data)
	{
		this.code = code;
		this.msg = msg;
		this.pageNum = pageNum;
		this.pageSize = pageSize;
		this.pages = pages;
		this.total = total;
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

	public void setData(Object data)
	{
		this.data = data;
	}

	public int getPageNum()
	{
		return pageNum;
	}

	public void setPageNum(int pageNum)
	{
		this.pageNum = pageNum;
	}

	public int getPageSize()
	{
		return pageSize;
	}

	public void setPageSize(int pageSize)
	{
		this.pageSize = pageSize;
	}

	public long getPages()
	{
		return pages;
	}

	public void setPages(long pages)
	{
		this.pages = pages;
	}

	public long getTotal()
	{
		return total;
	}

	public void setTotal(long total)
	{
		this.total = total;
	}

	public static RestPageResult ok(Page<?> page)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("tableList", page.getContent());
		return new RestPageResult(RestCode.OK.getCode(), RestCode.OK.getMessage(), page.getNumber(), page.getSize(),
				page.getTotalPages(), page.getTotalElements(), map);
	}

	public static RestPageResult ok(RestPageResult page)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("tableList", page.getList());
		return new RestPageResult(RestCode.OK.getCode(), RestCode.OK.getMessage(), page.getPageNum(),
				page.getPageSize(), page.getPages(), page.getTotal(), map);
	}

	public static RestPageResult ok(Page<?> page, Map<String, Object> fieldNameAndListDictVoMap)
	{
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("tableList", page.getContent());
		map.putAll(fieldNameAndListDictVoMap);
		return new RestPageResult(RestCode.OK.getCode(), RestCode.OK.getMessage(), page.getNumber(), page.getSize(),
				page.getTotalPages(), page.getTotalElements(), map);
	}

	public static RestPageResult failure()
	{
		return new RestPageResult(RestCode.FAILURE.getCode(), RestCode.FAILURE.getMessage());
	}

	public static RestPageResult customError(String msg)
	{
		return new RestPageResult(RestCode.CUSTOM_ERROR.getCode(), msg);
	}

	public static RestPageResult failure(RestCode errorCode)
	{
		return new RestPageResult(errorCode.getCode(), errorCode.getMessage());
	}

	public static RestPageResult buildPageResult(Page<?> page, List<Object> list)
	{
		RestPageResult pageResult = new RestPageResult();
		pageResult.setPageNum(page.getNumber() + 1);
		pageResult.setPageSize(page.getSize());
		pageResult.setPages(page.getTotalPages());
		pageResult.setTotal(page.getTotalElements());
		pageResult.setList(list);
		return pageResult;
	}

}
