package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/6/14 14:43
 */
@Service
@RequiredArgsConstructor
public class RecordReviewTableService extends BackService<RecordReviewTable> implements IRecordReviewTableService
{
    private final RecordReviewTableRepository recordReviewTableRepository;
    private final IRecordReviewService recordReviewService;

    @Override
    public void save(String recordReviewId, String objId, String type)
    {
        //只保存一次
        if(Util.blank.isNotBlank(recordReviewId))
        {
            RecordReview recordReview = this.recordReviewService.getOne(recordReviewId);
            RecordReviewTable recordReviewTable;
            recordReviewTable = recordReviewTableRepository.findByObjId(objId);
            //为空插入一条新数据
            if(Util.blank.isBlank(recordReviewTable))
            {
                recordReviewTable = new RecordReviewTable();
                recordReviewTable.setRecordReviewId(recordReviewId);
                recordReviewTable.setObjId(objId);
                recordReviewTable.setType(type);
                recordReviewTable.setReportName(recordReview.getTableName());
                saveOrUpdate(recordReviewTable);
            }
            //不为空业务id修改了，更新数据
            else
            {
                if(!Util.str.equals(recordReviewTable.getObjId(), objId))
                {
                    recordReviewTable.setReportName(recordReview.getTableName());
                    recordReviewTable.setObjId(objId);
                    recordReviewTable.setType(type);
                    saveOrUpdate(recordReviewTable);
                }
            }
        }
    }

    public List<RecordReviewTable> findByRecordReviewIdIn(List<String> recordReviewIdList)
    {
        return recordReviewTableRepository.findByRecordReviewIdIn(recordReviewIdList);
    }

    public List<RecordReviewTable> findByRecordReviewIdInAndStatus(List<String> recordReviewIdList,String status)
    {
        return recordReviewTableRepository.findByRecordReviewIdInAndStatusAndDelFlagOrderBySortOrder(recordReviewIdList,status, Constant.operate.YES);
    }

    public List<RecordReviewTable> findByRecordReviewIdAndStatus(String recordReviewId,String status)
    {
        return recordReviewTableRepository.findByRecordReviewIdAndStatusAndDelFlagOrderBySortOrder(recordReviewId,status, Constant.operate.YES);
    }

    public List<RecordReviewTable> findByRecordReviewId(String recordReviewId)
    {
        return recordReviewTableRepository.findByRecordReviewIdAndDelFlagOrderBySortOrder(recordReviewId, Constant.operate.YES);
    }

    @Override
    public String getObjId(String recordReviewId)
    {
        RecordReviewTable recordReviewTable = recordReviewTableRepository.findTopByRecordReviewId(recordReviewId);
        if(Util.blank.isNotBlank(recordReviewTable))
        {
            return recordReviewTable.getObjId();
        }
        return "";
    }

    @Override
    public void batchSave(String recordReviewId, List<String> objIdList, String type)
    {
        //只保存一次
        if(Util.blank.isNotBlank(recordReviewId) && Util.blank.isNotBlank(objIdList))
        {
            List<RecordReviewTable> recordReviewTableList = new ArrayList<>();
            Long nextSortOrder = this.nextSortOrder();
            for (String objId : objIdList)
            {
                RecordReviewTable recordReviewTable = new RecordReviewTable();
                recordReviewTable.setRecordReviewId(recordReviewId);
                recordReviewTable.setObjId(objId);
                recordReviewTable.setType(type);
                recordReviewTable.setSortOrder(nextSortOrder++);
                recordReviewTableList.add(recordReviewTable);
            }
            this.recordReviewTableRepository.saveAll(recordReviewTableList);
        }
    }

    public List<Object> findObjList(String recordReviewId,String status)
    {
        List<RecordReviewTable> recordReviewTableList =this.findByRecordReviewIdAndStatus(recordReviewId,status);
        if(Util.blank.isNotBlank(recordReviewTableList))
        {
            RecordReviewTable recordReviewTable = recordReviewTableList.get(0);
            List<String> objIdList = recordReviewTableList.stream().map(RecordReviewTable::getObjId).collect(Collectors.toList());
            List<Object> objList = this.findByClassNameAndRecordReviewIdIn(recordReviewTable.getType(),objIdList);
            if(Util.blank.isNotBlank(objList))
            {
                this.updateByClassNameAndRecordReviewId(recordReviewTable.getType(),objIdList,String.valueOf(objList.size()));
            }
            return objList;
        }
        return null;
    }

    @Override
    public void updateStatus(String id, String status)
    {
        //作废中间表
        recordReviewTableRepository.updateStatusById(id, status, Constant.operate.YES);
    }
}
