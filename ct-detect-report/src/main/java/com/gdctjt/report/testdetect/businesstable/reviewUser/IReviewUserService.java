package com.gdctjt.report.testdetect.businesstable.reviewUser;

import com.gdctjt.core.service.IService;

import java.util.List;

/**
 * 复核人员签名 service
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
public interface IReviewUserService extends IService<ReviewUser>
{
    /**
     * 获取复核人签名
     * @author houxiaohui
     * @date 2022/6/28 13:59
     * @param busKey	业务表实体Id
     * @return java.util.List<byte[]>
     */
    List<byte[]> getSignData(String busKey);
}
