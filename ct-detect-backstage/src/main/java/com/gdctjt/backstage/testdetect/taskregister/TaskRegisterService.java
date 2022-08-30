package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.BackService;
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

    @Override
    public boolean isExistTaskRegister(List<String> projectRegisterIdList)
    {
        return Util.blank.isNotBlank(taskRegisterRepository.findByProjectIdIn(projectRegisterIdList));
    }

    @Override
    public Page<TaskRegister> listJson(String search, String projectId, Pageable pageable)
    {
        //生成查询条件
        StringBuilder condition = new StringBuilder();
        condition.append("projectId = '").append(projectId).append("' and ");
        Page<TaskRegister> page = fuzzySearch(search, pageable, condition.toString(), null, null);
        return page;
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
}
