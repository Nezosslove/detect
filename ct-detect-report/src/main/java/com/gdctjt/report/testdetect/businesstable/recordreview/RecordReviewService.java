package com.gdctjt.report.testdetect.businesstable.recordreview;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 试验检测接口
 * @author zhangke
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordReviewService extends BaseService<RecordReview> implements IRecordReviewService
{

    private final RecordReviewRepository recordReviewRepository;

    @Override
    public List<RecordReview> findByTaskRegisterId(String taskRegisterId)
    {
        return recordReviewRepository.findByTaskRegisterId(taskRegisterId);
    }

    @Override
    public List<RecordReview> findByTaskRegisterIdAndStatusOrderByRecordCode(String taskRegisterId,String status)
    {
        return recordReviewRepository.findByTaskRegisterIdAndStatusOrderByRecordCode(taskRegisterId,status, Constant.operate.YES);
    }
}
