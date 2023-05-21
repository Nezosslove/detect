package com.gdctjt.task.job.schedulejoblog;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * 调度任务日志.
 * @author yekuncai
 * @date 2019-09-05 14:50:01
 */
@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "schedule_job_log")
@EqualsAndHashCode(callSuper = false)
public class ScheduleJobLog implements Serializable
{
	/**
	 * 日志id
	 */
	@Id
	private Long logId;

	/**
	 * 任务id
	 */
	private Long jobId;

	/**
	 * spring bean名称
	 */
	private String beanName;

	/**
	 * 参数
	 */
	private String params;

	/**
	 * 任务状态    0：成功    1：失败
	 */
	private Integer status;

	/**
	 * 失败信息
	 */
	private String error;

	/**
	 * 耗时(单位：毫秒)
	 */
	private Integer times;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	private Date createTime;

}
