package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
@Repository
public interface TaskRegisterRepository extends IBaseRepository<TaskRegister, String>
{
    /**
     * 根据项目登记Id列表查找对应的任务登记列表
     * @author houxiaohui
     * @date 2022/8/16 13:54
     * @param projectRegisterIdList 项目登记Id列表
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregister.TaskRegister>
     */
    List<TaskRegister> findByProjectRegisterIdIn(List<String> projectRegisterIdList);

    /**
     * 根据项目登记Id列表查找对应的任务登记列表
     * @author qianxinghui
     * @date 2022/8/16 13:54
     * @param projectRegisterId 项目登记Id
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregister.TaskRegister>
     */
    List<TaskRegister> findByProjectRegisterId(String projectRegisterId);
}
