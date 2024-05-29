package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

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
     * @author liuxuxin
     * @date 2023-02-15 11:08:19
     */
    Page<TaskRegister> listJson(List<String> deptIds, String search, String projectName, String taskRegisterName, String taskDateStart, String taskDateEnd,
                                String userName, String status, Pageable pageable);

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

    TaskRegister findById(String id);

    /**
     * 获取列表
     * @author qianxinghui
     * @param idList Id
     * @date 2024/5/15 10:16
     * @return List<TaskRegister>
     */
    List<TaskRegister> findByIdIn(List<String> idList);

    /**
     * 根据检测人id和任务状态查询任务列表
     * @author leiyunhong
     * @date 2023-02-15 13:59:34
     * @param userId 检测人id
     * @param status 任务状态
     * @param pageable 分页信息
     */
    Page<TaskRegister> listByUserIdAndStatus(String userId, String status, Pageable pageable);

    /**
     * 根据项目id删除任务及关联数据
     * @author liuxuxin
     * @date 2023-02-15 14:33:07
     */
    void deleteByProjectRegisterIds(List<String> projectIds);

    /**
     * 获取任务导出实体
     * @author liuxuxin
     * @date 2023-02-15 16:08:09
     */
    List<TaskRegisterExcelForm> getExcelFormByProjectId(String projectId);

    /**
      * 根据检测人id和任务状态查询任务列表
      * @author: yekuncai
      * @date: 2023/2/17 10:50
      * @param userId
      * @param status
      * @return:
      */
    List<TaskRegister> findByUserIdAndStatus(String userId, String status);
    /**
     * 根据检测人id和任务状态查询任务列表
     * @author: yekuncai
     * @date: 2023/2/17 10:50
     * @param userId
     * @param status
     * @return:
     */
    List<TaskRegister> findByUserIdAndStatusAndSearch(String userId, String status,String search);

    /**
     * 查询今年开始的任务
     * @author: yekuncai
     * @date: 2023/2/17 10:50
     * @param year
     * @return:
     */
    List<TaskRegister> findByYear(String year);

    /**
      * 导入任务
      * @author: yekuncai
      * @date: 2023/2/23 16:48
      * @param projectId
      * @param projectName
      * @param multipartFile
      * @return:
      */
    ImportResultVo importTaskExcel(String projectId, String projectName, MultipartFile multipartFile);

    /**
     * 更新项目名称
     * @author yeguanhong
     * @date 2023-03-24 10:49:28
     * @param projectId projectId
     * @param projectName 项目名称
     */
    void updateProjectName(String projectId, String projectName);
}
