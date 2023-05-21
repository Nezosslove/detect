package com.gdctjt.task.job.schedulejob;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSONObject;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import com.gdctjt.task.core.common.TaskConstant;
import com.gdctjt.task.core.controller.TaskController;
import com.gdctjt.task.core.util.TaskUtil;

import io.swagger.annotations.ApiOperation;

/**
 * 定时任务controller.
 * @author yekuncai
 * @date 2019-08-28 15:47:38
 */
@Controller
@RequestMapping("/sys/job/schedulejob")
public class ScheduleJobController extends TaskController<ScheduleJob>
{
	@Autowired
	private IScheduleJobService jobService;

	@PostMapping(value = "listJson")
	@ResponseBody
	@ApiOperation(value = "定时任务列表")
	public RestPageResult listJson(String search, GridPageInfo gridPageInfo)
	{
		Page<ScheduleJob> page = this.jobService.listJson(search, buildPageRequest(gridPageInfo));
		for(ScheduleJob job : page.getContent())
		{
			// 任务正常
			if(TaskConstant.ScheduleStatus.NORMAL.getValue() == job.getStatus())
			{
				job.getShowTableBtns().add("pause");
			}
			// 任务暂停
			else
			{
				job.getShowTableBtns().add("resume");
			}
			job.getShowTableBtns().add("edit");
			job.getShowTableBtns().add("show");
		}
		return toList(page);
	}

	@SuppressWarnings("rawtypes")
	@PostMapping("add")
	@ResponseBody
	@ApiOperation(value = "新增定时任务")
	public RestResult add(ScheduleJob job) throws Exception
	{
		job.setCreateTime(new Date());
		return toOp(job);
	}

	@SuppressWarnings("rawtypes")
	@PostMapping("save")
	@ResponseBody
	@ApiOperation(value = "保存定时任务")
	public RestResult save(ScheduleJob job)
	{
		job.setCreateTime(new Date());
		job.setStatus(TaskConstant.ScheduleStatus.NORMAL.getValue());
		this.jobService.saveScheduleJob(job);
		return RestResult.success();
	}

	@SuppressWarnings("rawtypes")
	@PostMapping("edit")
	@ResponseBody
	@ApiOperation(value = "编辑定时任务")
	public RestResult edit(ScheduleJob job)
	{
		if(TaskUtil.blank.isNotBlank(job.getJobId()))
		{
			job = this.jobService.findByJobId(job.getJobId());
		}
		return toOp(job);
	}

	@SuppressWarnings("rawtypes")
	@PostMapping("show")
	@ResponseBody
	@ApiOperation(value = "查看定时任务")
	public RestResult show(ScheduleJob job)
	{
		if(TaskUtil.blank.isNotBlank(job.getJobId()))
		{
			job = this.jobService.findByJobId(job.getJobId());
		}
		return toOp(job);
	}

	@SuppressWarnings("rawtypes")
	@PostMapping("remove")
	@ResponseBody
	@ApiOperation(value = "删除定时任务")
	public RestResult removeList(String ids)
	{
		List<String> listId = this.getListId(ids);
		List<Long> jobIds = new ArrayList<>();
		for(String id : listId)
		{
			jobIds.add(Long.valueOf(id));
		}
		this.jobService.bacthRemoveScheduleJob(jobIds);
		return RestResult.success();
	}
	
	@SuppressWarnings("rawtypes")
	@PostMapping("pause")
	@ResponseBody
	@ApiOperation(value = "暂停定时任务")
	public RestResult pauseJob(String jobId)
	{
		this.jobService.pause(Long.valueOf(jobId));
		return RestResult.success();
	}
	
	@SuppressWarnings("rawtypes")
	@PostMapping("resume")
	@ResponseBody
	@ApiOperation(value = "重启定时任务")
	public RestResult resume(String jobId)
	{
		this.jobService.resume(Long.valueOf(jobId));
		return RestResult.success();
	}
	
	@SuppressWarnings({ "rawtypes" })
	@PostMapping("removeByRemark")
	@ResponseBody
	@ApiOperation(value = "删除定时任务")
	public RestResult removeScheduleJob(String remark)
	{
		ScheduleJob job = this.jobService.findByRemark(remark);
		if(Util.blank.isNotBlank(job))
		{
			List<Long> jobIds = new ArrayList<>();
			jobIds.add(Long.valueOf(job.getJobId()));
			this.jobService.bacthRemoveScheduleJob(jobIds);
		}
		return RestResult.success();
	}

	@SuppressWarnings({ "rawtypes" })
	@GetMapping("customTask")
	@ResponseBody
	@ApiOperation(value = "自定义定时任务")
	public RestResult customTask(String jobString)
	{
		ScheduleJob jobVO = JSONObject.parseObject(jobString, ScheduleJob.class);
		ScheduleJob job = this.jobService.findByRemark(jobVO.getRemark());
		if(Util.blank.isNotBlank(job))
		{
			List<Long> jobIds = new ArrayList<>();
			jobIds.add(Long.valueOf(job.getJobId()));
			this.jobService.bacthRemoveScheduleJob(jobIds);
		}
		// 需要设置提醒的定时任务
		
		jobVO.setCreateTime(new Date());
		jobVO.setStatus(TaskConstant.ScheduleStatus.NORMAL.getValue());
		this.jobService.saveOnceScheduleJob(jobVO);
		
		return RestResult.success();
	}
}
