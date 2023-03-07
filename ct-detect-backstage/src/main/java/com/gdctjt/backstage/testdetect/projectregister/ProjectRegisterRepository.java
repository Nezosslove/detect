package com.gdctjt.backstage.testdetect.projectregister;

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
public interface ProjectRegisterRepository extends IBaseRepository<ProjectRegister, String>
{

	/**
	 * 获取列表
	 * @author zhangke
	 * @param ids ids
	 * @date 2022/5/25 10:16
	 * @return List<TaskRegister>
	 */
	@Query(value = "select * from bs_project_register where id in :ids", nativeQuery = true)
	List<ProjectRegister> findByIds(@Param("ids") List<String> ids);

	/**
	 * 模糊搜索委托单位
	 * @author houxiaohui
	 * @date 2022/6/10 9:08
	 * @param trustDept	委托单位
	 * @param delFlag	删除标识
	 * @return java.util.List<java.lang.String>
	 */
	@Query(value = "SELECT DISTINCT trust_dept FROM bs_project_register WHERE trust_dept LIKE :trustDept AND del_flag = :delFlag ", nativeQuery = true)
	List<String> searchTrustDept(@Param("trustDept")String trustDept, @Param("delFlag")String delFlag);

	/**
	 * 删除指定项目登记数据
	 * @author houxiaohui
	 * @date 2022/6/10 12:08
	 * @param idList	项目登记id列表
	 * @return void
	 */
	void removeByIdIn(List<String> idList);

	@Query(value = "select projectName from ProjectRegister where id = ?1")
    String getNameById(String id);

	/**
	 * 根据项目id和任务名称查询任务列表
	 * @author yeguanhong
	 * @date 2022-08-30 12:02:10
	 * @param yearStart 年开始
	 * @param yearEnd 年结束
	 * @param delFlag 删除标识
	 * @return List<TaskRegister>
	 */
	@Query(value = "select * from bs_project_register where trust_date >= ?1 and trust_date <= ?2 and del_flag=?3 ", nativeQuery = true)
	List<ProjectRegister> findByTaskDateStartAndDelFlag(String yearStart, String yearEnd, String delFlag);
}
