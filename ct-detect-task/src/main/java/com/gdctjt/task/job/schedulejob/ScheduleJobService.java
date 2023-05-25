package com.gdctjt.task.job.schedulejob;

import java.util.List;

import javax.transaction.Transactional;

import org.quartz.Scheduler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.task.core.common.TaskConstant;
import com.gdctjt.task.core.util.ScheduleUtils;
import com.gdctjt.task.core.util.TaskUtil;

/**
 * 定时任务service.
 * @author yekuncai
 * @date 2019-08-28 15:58:46
 */
@Service
@Transactional
public class ScheduleJobService extends BaseService<ScheduleJob> implements IScheduleJobService
{

	@Autowired
	private ScheduleJobRepository jobRepository;
	@Autowired
	private Scheduler scheduler;

	@Override
	public Page<ScheduleJob> listJson(String search, Pageable pageable)
	{
		return this.fuzzySearch(search, pageable, "", "", "");
	}

	@Override
	public ScheduleJob findByJobId(Long jobId)
	{
		return this.jobRepository.findByJobId(jobId);
	}

	@Override
	public void saveScheduleJob(ScheduleJob job)
	{
		// 创建定时任务
		Long jobId = job.getJobId();
		// 创建定时任务
		if(TaskUtil.blank.isBlank(jobId))
		{
			ScheduleJob latest = this.jobRepository.findLatestJob();
			if(Util.blank.isNotBlank(latest))
			{
				job.setJobId(latest.getJobId() + 1);
			}
			else
			{
				job.setJobId(1L);
			}
			job = this.jobRepository.saveAndFlush(job);
			ScheduleUtils.createScheduleJob(scheduler, job);
		}
		else
		{
			job = this.jobRepository.saveAndFlush(job);
			ScheduleUtils.updateScheduleJob(scheduler, job);
		}
	}

	@Override
	public void bacthRemoveScheduleJob(List<Long> jobIds)
	{
		// 删除定时任务
		for(Long jobId : jobIds)
		{
			ScheduleUtils.deleteScheduleJob(scheduler, jobId);
		}
		// 删除任务记录
		this.jobRepository.bacthDelete(jobIds);
	}

	@Override
	public void pause(Long jobId)
	{
		ScheduleJob job = this.jobRepository.findByJobId(jobId);
		ScheduleUtils.pauseJob(scheduler, jobId);
		job.setStatus(TaskConstant.ScheduleStatus.PAUSE.getValue());
		this.jobRepository.saveAndFlush(job);
	}

	@Override
	public void resume(Long jobId)
	{
		ScheduleJob job = this.jobRepository.findByJobId(jobId);
		ScheduleUtils.resumeJob(scheduler, jobId);
		job.setStatus(TaskConstant.ScheduleStatus.NORMAL.getValue());
		this.jobRepository.saveAndFlush(job);
	}

	@Override
	public void saveOnceScheduleJob(ScheduleJob job)
	{
		// 创建定时任务
		Long jobId = job.getJobId();
		// 创建定时任务
		if(TaskUtil.blank.isBlank(jobId))
		{
			ScheduleJob latest = this.jobRepository.findLatestJob();
			if(Util.blank.isNotBlank(latest))
			{
				job.setJobId(latest.getJobId() + 1);
			}
			else
			{
				job.setJobId(1L);
			}
			job = this.jobRepository.saveAndFlush(job);
			ScheduleUtils.createOnceScheduleJob(scheduler, job);
		}
	}

	@Override
	public ScheduleJob findByRemark(String remark)
	{
		return this.jobRepository.findByRemark(remark);
	}

}
