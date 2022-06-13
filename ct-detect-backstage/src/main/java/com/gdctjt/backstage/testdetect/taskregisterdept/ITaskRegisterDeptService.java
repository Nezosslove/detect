package com.gdctjt.backstage.testdetect.taskregisterdept;

import com.gdctjt.backstage.core.service.IBackService;

import java.util.List;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/9 9:12
 */
public interface ITaskRegisterDeptService extends IBackService<TaskRegisterDept>
{
    /**
     * 删除指定任务登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:39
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
     * 保存任务登记所属机构列表
     * @author houxiaohui
     * @date 2022/6/9 9:41
     * @param taskRegisterDeptList 任务登记所属机构
     * @return void
     */
    void saveAll(List<TaskRegisterDept> taskRegisterDeptList);

    /**
     * 获取指定任务登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:54
     * @param taskRegisterId 任务登记Id
     * @return java.util.Map<java.lang.String,java.lang.String>
     */
    Map<String, String> getTaskRegisterDeptInfo(String taskRegisterId);

    /**
     * 获取所属机构对应的任务登记Id
     * @author houxiaohui
     * @date 2022/6/9 13:59
     * @param deptIdList	机构Id列表
     * @return java.util.List<java.lang.String>
     */
    List<String> findByDeptIdIn(List<String> deptIdList);

    /**
     * 获取任务登记Id列表对应所属机构信息
     * @author houxiaohui
     * @date 2022/6/10 10:59
     * @param taskRegisterIdList	任务登记Id列表
     * @return java.util.Map<java.lang.String,java.util.List<com.gdctjt.backstage.testdetect.taskregisterdept.TaskRegisterDept>>
     */
    Map<String, List<TaskRegisterDept>> getTaskRegisterIdEntityList(List<String> taskRegisterIdList);
}
