package com.gdctjt.backstage.testdetect.fieldplan.fieldplanchannel;

import java.util.List;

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
	
	/*
	 * 查询
	 */
	@Query(value = "select t.channelId from FieldPlanChannel t where t.fieldPlanId =:fieldPlanId and t.delFlag =:delFlag")
	List<String> findChannelIdListByFieldPlanId(@Param("fieldPlanId")String fieldPlanId, @Param("delFlag")String delFlag);
	
	/**
	 * @MethodName: removeByFieldPlanId
	 * @Description: TODO
	 * @author durenniu
	 * @param fieldPlanIdList void
	 * @date 2023-05-17 02:50:18
	 */
	@Query(value = "update FieldPlanChannel t set t.delFlag = '0' where t.fieldPlanId IN :fieldPlanIdList")
	void removeByFieldPlanId(@Param("fieldPlanIdList") List<String> fieldPlanIdList);
}
