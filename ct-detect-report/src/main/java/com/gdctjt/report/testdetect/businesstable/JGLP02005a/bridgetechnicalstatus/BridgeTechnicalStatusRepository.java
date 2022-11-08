package com.gdctjt.report.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * @author houxiaohui
 * @date 2022/6/21 14:24
 */
@Repository
public interface BridgeTechnicalStatusRepository extends IBaseRepository<BridgeTechnicalStatus, String>
{
    BridgeTechnicalStatus findTopById(String id);
}
