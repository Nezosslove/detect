package com.gdctjt.backstage.sys.bs.deptauthority;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/3/31 8:56
 */
@Repository
public interface DeptAuthorityRepository extends IBaseRepository<DeptAuthority, String>
{
    /**
     * 根据父机构Id获取全部子机构Id
     * @author houxiaohui
     * @date 2022/3/31 9:16
     * @param parentDeptId
     * @return java.util.List<java.lang.String>
     */
    @Query(value = "SELECT dept_id FROM ct_sys_dept_authority WHERE parent_dept_id = :parentDeptId AND del_flag = '1' ", nativeQuery = true)
    List<String> findByParentDeptId(@Param("parentDeptId") String parentDeptId);

    /**
     * 根据父机构Id列表获取全部子机构Id
     * @author houxiaohui
     * @date 2022/3/31 11:03
     * @param parentDeptIdList	
     * @return java.util.List<java.lang.String>
     */
    @Query(value = "SELECT dept_id FROM ct_sys_dept_authority WHERE parent_dept_id IN :parentDeptIdList AND del_flag = '1' ", nativeQuery = true)
    List<String> findByParentDeptIdIn(@Param("parentDeptIdList") List<String> parentDeptIdList);

    /**
     * 软删除指定父机构Id对应全部子机构Id
     * @author houxiaohui
     * @date 2022/3/31 11:03
     * @param parentDeptId	
     * @return void
     */
    @Modifying
    @Query(value = "UPDATE ct_sys_dept_authority SET del_flag = '0' WHERE parent_dept_id = :parentDeptId AND del_flag = '1'", nativeQuery = true)
    void removeByParentDeptId(@Param("parentDeptId") String parentDeptId);
}
