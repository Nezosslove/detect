package com.gdctjt.report.testdetect.businesstable.recorduser;

import com.gdctjt.core.service.IService;

import java.util.List;

/**
 * 记录人员签名 service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IRecordUserService extends IService<RecordUser>
{
    /**
     * 获取记录人签名
     * @author houxiaohui
     * @date 2022/6/28 13:59
     * @param busKey	业务表实体Id
     * @return java.util.List<byte[]>
     */
    List<byte[]> getSignData(String busKey);

    RecordUser getRecordUser(String busKey);
}
