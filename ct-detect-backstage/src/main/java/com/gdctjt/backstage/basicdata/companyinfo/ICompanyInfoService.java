package com.gdctjt.backstage.basicdata.companyinfo;

import com.gdctjt.backstage.core.service.IBackService;

/**
 * @author houxiaohui
 * @date 2022/3/23 10:09
 */
public interface ICompanyInfoService extends IBackService<CompanyInfo>
{
    /**
     * 获取公司信息
     * @author houxiaohui
     * @date 2022/3/23 11:02
     * @return com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo
     */
    CompanyInfo getCompanyInfo();
}
