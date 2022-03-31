package com.gdctjt.backstage.sys.bs.deptauthority;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/3/31 8:56
 */
@Service
@RequiredArgsConstructor
public class DeptAuthorityService extends BaseService<DeptAuthority> implements IDeptAuthorityService
{
    private final DeptAuthorityRepository deptAuthorityRepository;

    @Override
    public List<String> findByParentDeptId(String parentDeptId)
    {
        return deptAuthorityRepository.findByParentDeptId(parentDeptId);
    }

    @Transactional
    @Override
    public void batchSave(String parentDeptId, String deptIds)
    {
        //先删除旧数据
        deptAuthorityRepository.removeByParentDeptId(parentDeptId);
        //保存新数据
        if(Util.blank.isNotBlank(deptIds))
        {
            String[] deptIdArr = deptIds.split(StrUtil.COMMA);
            List<DeptAuthority> deptAuthorityList = new ArrayList<>();
            for(String deptId : deptIdArr)
            {
                DeptAuthority deptAuthority = new DeptAuthority();
                deptAuthority.setParentDeptId(parentDeptId);
                deptAuthority.setDeptId(deptId);
                deptAuthorityList.add(deptAuthority);
            }
            deptAuthorityRepository.saveAll(deptAuthorityList);
        }
    }

    @Override
    public List<String> findByParentDeptIdIn(List<String> parentDeptIdList)
    {
        return deptAuthorityRepository.findByParentDeptIdIn(parentDeptIdList);
    }
}
