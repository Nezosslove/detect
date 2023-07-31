package com.gdctjt.backstage.testdetect.laboratorymanager;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.instrument.InstrumentRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 实验室信息管理 Service
 * @author leiyunhong
 * @date 2023-02-20 11:44:32
 */
@Service
@RequiredArgsConstructor
public class LaboratoryManagerService extends BackService<LaboratoryManager> implements ILaboratoryManagerService
{
    private final LaboratoryManagerRepository laboratoryManagerRepository;
    private final InstrumentRepository instrumentRepository;
    @Override
    public Page<LaboratoryManager> listJson(String deptName, String type, String location, List<String> deptIds, Pageable pageable)
    {
        return laboratoryManagerRepository.findByDeptNameAndLocationAndDeptIdInAndDelFlag(deptName, type, location, deptIds, Constant.operate.YES, pageable);
    }

    @Override
    public List<DictionaryData> dictList(List<String> deptIds)
    {
        List<DictionaryData> dictionaryDataList = new ArrayList<>();
        List<LaboratoryManager> laboratoryManagerList = laboratoryManagerRepository.findByDeptIdInAndDelFlagOrderByCreateDateDesc(deptIds, Constant.operate.YES);
        if (Util.blank.isNotBlank(laboratoryManagerList))
        {
            for (LaboratoryManager laboratoryManager : laboratoryManagerList)
            {
                DictionaryData dictionaryData = new DictionaryData();
                dictionaryData.setDisplayName(laboratoryManager.getDeptName());
                dictionaryData.setDisplayValue(laboratoryManager.getDeptId());
                dictionaryDataList.add(dictionaryData);
            }
        }
        return dictionaryDataList;
    }

    @Override
    public boolean validateDeptId(String id, String deptId)
    {
        Integer count = 0;
        if(StrUtil.isBlank(id))
        { // 新增
            count= laboratoryManagerRepository.countByDeptIdAndDelFlag(deptId,Constant.operate.YES);
        }
        else
        { // 更新
            count= laboratoryManagerRepository.countByDeptIdAndIdNotAndDelFlag(deptId,id,Constant.operate.YES);
        }
        return count == 0;
    }

    @Override
    public LaboratoryManager findById(String id) {
        return this.laboratoryManagerRepository.findById(id).orElse(null);
    }

    @Override
    public List<LaboratoryManager> findByDeptIdIn(List<String> deptIds) {
        return this.laboratoryManagerRepository.findByDeptIdInAndDelFlagOrderByCreateDateDesc(deptIds, Constant.operate.YES);
    }

    @Override
    public List<LaboratoryManager> getLaboratoryManager(String type, List<String>  deptIdList)
    {
        List<LaboratoryManager> laboratoryManagerList = laboratoryManagerRepository.findByTypeAndDeptIdInAndMapPointIsNotNullAndDelFlag(type, deptIdList, Constant.operate.YES);
        for(LaboratoryManager laboratoryManager:laboratoryManagerList)
        {
            List<Instrument> instrumentList = instrumentRepository.findByDeptIdAndDelFlagOrderByCodeAsc(laboratoryManager.getDeptId(), Constant.operate.YES);
            laboratoryManager.setInstrumentNum(instrumentList.size());
        }
        return laboratoryManagerList;
    }

	@Override
	public List<LaboratoryManager> findByDeptIdInAndDeptNameContaining(List<String> deptIds, String deptName)
	{
		return laboratoryManagerRepository.findByDeptIdInAndDeptNameContainingAndDelFlag(deptIds, deptName, Constant.operate.YES);
	}
}
