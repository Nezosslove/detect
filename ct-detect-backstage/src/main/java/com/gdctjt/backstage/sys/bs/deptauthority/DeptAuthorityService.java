package com.gdctjt.backstage.sys.bs.deptauthority;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.sys.bs.dept.Dept;
import com.gdctjt.backstage.sys.bs.dept.DeptRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.TreeUtil;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/3/31 8:56
 */
@Service
@RequiredArgsConstructor
public class DeptAuthorityService extends BaseService<DeptAuthority> implements IDeptAuthorityService
{
    private final DeptAuthorityRepository deptAuthorityRepository;
    private final DeptRepository deptRepository;

    @Override
    public List<String> findByParentDeptId(String parentDeptId)
    {
        return deptAuthorityRepository.findByParentDeptId(parentDeptId);
    }

    @Transactional
    @Override
    public void batchSave(String parentDeptId, List<String> deptIds)
    {
        //先删除旧数据
        deptAuthorityRepository.removeByParentDeptId(parentDeptId);
        //保存新数据
        if(Util.blank.isNotBlank(deptIds))
        {
            List<DeptAuthority> deptAuthorityList = new ArrayList<>();
            for(String deptId : deptIds)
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

    @Override
    public List getDeptAuthorityTree(List<String> parentDeptIdList, String choiceDeptIds)
    {
        Set<String> checkedDeptIdSet = new HashSet<>();
        if (StrUtil.isNotBlank(choiceDeptIds))
        {
            List<String> deptIdList = Arrays.asList(choiceDeptIds.split(","));
            checkedDeptIdSet.addAll(deptIdList);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = this.findByParentDeptIdIn(parentDeptIdList);
        List<ZtreeEntity> ztreeList = new ArrayList<>();
        ZtreeEntity root = ZtreeEntity.getRoot("机构列表");
        root.setParentIds("root");
        root.setNocheck(true);
        List<Dept> list = deptRepository.findByIdInAndDelFlag(rangDeptIdOriginList, Constant.operate.YES);
        Set<String> deptIdSet = list.stream().map(Dept::getId).collect(Collectors.toSet());
        for (Dept dept : list)
        {
            ZtreeEntity ztree = dept.toZtree();
            if (checkedDeptIdSet.contains(dept.getId()))
            {
                ztree.setChecked(true);
            }
            if("root".equals(dept.getParentId()))
            {
                ztree.setType("company");
            }
            if (!deptIdSet.contains(dept.getParentId()))
            {
                // 父级部门不在，直接放到root节点下
                ztree.setParentId(Constant.operate.ROOT);
            }
            ztreeList.add(ztree);
        }
        ztreeList.add(root);
        return TreeUtil.toTree(ztreeList);
    }
}
