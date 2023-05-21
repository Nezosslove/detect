package com.gdctjt.task.core.util;

import java.lang.reflect.Method;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.quartz.QuartzJobBean;

import com.gdctjt.task.job.schedulejob.ScheduleJob;
import com.gdctjt.task.job.schedulejoblog.ScheduleJobLog;


/**
 * 定时任务.
 * @author yekuncai
 * @date 2019-09-05 14:49:31
 */
public class ScheduleJobBean extends QuartzJobBean
{
	private Logger logger = LoggerFactory.getLogger(getClass());

	@Override
	protected void executeInternal(JobExecutionContext context) throws JobExecutionException
	{
		Object object = context.getMergedJobDataMap().get(ScheduleJob.JOB_PARAM_KEY);
		Long jobId = 1L;
		String beanName = "";
		String params = "";
		try
		{
			jobId = TaskUtil.reflect.getLong(object, "jobId");
			beanName = TaskUtil.reflect.getString(object, "beanName");
			params = TaskUtil.reflect.getString(object, "params");
		}
		catch(Exception e2)
		{
			e2.printStackTrace();
		}
		// 获取spring bean
		// ScheduleJobLogService scheduleJobLogService = (ScheduleJobLogService)
		// SpringContextUtils.getBean("scheduleJobLogService");

		// 数据库保存执行记录
		ScheduleJobLog log = new ScheduleJobLog();
		log.setJobId(jobId);
		log.setBeanName(beanName);
		log.setParams(params);
		log.setCreateTime(new Date());

		// 任务开始时间
		long startTime = System.currentTimeMillis();

		try
		{
			// 执行任务
			logger.debug("任务准备执行，任务ID：" + jobId);

			Object target = SpringContextUtils.getBean(beanName);
			Method method = target.getClass().getDeclaredMethod("run", String.class);
			method.invoke(target, params);

			// 任务执行总时长
			long times = System.currentTimeMillis() - startTime;
			log.setTimes((int)times);
			// 任务状态 0：成功 1：失败
			log.setStatus(0);

			logger.debug("任务执行完毕，任务ID：" + jobId + "  总共耗时：" + times + "毫秒");
		}
		catch(Exception e)
		{
			logger.error("任务执行失败，任务ID：" + jobId, e);

			// 任务执行总时长
			long times = System.currentTimeMillis() - startTime;
			log.setTimes((int)times);

			// 任务状态 0：成功 1：失败
			log.setStatus(1);
			log.setError(StringUtils.substring(e.toString(), 0, 2000));
		}
		finally
		{
			// scheduleJobLogService.save(log);
		}
	}
}
