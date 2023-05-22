package com.gdctjt.backstage.testdetect.fieldplan;

import com.gdctjt.core.repository.IBaseRepository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * @ClassName: FieldPlanRepository
 * @Description: 外业计划
 * @author durenniu
 * @date 2023-05-17 01:49:45
 */
@Repository
public interface FieldPlanRepository extends IBaseRepository<FieldPlan, String>
{
	/**
	 * @MethodName: findByDeptIdInAndRealEndDateAndISChannel
	 * @Description: 查询：有使用监控的外业、未结束的项目（根据实际结束时间判断）、我有权限看到的项目（根据外业计划的所属机构判断）, 外检项目列表按计划开始时间排序，最早开始的在前面
	 * @author durenniu
	 * @param deptIdList
	 * @param nowDate
	 * @return List<FieldPlan>
	 * @date 2023-05-18 12:02:05
	 */
	@Query(value = "SELECT a.* FROM bs_field_plan a LEFT JOIN bs_field_plan_channel b ON a.id = b.field_plan_id WHERE a.dept_id IN :deptIdList AND a.del_flag = 1 AND b.del_flag = 1 AND b.id IS NOT NULL AND (a.real_end_date <= :nowDate OR a.real_end_date IS NULL) order by plan_start_date desc", nativeQuery = true)
	List<FieldPlan> findByDeptIdInAndRealEndDateAndISChannel(@Param("deptIdList")List<String> deptIdList, @Param("nowDate")String nowDate);
}
