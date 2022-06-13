package com.gdctjt.backstage.testdetect.taskregisterdept;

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
public interface TaskRegisterDeptRepository extends IBaseRepository<TaskRegisterDept, String>
{
    /**
     * 删除指定任务登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:38
     * @param taskRegisterId 任务登记Id
     * @return void
     */
    void removeByTaskRegisterId(String taskRegisterId);

    /**
     * 删除指定任务登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:38
     * @param taskRegisterIdList 任务登记Id列表
     * @return void
     */
    void removeByTaskRegisterIdIn(List<String> taskRegisterIdList);

    /**
     * 获取指定任务登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:53
     * @param taskRegisterId	任务登记Id
     * @return List<TaskRegisterDept>
     */
    List<TaskRegisterDept> findByTaskRegisterId(String taskRegisterId);

    /**
     * 获取所属机构对应的任务登记Id
     * @author houxiaohui
     * @date 2022/6/9 13:57
     * @param deptIdList	机构Id列表
     * @param delFlag	删除标识
     * @return java.util.List<java.lang.String>
     */
    @Query(value = "SELECT task_register_id FROM bs_task_register_dept WHERE dept_id IN :deptIdList AND del_flag = :delFlag ", nativeQuery = true)
    List<String> findByDeptIdIn(@Param("deptIdList") List<String> deptIdList, @Param("delFlag") String delFlag);

    /**
     * 获取指定任务登记Id对应任务登记所属机构信息
     * @author houxiaohui
     * @date 2022/6/10 10:55
     * @param taskRegisterIdList 任务登记Id
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregisterdept.TaskRegisterDept>
     */
    List<TaskRegisterDept> findByTaskRegisterIdIn(List<String> taskRegisterIdList);
}
