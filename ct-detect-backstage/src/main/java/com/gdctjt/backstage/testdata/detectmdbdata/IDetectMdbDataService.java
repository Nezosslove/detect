package com.gdctjt.backstage.testdata.detectmdbdata;

import com.gdctjt.backstage.testdetect.datareturnrecord.DataReturnRecord;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.instrumentpassword.InstrumentPassword;

import java.util.List;
import java.util.Map;

/**
 * 实验检测图表数据接口
 * @author leiyunhong
 */
public interface IDetectMdbDataService
{
    /**
     * 看板查询实验图表数据
     * @author leiyunhong
     * @date 2023-06-01 10:34:16
     * @param map map
     * @param dataReturnRecordId 实验记录id
     */
    void getDetectMdbData(Map<String, Object> map, String dataReturnRecordId);
    /**
     * 读取实验数据保存到mongodb
     * @author leiyunhong
     * @date 2023-05-30 11:11:49
     * @param instrument 设备信息
     * @param dataReturnRecord 实验记录id
     * @param filePath 数据文件位置
     * @param suffix 数据文件类型
     * @param instrumentPasswordList 密码列表
     */
    void readMdbData(Instrument instrument, DataReturnRecord dataReturnRecord, String filePath, String suffix, List<InstrumentPassword> instrumentPasswordList);
}
