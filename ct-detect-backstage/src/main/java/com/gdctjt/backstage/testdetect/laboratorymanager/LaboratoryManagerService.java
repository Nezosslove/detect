package com.gdctjt.backstage.testdetect.laboratorymanager;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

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

    @Override
    public Page<LaboratoryManager> listJson(String deptName, String location, List<String> deptIds, Pageable pageable)
    {
        return laboratoryManagerRepository.findByDeptNameAndLocationAndDeptIdInAndDelFlag(deptName, location, deptIds, Constant.operate.YES, pageable);
    }
}
