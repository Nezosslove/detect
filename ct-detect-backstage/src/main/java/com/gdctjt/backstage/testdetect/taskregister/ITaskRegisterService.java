package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
public interface ITaskRegisterService extends IBackService<TaskRegister>
{
    /**
     * 是否存在任务登记
     * @author houxiaohui
     * @date 2022/8/16 13:56
     * @param projectRegisterIdList	项目登记Id列表
     * @return boolean
     */
    boolean isExistTaskRegister(List<String> projectRegisterIdList);

    /**
     * 列表
     * @author houxiaohui
     * @date 2022/8/16 14:32
     * @param search	搜索词
     * @param projectId 项目登记Id
     * @param pageable	分页信息
     * @return org.springframework.data.domain.Page<com.gdctjt.backstage.testdetect.taskregister.TaskRegister>
     */
    Page<TaskRegister> listJson(String search, String projectId, Pageable pageable);

    /**
     * 获取列表
     * @author qianxinghui
     * @param projectId 项目登记Id
     * @date 2022/5/25 10:16
     * @return List<TaskRegister>
     */
    List<TaskRegister> findByProjectId(String projectId);

    /**
     * 批量查询项目下的任务列表
     * @author leiyunhong
     * @date 2022-08-29 15:01:58
     * @param projectIdList 项目ids
     */
    List<TaskRegister> findAllByProjectIdList(List<String> projectIdList);

    /**
     * 根据项目id和任务名称查询任务列表
     * @author yeguanhong
     * @date 2022-08-30 11:58:47
     * @param projectId 项目id
     * @param taskRegisterName 任务名称搜索关键字
     */
    List<TaskRegister> findByProjectIdAndTaskRegisterName(String projectId,String taskRegisterName);
}
