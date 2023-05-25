package com.gdctjt.backstage.testdetect.datareturnrecord;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;

/**
 * 试验数据回传记录 Repository
 * @author leiyunhong
 */
@Repository
public interface DataReturnRecordRepository extends IBaseRepository<DataReturnRecord, String>
{
    /**
     * 试验数据回传记录查询
     * @author leiyunhong
     * @date 2023-05-22 13:43:25
     * @param instrumentCode 设备编号
     * @param fileName 文件名称
     * @param testDate 实验时间
     * @param delFlag 删除标识
     */
    DataReturnRecord findByInstrumentCodeAndFileNameAndTestDateAndDelFlag(String instrumentCode, String fileName, Date testDate, String delFlag);
}
