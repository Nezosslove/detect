package com.gdctjt.backstage.testdetect.fieldplan.deptfield;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * @ClassName: FieldPlanDeptRepository
 * @Description: 外业计划机构关联表
 * @author durenniu
 * @date 2023-05-17 11:58:37
 */
@Repository
public interface FieldPlanDeptRepository extends IBaseRepository<FieldPlanDept, String>
{
	/**
	 * @MethodName: findByChannelIdAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param channelId
	 * @param delFlag
	 * @return List<FieldPlanDept>
	 * @date 2023-05-17 02:29:22
	 */
	List<FieldPlanDept> findByFieldPlanIdAndDelFlag(String fieldPlanId, String delFlag);
	
	
	List<FieldPlanDept> findByFieldPlanIdInAndDelFlag(List<String> fieldPlanIdList, String delFlag);
	
	/*
	 * 查询
	 */
	@Query(value = "select t.deptId from FieldPlanDept t where t.fieldPlanId =:fieldPlanId and t.delFlag =:delFlag")
	List<String> findDeptIdListByFieldPlanId(@Param("fieldPlanId")String fieldPlanId, @Param("delFlag")String delFlag);
	
	
	@Query(value = "select t.fieldPlanId from FieldPlanDept t where t.deptId IN :deptIdList and t.delFlag =:delFlag")
	List<String> findFieldPlanIdListByDeptIdIn(@Param("deptIdList")List<String> deptIdList, @Param("delFlag")String delFlag);
	
	/**
	 * @MethodName: removeByFieldPlanId
	 * @Description: TODO
	 * @author durenniu
	 * @param fieldPlanIdList void
	 * @date 2023-05-17 02:50:18
	 */
	@Query(value = "update FieldPlanDept t set t.delFlag = '0' where t.fieldPlanId IN :fieldPlanIdList")
	void removeByFieldPlanId(@Param("fieldPlanIdList") List<String> fieldPlanIdList);
}
