package com.gdctjt.backstage.testdetect.recordreview;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
public interface IRecordReviewService extends IBackService<RecordReview>
{

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param search 模糊查询
	 * @param taskRegisterId 任务登记id
	 * @param recordCode 记录编号
	 * @param status 状态
	 * @param tableName 表名称
	 * @param userNames 用户名
	 * @param recordDateStart 记录日期起
	 * @param recordDateEnd 记录日期止
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<RecordReview> listJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
								String recordDateStart, String recordDateEnd, Pageable pageable);

	/**
	 * 列表
	 * @author houxiaohui
	 * @date 2022/6/13 16:44
	 * @param taskRegisterId	任务登记id
	 * @param status	状态
	 * @param userId	用户Id
	 * @param recordDateStart	记录日期起
	 * @param recordDateEnd	记录日期止
	 * @param pageable	分页
	 * @return org.springframework.data.domain.Page<com.gdctjt.backstage.testdetect.recordreview.RecordReview>
	 */
	Page<RecordReview> getListJson(String search, String taskRegisterId, String recordCode, String status, String tableName, String userNames,
								   String recordDateStart, String recordDateEnd, String userId, Pageable pageable);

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
	 * 获取记录表配置树
	 * @author houxiaohui
	 * @date 2022/6/8 9:48
	 * @param createUserId 创建人Id
	 * @param isIncludeCommonly 是否包含常用表数据
	 * @return java.util.List<com.gdctjt.core.model.ZtreeEntity>
	 */
	List<ZtreeEntity> getTree(String createUserId, String isIncludeCommonly);
	/**
	 * 获取记录表配置树
	 * @author leiyunhong
	 * @date 2022-08-29 15:43:06
	 * @param createUserId 创建人Id
	 * @param isIncludeCommonly 是否包含常用表数据
	 * @param isOffline 记录表是否离线
	 */
	List<ZtreeEntity> getTree(String createUserId, String isIncludeCommonly, String isOffline);

	/**
	 * 更新试验检测状态
	 * @author houxiaohui
	 * @date 2022/6/13 14:14
	 * @param id	id
	 * @param status 状态
	 * @return void
	 */
	void updateRecordReviewStatus(String id, String status);

	/**
	 * 根据任务IdList删除数据
	 * @author houxiaohui
	 * @date 2022/6/20 11:49
	 * @param taskRegisterIdList	任务IdList
	 * @return void
	 */
	void removeByTaskRegisterIdIn(List<String> taskRegisterIdList);

	/**
	 * 根据任务Id获取列表
	 * @author linjianhui
	 * @date 2022/6/21 09:29
	 * @param taskRegisterId	任务Id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByTaskRegisterId(String taskRegisterId);

	/**
	 * 根据任务Id获取列表
	 * @author linjianhui
	 * @date 2022/6/21 09:29
	 * @param taskRegisterIdList	任务Id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByTaskRegisterIdIn(List<String> taskRegisterIdList);

	/**
	 * 根据任务Id获取列表
	 * @author qianxinghui
	 * @date 2022/7/12 09:29
	 * @param taskRegisterId	任务Id
	 * @return List<RecordReview>
	 */
	List<RecordReview> findByTaskRegisterIdOrderByRecordCode(String taskRegisterId);

	/**
	 * 列表
	 * @author qianxinghui
	 * @date 2022/6/30 14:35
	 * @param instrumentCode 主要仪器
	 * @param userNames 检测
	 * @param record 记录
	 * @param review 复核
	 * @param recordDateStart 记录日期起
	 * @param recordDateEnd 记录日期止
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<RecordReview> listJsonTable(String instrumentCode, String userNames, String record, String review,
									 String recordDateStart, String recordDateEnd, Pageable pageable);

	/**
	 * 更新试验检测仪器编号
	 * @author houxiaohui
	 * @date 2022/6/30 14:39
	 * @param id	id
	 * @param instrumentCode	仪器编号
	 * @return void
	 */
	void updateInstrumentCode(String id, String instrumentCode);

	/**
	 * 更新项目名称
	 * @author yeguanhong
	 * @date 2023-03-24 10:49:28
	 * @param projectId projectId
	 * @param projectName 项目名称
	 */
	void updateProjectName(String projectId, String projectName);

	/**
	 * 更新任务名称
	 * @author yeguanhong
	 * @date 2023-03-24 10:49:28
	 * @param taskRegisterId taskRegisterId
	 * @param taskRegisterName 更新任务名称
	 */
	void updateTaskRegisterName(String taskRegisterId, String taskRegisterName);

	/**
	 * 是否存在任务登记Id列表对应的试验检测
	 * @author houxiaohui
	 * @date 2022/8/16 14:07
	 * @param taskRegisterIdList
	 * @return boolean
	 */
	boolean isExistRecordReview(List<String> taskRegisterIdList);

	/**
	 * 批量保存
	 * @author leiyunhong
	 * @date 2022-08-29 16:46:00
	 * @param recordReviewList
	 */
	List<RecordReview> saveAll(List<RecordReview> recordReviewList);

	/**
	 * 根据项目id删除
	 * @author liuxuxin
	 * @date 2023-02-15 14:39:26
	 * @param projectIds 项目id
	 */
	void deleteByProjectRegisterIds(List<String> projectIds);
	
	/** 
	  * 导入excel表格数据.
	 * 只有指定的表可以进行导入数据。点击其他表的【导入数据】时，提示：该表不支持导入。
	 * 可以导入数据的表有：
	 * JGLP05017 JGLP02005b JGLP02007c桥梁技术状况试验检测记录表
	 * 隧道技术状况试验检测记录表
	 * 涵洞技术状况试验检测记录表
	  * @author: yekuncai
	  * @date: 2023/2/20 11:43
	  * @param recordReviewId
	  * @param multipartFile
	  * @return:
	  */
	ImportResultVo importExcel(String recordReviewId, MultipartFile multipartFile);

	/**
	  * 批量删除检测记录
	  * @author: yekuncai
	  * @date: 2023/2/22 16:14
	  * @param ids
	  * @return:
	  */
	void removeRecordReview(String ids);

}
