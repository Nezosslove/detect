package com.gdctjt.backstage.testdetect.view;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
public interface IRecordReviewViewService
{

	/**
	 * 列表
	 * @author qianxinghui
	 * @date 2022/6/30 14:35
	 * @param equipmentNo 主要仪器
	 * @param userNames 检测
	 * @param record 记录
	 * @param review 复核
	 * @param recordDateStart 记录日期起
	 * @param recordDateEnd 记录日期止
	 * @param pageable 分页
	 * @return Page<TaskRegister>
	 */
	Page<RecordReviewView> listJsonTable(List<String> rangDeptIdList, String equipmentNo, String userNames, String record, String review,
										 String recordDateStart, String recordDateEnd, Pageable pageable);

	/**
	 * 查询记录表查询模块列表
	 * @author yeguanhong
	 * @date 2023-02-20 16:10:09
	 * @param projectName 项目名称
	 * @param deptName 所属机构
	 * @param taskRegisterName 任务名称
	 * @param tableName 表名称
	 * @param recordCode 使用的表编号
	 * @param recordDateStart 试验检测日期-起
	 * @param recordDateEnd 试验检测日期-止
	 * @param equipmentNo 仪器设备
	 * @param userNames 检测人
	 * @param pageable 分页信息
	 * @return Page<RecordReviewView>
	 */
	Page<RecordReviewView> listRecordReviewTable(String projectName, String deptName, String taskRegisterName, String tableName,
												 String recordCode, String recordDateStart, String recordDateEnd, String equipmentNo, String userNames, Pageable pageable);

}
