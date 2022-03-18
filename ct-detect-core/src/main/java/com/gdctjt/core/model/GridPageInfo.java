package com.gdctjt.core.model;

import java.io.Serializable;

/**
 * 前端表格分页及查询数据信息.
 * @author liyuci
 * @date 2018-04-27 14:34:42
 */
@SuppressWarnings("serial")
public class GridPageInfo implements Serializable{

	/**
	 * 第几页.
	 */
    private int pageNum;

	/**
	 * 每页显示多少条数据.
	 */
    private int pageSize;

    /**
     * 需要排序的字段名称.
     */
    private String sort;

    /**
     * 排序的方向.
     */
    private String direction;

	public int getPageNum() {
		return pageNum;
	}

	public void setPageNum(int pageNum) {
		this.pageNum = pageNum;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}

	public String getSort() {
		return sort;
	}

	public void setSort(String sort) {
		this.sort = sort;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

}
