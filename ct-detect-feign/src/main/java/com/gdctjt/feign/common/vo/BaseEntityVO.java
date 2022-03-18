package com.gdctjt.feign.common.vo;

import java.io.Serializable;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * VO基类.
 * @author liyuci
 * @date 2018-03-24 13:32:49
 */
@Data
@EqualsAndHashCode(callSuper = false)
@SuppressWarnings("serial")
public class BaseEntityVO implements Serializable
{
	public String id;
	public String name;
	//不需要传delFlag标识防止网关传输删除标识调用服务提供者直接修改其状态，删除只能通过删除操作进行

}
