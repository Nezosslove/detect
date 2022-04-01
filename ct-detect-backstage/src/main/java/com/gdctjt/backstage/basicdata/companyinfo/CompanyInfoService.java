package com.gdctjt.backstage.basicdata.companyinfo;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @author houxiaohui
 * @date 2022/3/23 10:09
 */
@Service
public class CompanyInfoService extends BaseService<CompanyInfo> implements ICompanyInfoService
{
    @Autowired
    private CompanyInfoRepository companyInfoRepository;

    public CompanyInfo getCompanyInfo()
    {
        return companyInfoRepository.findByDelFlag(Constant.operate.YES);
    }
}
