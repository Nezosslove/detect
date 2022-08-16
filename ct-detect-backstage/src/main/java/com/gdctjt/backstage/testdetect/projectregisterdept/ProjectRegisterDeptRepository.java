package com.gdctjt.backstage.testdetect.projectregisterdept;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/9 9:11
 */
@Repository
public interface ProjectRegisterDeptRepository extends IBaseRepository<ProjectRegisterDept, String>
{
    /**
     * 删除指定项目登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:38
     * @param projectRegisterId 项目登记Id
     * @return void
     */
    void removeByProjectRegisterId(String projectRegisterId);

    /**
     * 删除指定项目登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:38
     * @param projectRegisterIdList 项目登记Id列表
     * @return void
     */
    void removeByProjectRegisterIdIn(List<String> projectRegisterIdList);

    /**
     * 获取指定项目登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:53
     * @param projectRegisterId	项目登记Id
     * @return List<TaskRegisterDept>
     */
    List<ProjectRegisterDept> findByProjectRegisterId(String projectRegisterId);

    /**
     * 获取所属机构对应的项目登记Id
     * @author houxiaohui
     * @date 2022/6/9 13:57
     * @param deptIdList	机构Id列表
     * @param delFlag	删除标识
     * @return java.util.List<java.lang.String>
     */
    @Query(value = "SELECT project_register_id FROM bs_project_register_dept WHERE dept_id IN :deptIdList AND del_flag = :delFlag ", nativeQuery = true)
    List<String> findByDeptIdIn(@Param("deptIdList") List<String> deptIdList, @Param("delFlag") String delFlag);

    /**
     * 获取指定项目登记Id对应项目登记所属机构信息
     * @author houxiaohui
     * @date 2022/6/10 10:55
     * @param projectRegisterIdList 项目登记Id
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregisterdept.TaskRegisterDept>
     */
    List<ProjectRegisterDept> findByProjectRegisterIdIn(List<String> projectRegisterIdList);
}
