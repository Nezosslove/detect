package com.gdctjt.report.testdetect.businesstable.taskregister;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author zhangke
 * @date 2022/4/1 14:26
 */
@Repository
public interface TaskRegisterRepository extends IBaseRepository<TaskRegister, String>
{

	/**
	 * 获取列表
	 * @author zhangke
	 * @param ids ids
	 * @date 2022/5/25 10:16
	 * @return List<TaskRegister>
	 */
	@Query(value = "select * from bs_task_register where id in :ids", nativeQuery = true)
	List<TaskRegister> findByIds(@Param("ids") List<String> ids);

	/**
	 * 模糊搜索委托单位
	 * @author houxiaohui
	 * @date 2022/6/10 9:08
	 * @param trustDept	委托单位
	 * @param delFlag	删除标识
	 * @return java.util.List<java.lang.String>
	 */
	@Query(value = "SELECT DISTINCT trust_dept FROM bs_task_register WHERE trust_dept LIKE :trustDept AND del_flag = :delFlag ", nativeQuery = true)
	List<String> searchTrustDept(@Param("trustDept") String trustDept, @Param("delFlag") String delFlag);

	/**
	 * 删除指定任务登记数据
	 * @author houxiaohui
	 * @date 2022/6/10 12:08
	 * @param idList	任务登记id列表
	 * @return void
	 */
	void removeByIdIn(List<String> idList);
}
