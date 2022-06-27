package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatusimg;

import com.gdctjt.core.service.BaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 *涵洞技术状况试验检测记录表(附图）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusImgService extends BaseService<CulvertTechnicalStatusImg> implements ICulvertTechnicalStatusImgService
{
    private final CulvertTechnicalStatusImgRepository culvertTechnicalStatusImgRepository;

    @Override
    public CulvertTechnicalStatusImg findTopById(String id)
    {
        return culvertTechnicalStatusImgRepository.findTopById(id);
    }
}
