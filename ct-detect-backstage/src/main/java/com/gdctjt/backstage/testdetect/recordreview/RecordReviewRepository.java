package com.gdctjt.backstage.testdetect.recordreview;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface RecordReviewRepository extends IBaseRepository<RecordReview, String>
{
	/**
	 * 获取列表
	 * @author zhangke
	 * @date 2022/4/7 11:19
	 * @param userId 检测人id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByUserIdsLike(String userId);

	/**
	 * 获取列表
	 * @author zhangke
	 * @date 2022/4/7 11:19
	 * @param userId 检测人id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByReviewUserId(String userId);

	/**
	 * 获取列表
	 * @author zhangke
	 * @date 2022/4/7 11:19
	 * @param userId 检测人id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByRecordUserId(String userId);

	/**
	 * 获取创建人试验检测数剧更新时间降序
	 * @author houxiaohui
	 * @date 2022/6/10 15:28
	 * @param createUserId
	 * @return java.util.List<com.gdctjt.backstage.testdetect.recordreview.RecordReview>
	 */
	List<RecordReview> findByCreateUserIdOrderByUpdateDateDesc(String createUserId);

	/**
	 * 设置试验检测的状态
	 * @author houxiaohui
	 * @date 2022/6/13 14:11
	 * @param id	id
	 * @param status 状态
	 * @return void
	 */
	@Modifying
	@Query(value = "UPDATE bs_record_review SET `status` = :status WHERE id = :id AND del_flag = :delFlag ", nativeQuery = true)
	void updateStatusById(@Param("id") String id, @Param("status") String status, @Param("delFlag") String delFlag);

	/**
	 * 根据任务IdList删除数据
	 * @author houxiaohui
	 * @date 2022/6/20 11:47
	 * @param taskRegisterIdList	任务IdList
	 * @return void
	 */
	void removeByTaskRegisterIdIn(List<String> taskRegisterIdList);

	/**
	 * 根据任务Id获取数据
	 * @author linjianhui
	 * @date 2022/6/21 09:29
	 * @param taskRegisterId	任务Id
	 */
	List<RecordReview> findByTaskRegisterId(String taskRegisterId);

	/**
	 * 根据任务Id和状态，记录编号进行排序获取数据
	 * @author qianxinghui
	 * @date 2022/6/21 09:29
	 * @param taskRegisterId	任务Id
	 */
	@Query(value = "SELECT * FROM bs_record_review WHERE task_register_id = :taskRegisterId and status != :status and del_flag = :delFlag  ORDER BY record_code ", nativeQuery = true)
	List<RecordReview> findByTaskRegisterIdAndStatusOrderByRecordCode(@Param("taskRegisterId") String taskRegisterId,@Param("status") String status,@Param("delFlag") String delFlag);

	/**
	 * 更新试验检测仪器编号
	 * @author houxiaohui
	 * @date 2022/6/30 14:38
	 * @param id	id
	 * @param instrumentCode	仪器编号
	 * @return void
	 */
	@Query(value = "UPDATE bs_record_review SET instrument_code = :instrumentCode WHERE id = :id AND del_flag = '1'", nativeQuery = true)
	@Modifying
	void updateInstrumentCode(@Param("id") String id, @Param("instrumentCode") String instrumentCode);

	/**
	 * 跟新试验检测项目名称
	 * @author yeguanhong
	 * @date 2023-03-24 10:47:38
	 * @param projectId projectId
	 * @param projectName 项目名称
	 */
	@Query(value = "UPDATE bs_record_review SET project_name = :projectName WHERE project_id = :projectId AND del_flag = '1'", nativeQuery = true)
	@Modifying
	void updateProjectName(@Param("projectId") String projectId, @Param("projectName") String projectName);

	/**
	 * 跟新试验检测任务名称
	 * @author yeguanhong
	 * @date 2023-03-24 10:47:38
	 * @param taskRegisterId taskRegisterId
	 * @param taskRegisterName 任务名称
	 */
	@Query(value = "UPDATE bs_record_review SET task_register_name = :taskRegisterName WHERE task_register_id = :taskRegisterId AND del_flag = '1'", nativeQuery = true)
	@Modifying
	void updateTaskRegisterName(@Param("taskRegisterId") String taskRegisterId, @Param("taskRegisterName") String taskRegisterName);

	/**
	 * 查找任务登记Id列表对应的试验检测
	 * @author houxiaohui
	 * @date 2022/8/16 14:09
	 * @param taskRegisterIdList	任务登记Id列表
	 * @return java.util.List<com.gdctjt.backstage.testdetect.recordreview.RecordReview>
	 */
	List<RecordReview> findByTaskRegisterIdIn(List<String> taskRegisterIdList);

	@Modifying
	@Query(value = "update RecordReview set delFlag = 0 where projectId in (?1)")
	void deleteByProjectRegisterIds(List<String> projectIds);
}
