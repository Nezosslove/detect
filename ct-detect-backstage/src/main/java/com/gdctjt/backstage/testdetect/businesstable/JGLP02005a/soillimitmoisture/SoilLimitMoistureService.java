package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.soillimitmoisture;

import com.gdctjt.backstage.core.service.BackService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * JGLP02005a土的界限含水率试验检测表（液塑限联合测定仪法）
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class SoilLimitMoistureService extends BackService<SoilLimitMoisture> implements ISoilLimitMoistureService
{

}
