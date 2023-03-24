package com.gdctjt.backstage.testdetect.projectregisterdept;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/9 9:12
 */
public interface IProjectRegisterDeptService extends IBackService<ProjectRegisterDept>
{
    /**
     * 删除指定项目登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:39
     * @param projectId 项目登记Id
     * @return void
     */
    void removeByProjectId(String projectId);

    /**
     * 删除指定项目登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:38
     * @param projectRegisterIdList 项目登记Id列表
     * @return void
     */
    void removeByProjectRegisterIdIn(List<String> projectRegisterIdList);

    /**
     * 保存任务登记所属机构列表
     * @author houxiaohui
     * @date 2022/6/9 9:41
     * @param projectRegisterDeptList 任务登记所属机构
     * @return void
     */
    void saveAll(List<ProjectRegisterDept> projectRegisterDeptList);

    /**
     * 获取指定项目登记对应的所属机构数据
     * @author houxiaohui
     * @date 2022/6/9 9:54
     * @param projectId 项目登记Id
     * @return java.util.Map<java.lang.String,java.lang.String>
     */
    Map<String, String> getProjcetRegisterDeptInfo(String projectId);

    /**
     * 获取所属机构对应的项目登记Id
     * @author houxiaohui
     * @date 2022/6/9 13:59
     * @param deptIdList	机构Id列表
     * @return java.util.List<java.lang.String>
     */
    List<String> findByDeptIdIn(List<String> deptIdList);

    /**
     * 获取项目登记Id列表对应所属机构信息
     * @author houxiaohui
     * @date 2022/6/10 10:59
     * @param projectRegisterIdList	项目登记Id列表
     * @return java.util.Map<java.lang.String,java.util.List<com.gdctjt.backstage.testdetect.taskregisterdept.TaskRegisterDept>>
     */
    Map<String, List<ProjectRegisterDept>> getProjectRegisterIdEntityList(List<String> projectRegisterIdList);

    /**
     * 更新任务名称
     * @author yeguanhong
     * @date 2023-03-24 13:39:31
     * @param deptId deptId
     * @param deptName 任务名称
     */
    void updateTaskRegisterName(String deptId, String deptName);
}
