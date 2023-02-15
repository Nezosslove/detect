package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TaskRegisterService extends BackService<TaskRegister> implements ITaskRegisterService
{
    private final TaskRegisterRepository taskRegisterRepository;
    private final IProjectRegisterService projectRegisterService;
    private final IRecordReviewService recordReviewService;

    @Override
    public boolean isExistTaskRegister(List<String> projectRegisterIdList)
    {
        return Util.blank.isNotBlank(taskRegisterRepository.findByProjectIdIn(projectRegisterIdList));
    }

    @Override
    public Page<TaskRegister> listJson(List<String> deptIds, String search, String projectName, String taskRegisterName, String taskDateStart, String taskDateEnd,
                                       String userName, String status, Pageable pageable)
    {
        //生成查询条件
        StringBuilder condition = new StringBuilder();
        //查询条件：用户所能看到的部门的任务登记Id
        String taskRegisterIdStr = projectRegisterService.getProjectRegisterIdStrByDeptIds(deptIds);
        condition.append("projectId in ").append(taskRegisterIdStr).append(" and ");
        //查询条件：工程名称
        if (Util.blank.isNotBlank(projectName))
        {
            condition.append("projectName like '%").append(projectName.trim()).append("%' and ");
        }
        //查询条件：任务名称
        if (Util.blank.isNotBlank(taskRegisterName))
        {
            condition.append("taskRegisterName like '%").append(taskRegisterName.trim()).append("%' and ");
        }
        //查询条件：委托日期-开始
        if (Util.blank.isNotBlank(taskDateStart))
        {
            condition.append("taskDateStart >= '").append(taskDateStart).append(" 00:00:00' and ");
        }
        //查询条件：委托日期-结束
        if (Util.blank.isNotBlank(taskDateEnd))
        {
            condition.append("taskDateEnd <= '").append(taskDateEnd).append(" 23:59:59' and ");
        }
        //查询条件：检测人名称
        if (Util.blank.isNotBlank(userName))
        {
            condition.append("userNames like '%").append(userName.trim()).append("%' and ");
        }
        //查询条件：任务状态
        if (Util.blank.isNotBlank(status))
        {
            condition.append("status = '").append(status).append("' and ");
        }
        return fuzzySearch(search, pageable, condition.toString(), null, null);
    }

    @Override
    public List<TaskRegister> findByProjectId(String projectId)
    {
        return taskRegisterRepository.findByProjectId(projectId);
    }

    @Override
    public List<TaskRegister> findAllByProjectIdList(List<String> projectIdList)
    {
        return taskRegisterRepository.findByProjectIdIn(projectIdList);
    }

    @Override
    public List<TaskRegister> findByProjectIdAndTaskRegisterName(String projectId, String taskRegisterName) {
        return taskRegisterRepository.findByProjectIdAndTaskRegisterNameLike(projectId,taskRegisterName, Constant.operate.YES);
    }

    @Override
    public TaskRegister findById(String id) {
        return this.taskRegisterRepository.findById(id).orElse(null);
    }

    @Override
    public Page<TaskRegister> listByUserIdAndStatus(String userId, String status, Pageable pageable)
    {
        return taskRegisterRepository.findByUserIdLikeAndStatusOrderByTaskDateStartAsc(userId, status, Constant.operate.YES, pageable);
    }

    @Override
    public void deleteByProjectRegisterIds(List<String> projectIds) {
        this.taskRegisterRepository.deleteByProjectRegisterIds(projectIds);
        // 删除关联记录表
        this.recordReviewService.deleteByProjectRegisterIds(projectIds);
    }
}
