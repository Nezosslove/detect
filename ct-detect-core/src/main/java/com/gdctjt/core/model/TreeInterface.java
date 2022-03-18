package com.gdctjt.core.model;

import java.util.List;

public interface TreeInterface {
	/**
     * -父id
     * @return
     */
    Object getParentId();

    /**
     *- 获取id
     * @return
     */
    Object getId();

    /**
     * -子节点赋值
     * @param children
     */
    @SuppressWarnings("rawtypes")
	void setChildNode(List children);
}
