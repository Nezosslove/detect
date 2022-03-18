package com.gdctjt.core.model;

import java.util.Map;

import lombok.Data;

/**
 * 消息推送实体类
 * @author chenguang </p>
 * @date 2021年1月14日下午2:42:10</p>
 */
@Data
public class MessageEntity {

	private String uniqueId; // 唯一标识

	private String type; // 消息类型

	private String module; // 消息来源模块编码

	private String system; // 消息来源系统编码

	private Object message; // 消息体

	private Map<String, Object> otherMessage; // 其余附加消息

}
