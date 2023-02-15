package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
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
     * @param projectIdList 项目登记Id列表
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregister.TaskRegister>
     */
    List<TaskRegister> findByProjectIdIn(List<String> projectIdList);

    /**
     * 根据项目登记Id列表查找对应的任务登记列表
     * @author qianxinghui
     * @date 2022/8/16 13:54
     * @param projectId 项目登记Id
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregister.TaskRegister>
     */
    List<TaskRegister> findByProjectId(String projectId);

    /**
     * 根据项目id和任务名称查询任务列表
     * @author yeguanhong
     * @date 2022-08-30 12:02:10
     * @param projectId 项目id
     * @param taskRegisterName 任务名称搜索关键字
     * @param delFlag 删除标识
     * @return List<TaskRegister>
     */
    @Query(value = "select * from bs_task_register where project_id=?1 and if(?2 !=''&&?2 is not null, task_register_name like CONCAT('%',?2,'%'),1=1) and del_flag=?3 ", nativeQuery = true)
    List<TaskRegister> findByProjectIdAndTaskRegisterNameLike(String projectId, String taskRegisterName,String delFlag);

    @Modifying
    @Query(value = "update TaskRegister set delFlag = 0 where projectId in (?1)")
    void deleteByProjectRegisterIds(List<String> projectIds);
}
