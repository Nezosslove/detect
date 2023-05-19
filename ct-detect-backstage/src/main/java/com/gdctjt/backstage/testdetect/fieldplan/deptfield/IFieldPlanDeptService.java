package com.gdctjt.backstage.testdetect.fieldplan.deptfield;

import java.util.List;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @ClassName: IFieldPlanDeptService
 * @Description: 外业计划机构关联表
 * @author durenniu
 * @date 2023-05-17 11:58:51
 */
public interface IFieldPlanDeptService extends IBackService<FieldPlanDept>
{

	/**
	 * @MethodName: save
	 * @Description: TODO
	 * @author durenniu
	 * @param id
	 * @param channelIdList void
	 * @date 2023-05-17 02:27:58
	 */
	void save(String id, List<String> deptIdList);

	/**
	 * @MethodName: findByFieldPlanId
	 * @Description: 查询
	 * @author durenniu
	 * @param fieldPlanId
	 * @return List<FieldPlanDept>
	 * @date 2023-05-17 02:45:15
	 */
	List<FieldPlanDept> findByFieldPlanId(String fieldPlanId);

	/**
	 * @MethodName: findChannelIdListByFieldPlanId
	 * @Description: 查询
	 * @author durenniu
	 * @param fieldPlanId
	 * @return List<String>
	 * @date 2023-05-17 02:45:28
	 */
	List<String> findDeptIdListByFieldPlanId(String fieldPlanId);
	
	/**
	 * @MethodName: removeByFieldPlanId
	 * @Description: TODO
	 * @author durenniu
	 * @param fieldPlanIdList void
	 * @date 2023-05-17 02:50:28
	 */
	void removeByFieldPlanId(List<String> fieldPlanIdList);
	
	/**
	 * @MethodName: findByFieldPlanIdIn
	 * @Description: TODO
	 * @author durenniu
	 * @param fieldPlanIdList
	 * @return List<FieldPlanDept>
	 * @date 2023-05-18 03:08:46
	 */
	List<FieldPlanDept> findByFieldPlanIdIn(List<String> fieldPlanIdList);
	
	/**
	 * @MethodName: findFieldPlanIdListByDeptIdIn
	 * @Description: TODO
	 * @author durenniu
	 * @param deptIdList
	 * @return List<String>
	 * @date 2023-05-19 05:51:29
	 */
	List<String> findFieldPlanIdListByDeptIdIn(List<String> deptIdList);
}
