package com.gdctjt.backstage.testdetect.fieldplan;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @ClassName: IFieldPlanService
 * @Description: 外业计划
 * @author durenniu
 * @date 2023-05-17 01:49:36
 */
public interface IFieldPlanService extends IBackService<FieldPlan>
{
	/**
	 * @MethodName: listPage
	 * @Description: 列表页
	 * @author durenniu
	 * @param rangDeptIdOriginList
	 * @param name
	 * @param deptId
	 * @param channelName
	 * @param createBy
	 * @param buildPageRequest
	 * @return Page<FieldPlan>
	 * @date 2023-05-17 12:45:42
	 */
	Page<FieldPlan> listPage(List<String> rangDeptIdOriginList, String name, String deptName, String channelName,
			String createBy, Pageable buildPageRequest);

	
	/**
	 * @MethodName: findByDeptIdInAndRealEndDateAndISChannel
	 * @Description: TODO
	 * @author durenniu
	 * @param deptIdList
	 * @return List<FieldPlan>
	 * @date 2023-05-18 02:51:09
	 */
	List<FieldPlan> findByDeptIdInAndRealEndDateAndISChannel(List<String> deptIdList, String name);


	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午4:20:55
	 * @param deptIdList
	 * @param name
	 * @return List<FieldPlan>
	 */
	List<FieldPlan> findByDeptIdInAndRealEndDateAndISChannel2(List<String> deptIdList, String name);
}
