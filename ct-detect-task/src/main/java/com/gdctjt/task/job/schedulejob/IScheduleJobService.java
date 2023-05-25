package com.gdctjt.task.job.schedulejob;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.gdctjt.task.core.service.ITaskService;

/**
 * 定时任务iservice.
 * @author yekuncai
 * @date 2019-08-28 15:52:01
 */
public interface IScheduleJobService extends ITaskService<ScheduleJob>
{

	/**
	 * 获取定时任务列表.
	 * @author yekuncai
	 * @date 2019-04-09 15:32:28
	 * @param search
	 * @param pageable
	 * @return
	 */
	Page<ScheduleJob> listJson(String search, Pageable pageable);

	/**
	 * 根据jobId获取定时任务.
	 * @author yekuncai
	 * @date 2019-09-04 11:39:44
	 * @param jobId
	 * @return
	 */
	ScheduleJob findByJobId(Long jobId);

	/**
	 * 保存定时任务.
	 * @author yekuncai
	 * @date 2019-09-07 08:47:17
	 * @param job
	 * @return
	 */
	void saveScheduleJob(ScheduleJob job);
	
	/**
	 * 根据jobId批量删除job.
	 * @author yekuncai
	 * @date 2019-09-07 12:08:06
	 * @param jobIds
	 */
	void bacthRemoveScheduleJob(List<Long> jobIds);
	
	/**
	 * 暂停定时任务.
	 * @author yekuncai
	 * @date 2019-09-10 15:44:03
	 * @param jobId
	 */
	void pause(Long jobId);
	
	/**
	 * 恢复定时任务.
	 * @author yekuncai
	 * @date 2019-09-10 15:44:03
	 * @param jobId
	 */
	void resume(Long jobId);
	
	/**
	 * 保存只执行一次的定时任务.
	 * @author yekuncai
	 * @date 2020-08-19 15:15:09
	 * @param job
	 */
	void saveOnceScheduleJob(ScheduleJob job);
	
	/**
	 * 根据备注获取定时任务.
	 * @author yekuncai
	 * @date 2020-08-19 16:16:55
	 * @param remark
	 * @return
	 */
	ScheduleJob findByRemark(String remark);
}
