package com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel;

import java.util.List;

import javax.validation.constraints.NotBlank;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * @ClassName: FieldPlanChannelRepository
 * @Description: 外业计划通道关联表
 * @author durenniu
 * @date 2023-05-17 11:58:37
 */
@Repository
public interface FieldPlanChannelRepository extends IBaseRepository<FieldPlanChannel, String>
{
	/**
	 * @MethodName: findByChannelIdAndDelFlag
	 * @Description: TODO
	 * @author durenniu
	 * @param channelId
	 * @param delFlag
	 * @return List<FieldPlanChannel>
	 * @date 2023-05-17 02:29:22
	 */
	List<FieldPlanChannel> findByFieldPlanIdAndDelFlag(String fieldPlanId, String delFlag);
	
	
	List<FieldPlanChannel> findByFieldPlanIdInAndDelFlag(List<String> fieldPlanIdList, String delFlag);
	
	@Query(value = "select easycvr_channel_id from bs_field_plan_channel where field_plan_id =:fieldPlanId and del_flag =:delFlag", nativeQuery = true)
	List<String> findChannelIdListByFieldPlanId(@Param("fieldPlanId")String fieldPlanId, @Param("delFlag")String delFlag);
	
	/**
	 * @MethodName: removeByFieldPlanId
	 * @Description: TODO
	 * @author durenniu
	 * @param fieldPlanIdList void
	 * @date 2023-05-17 02:50:18
	 */
	@Modifying
	@Query(value = "update bs_field_plan_channel set del_flag = '0' where field_plan_id IN :fieldPlanIdList", nativeQuery = true)
	void removeByFieldPlanId(@Param("fieldPlanIdList") List<String> fieldPlanIdList);


	/**
	 * @author: xiaoqiang
	 * @date: 2024年1月26日 下午4:07:59
	 * @param fieldPlanId
	 * @return List<String>
	 */
	List<String> findEasycvrChannelIdByFieldPlanId(@NotBlank String fieldPlanId);
}
