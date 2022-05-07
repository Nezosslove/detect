package com.gdctjt.backstage.testdetect.testcheck;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Date;
import java.util.List;

/**
 * app试验检测实体
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface ITestCheckService extends IBackService<TestCheck>
{

	/**
	 * 列表
	 * @author zhangke
	 * @date 2022/4/1 14:35
	 * @param search 模糊查询
	 * @param recordCode 记录编号
	 * @param status 状态
	 * @param tableName 表名称
	 * @param userNames 用户名
	 * @param recordDateStart 记录日期起
	 * @param recordDateEnd 记录日期止
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<TestCheck> listJson(String search, String recordCode, String status, String tableName, String userNames,
							 Date recordDateStart, Date recordDateEnd, Pageable pageable);

	/**
	 * 获取列表
	 * @author zhangke
	 * @date 2022/4/7 11:19
	 * @param userId 检测人id
	 * @return List<RecordReview>
	 */
	List<TestCheck> findByUserIdsLike(String userId);
}
