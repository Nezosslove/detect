package com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel;

import java.util.List;

import javax.validation.constraints.NotBlank;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @ClassName: IFieldPlanChannelService
 * @Description: 外业计划通道关联表
 * @author durenniu
 * @date 2023-05-17 11:58:51
 */
public interface IFieldPlanChannelService extends IBackService<FieldPlanChannel>
{

	/**
	 * @MethodName: save
	 * @Description: TODO
	 * @author durenniu
	 * @param id
	 * @param channelIdList void
	 * @date 2023-05-17 02:27:58
	 */
	void save(String id, List<String> channelIdList);

	/**
	 * @MethodName: findByFieldPlanId
	 * @Description: 查询
	 * @author durenniu
	 * @param fieldPlanId
	 * @return List<FieldPlanChannel>
	 * @date 2023-05-17 02:45:15
	 */
	List<FieldPlanChannel> findByFieldPlanId(String fieldPlanId);

	/**
	 * @MethodName: findChannelIdListByFieldPlanId
	 * @Description: 查询
	 * @author durenniu
	 * @param fieldPlanId
	 * @return List<String>
	 * @date 2023-05-17 02:45:28
	 */
	List<String> findChannelIdListByFieldPlanId(String fieldPlanId);
	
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
	 * @return List<FieldPlanChannel>
	 * @date 2023-05-18 03:08:46
	 */
	List<FieldPlanChannel> findByFieldPlanIdIn(List<String> fieldPlanIdList);

	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午4:07:11
	 * @param fieldPlanId
	 * @return List<String>
	 */
	List<String> findEasycvrChannelIdByFieldPlanId(@NotBlank String fieldPlanId);
}
