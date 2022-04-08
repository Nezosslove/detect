package com.gdctjt.backstage.basicdata.companyinfo;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/3/23 10:09
 */
@Service
public class CompanyInfoService extends BaseService<CompanyInfo> implements ICompanyInfoService
{
    @Autowired
    private CompanyInfoRepository companyInfoRepository;

    @Override
    public CompanyInfo getCompanyInfo()
    {
        List<CompanyInfo> list = companyInfoRepository.findByDelFlag(Constant.operate.YES);
        if(Util.blank.isNotBlank(list))
        {
            return list.get(0);
        }
        return new CompanyInfo();
    }
}
