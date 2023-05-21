package com.gdctjt.task.job.schedulejob;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.annotation.Dict;

import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 调度任务.
 * @author yekuncai
 * @date 2019-09-05 14:48:18
 */
@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "schedule_job")
@EqualsAndHashCode(callSuper = false)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
public class ScheduleJob implements Serializable
{
	/**
	 * 任务调度参数key
	 */
	public static final String JOB_PARAM_KEY = "JOB_PARAM_KEY";

	/**
	 * 任务id
	 */
	@Id
	private Long jobId;

	/**
	 * spring bean名称
	 */
	@Dict("taskBeanName")
	private String beanName;

	/**
	 * 参数
	 */
	private String params;

	/**
	 * cron表达式
	 */
	private String cronExpression;

	/**
	 * 任务状态
	 */
	@Dict("scheduleJobStatus")
	private Integer status;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format = "yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 备注
	 */
	private String remark;

	/**
	 * 自定义按钮.
	 */
	@Transient
	private List<String> showTableBtns = new ArrayList<String>();
}
