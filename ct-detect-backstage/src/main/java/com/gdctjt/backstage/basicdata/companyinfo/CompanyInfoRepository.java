package com.gdctjt.backstage.basicdata.companyinfo;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/3/23 10:07
 */
@Repository
public interface CompanyInfoRepository extends IBaseRepository<CompanyInfo, String>
{
    /**
     * 获取公司信息
     * @author houxiaohui
     * @date 2022/3/23 11:03
     * @param delFlag	删除标识
     * @return com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo
     */
    List<CompanyInfo> findByDelFlag(String delFlag);
}
