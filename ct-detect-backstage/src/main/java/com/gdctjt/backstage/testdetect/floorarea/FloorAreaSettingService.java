package com.gdctjt.backstage.testdetect.floorarea;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FloorAreaSettingService extends BackService<FloorAreaSetting> implements IFloorAreaSettingService
{
    private final FloorAreaSettingRepository floorAreaSettingRepository;

    @Override
    public Page<FloorAreaSetting> listJson(String name, List<String> deptIds, Pageable pageable)
    {
        return floorAreaSettingRepository.listJson(name, deptIds, pageable);
    }

	@Override
	public List<FloorAreaSetting> findByLaboratoryManagerId(List<String> laboratoryManagerIdList)
	{
		return floorAreaSettingRepository.findByLaboratoryManagerIdInAndDelFlagOrderByCreateDateDesc(laboratoryManagerIdList, Constant.operate.YES);
	}
}
