package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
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
     * 根据项目登记Id列表查找对应的任务登记列表
     * @author qianxinghui
     * @date 2022/8/16 13:54
     * @param idList Id
     * @return java.util.List<com.gdctjt.backstage.testdetect.taskregister.TaskRegister>
     */
    List<TaskRegister> findByIdIn(List<String> idList);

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

    /**
     * 根据项目id和任务名称查询任务列表
     * @author yeguanhong
     * @date 2022-08-30 12:02:10
     * @param yearStart 年开始
     * @param yearEnd 年结束
     * @param delFlag 删除标识
     * @return List<TaskRegister>
     */
    @Query(value = "select * from bs_task_register where task_date_start >= ?1 and task_date_start <= ?2 and del_flag=?3 ", nativeQuery = true)
    List<TaskRegister> findByTaskDateStartAndDelFlag(String yearStart,String yearEnd, String delFlag);

    /**
     * 根据检测人id和任务状态查询任务列表
     * @author leiyunhong
     * @date 2023-02-15 14:01:31
     * @param userId 检测人id
     * @param status 任务状态
     * @param delFlag 删除标识
     * @param pageable 分页信息
     */
    @Query(value = "select * from bs_task_register where user_ids like CONCAT('%',?1,'%') and status=?2 and del_flag=?3 order by task_date_start asc", nativeQuery = true)
    Page<TaskRegister> findByUserIdLikeAndStatusOrderByTaskDateStartAsc(String userId, String status, String delFlag, Pageable pageable);

    @Modifying
    @Query(value = "update TaskRegister set delFlag = 0 where projectId in (?1)")
    void deleteByProjectRegisterIds(List<String> projectIds);

    /**
      * 根据检测人id和任务状态查询任务列表
      * @author: yekuncai
      * @date: 2023/2/17 10:51
      * @param userId
      * @param status
      * @return:
      */
    List<TaskRegister> findByUserIdsLikeAndStatusAndDelFlagOrderByTaskDateStartAsc(String userId, String status, String delFlag);

    /**
     * 根据检测人id和任务状态查询任务列表
     * @author: yekuncai
     * @date: 2023/2/17 10:51
     * @param userId
     * @return:
     */
    List<TaskRegister> findByUserIdsLikeAndDelFlagOrderByTaskDateStartAsc(String userId, String delFlag);

    /**
     * 根据检测人id和任务状态查询任务列表
     * @author: yekuncai
     * @date: 2023/2/17 10:51
     * @param userId
     * @param status
     * @return:
     */
    @Query(value = "select * from bs_task_register where user_ids like CONCAT('%',?1,'%') and status=?2 and (project_name like CONCAT('%',?3,'%') or task_register_name like CONCAT('%',?4,'%')) and del_flag = ?5 order by task_date_start asc", nativeQuery = true)
    List<TaskRegister> findByUserIdsLikeAndStatusAndProjectNameLikeOrTaskRegisterNameLikeOrderByTaskDateStartAsc(String userId, String status, String search1, String search2, String delFlag);

    /**
     * 根据检测人id和任务状态查询任务列表
     * @author: yekuncai
     * @date: 2023/2/17 10:51
     * @param userId
     * @return:
     */
    @Query(value = "select * from bs_task_register where user_ids like CONCAT('%',?1,'%')  and (project_name like CONCAT('%',?2,'%') or task_register_name like CONCAT('%',?3,'%')) and del_flag = ?4 order by task_date_start asc", nativeQuery = true)
    List<TaskRegister> findByUserIdsLikeAndProjectNameLikeOrTaskRegisterNameLikeOrderByTaskDateStartAsc(String userId, String search1, String search2, String delFlag);

    /**
     * 更新项目名称
     * @author yeguanhong
     * @date 2023-03-24 10:47:38
     * @param projectId projectId
     * @param projectName 项目名称
     */
    @Query(value = "UPDATE bs_task_register SET project_name = :projectName WHERE project_id = :projectId AND del_flag = '1'", nativeQuery = true)
    @Modifying
    void updateProjectName(@Param("projectId") String projectId, @Param("projectName") String projectName);
}
