package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.BackService;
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
        return Util.blank.isNotBlank(taskRegisterRepository.findByProjectRegisterIdIn(projectRegisterIdList));
    }

    @Override
    public Page<TaskRegister> listJson(String search, String projectRegisterId, Pageable pageable)
    {
        //生成查询条件
        StringBuilder condition = new StringBuilder();
        condition.append("projectRegisterId = '").append(projectRegisterId).append("' and ");
        Page<TaskRegister> page = fuzzySearch(search, pageable, condition.toString(), null, null);
        return page;
    }

    @Override
    public List<TaskRegister> findByProjectRegisterId(String projectRegisterId)
    {
        return taskRegisterRepository.findByProjectRegisterId(projectRegisterId);
    }
}
