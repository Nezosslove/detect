package com.gdctjt.task.job.schedulejob;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 定时任务repository.
 * @author yekuncai
 * @date 2019-08-28 15:52:57
 */
@Repository
public interface ScheduleJobRepository extends IBaseRepository<ScheduleJob, String>
{

	/**
	 * 根据jobId获取定时任务.
	 * @author yekuncai
	 * @date 2019-09-04 11:36:32
	 * @param jobId
	 * @return
	 */
	ScheduleJob findByJobId(Long jobId);
	
	@Modifying(clearAutomatically= true)
    @Transactional
    @Query("delete from ScheduleJob t where t.jobId in :jobIds")
	void bacthDelete(@Param("jobIds") List<Long> jobIds);
    
	/**
	 * 根据备注获取定时任务.
	 * @author yekuncai
	 * @date 2020-08-19 16:17:41
	 * @param remark
	 * @return
	 */
	ScheduleJob findByRemark(String remark);
	
	/**
	 * 获取最新的一条记录.
	 * @author yekuncai
	 * @date 2020-08-19 18:03:03
	 * @return
	 */
	@Query(value="select t.* from schedule_job t order By t.job_id desc limit 0,1", nativeQuery = true)
	ScheduleJob findLatestJob();
}
