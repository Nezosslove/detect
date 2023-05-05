package com.gdctjt.backstage.sys.bs.deptauthority;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/3/31 8:56
 */
public interface IDeptAuthorityService extends IBackService<DeptAuthority>
{
    /**
     * 根据父机构Id获取全部子机构数据Id
     * @author houxiaohui
     * @date 2022/3/31 9:29
     * @param parentDeptId	父机构Id
     * @return java.util.List<com.gdctjt.backstage.sys.bs.deptauthority.DeptAuthority>
     */
    List<String> findByParentDeptId(String parentDeptId);

    /**
     * 保存
     * @author houxiaohui
     * @date 2022/3/31 10:01
     * @param parentDeptId	父机构Id
     * @param deptIds	子机构Id
     * @return void
     */
    void batchSave(String parentDeptId, List<String> deptIds);

    /**
     * 根据父机构Id列表获取全部子机构数据Id
     * @author houxiaohui
     * @date 2022/3/31 14:52
     * @param parentDeptIdList
     * @return java.util.List<java.lang.String>
     */
    List<String> findByParentDeptIdIn(List<String> parentDeptIdList);

    /**
     * 获取用户有权限的组织架构树
     * @author leiyunhong
     * @date 2023-02-20 14:46:38
     * @param parentDeptIdList 用户所在机构
     * @param choiceDeptIds 选中的机构ids
     */
    List getDeptAuthorityTree(List<String> parentDeptIdList, String choiceDeptIds);
}
