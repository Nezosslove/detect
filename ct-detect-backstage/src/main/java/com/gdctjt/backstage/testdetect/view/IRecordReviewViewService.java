package com.gdctjt.backstage.testdetect.view;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.model.ZtreeEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
public interface IRecordReviewViewService extends IBackService<RecordReviewView>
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

}
