package com.gdctjt.backstage.testdetect.taskregisterdept;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/6/9 9:13
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class TaskRegisterDeptService extends BackService<TaskRegisterDept> implements ITaskRegisterDeptService
{
    private final TaskRegisterDeptRepository taskRegisterDeptRepository;

    @Override
    @Transactional
    public void removeByTaskRegisterId(String taskRegisterId)
    {
        taskRegisterDeptRepository.removeByTaskRegisterId(taskRegisterId);
    }

    @Override
    public void removeByTaskRegisterIdIn(List<String> taskRegisterIdList)
    {
        taskRegisterDeptRepository.removeByTaskRegisterIdIn(taskRegisterIdList);
    }

    @Override
    @Transactional
    public void saveAll(List<TaskRegisterDept> taskRegisterDeptList)
    {
        taskRegisterDeptRepository.saveAll(taskRegisterDeptList);
    }

    @Override
    public Map<String, String> getTaskRegisterDeptInfo(String taskRegisterId)
    {
        List<TaskRegisterDept> taskRegisterDeptList = taskRegisterDeptRepository.findByTaskRegisterId(taskRegisterId);
        Map<String, String> map = new HashMap<>();
        String deptIds = taskRegisterDeptList.stream().map(TaskRegisterDept::getDeptId).collect(Collectors.joining(Util.str.COMMA));
        String deptNames = taskRegisterDeptList.stream().map(TaskRegisterDept::getDeptName).collect(Collectors.joining(Util.str.COMMA));
        map.put("deptIds", deptIds);
        map.put("deptNames", deptNames);
        return map;
    }

    @Override
    public List<String> findByDeptIdIn(List<String> deptIdList)
    {
        return taskRegisterDeptRepository.findByDeptIdIn(deptIdList, Constant.operate.YES);
    }

    @Override
    public Map<String, List<TaskRegisterDept>> getTaskRegisterIdEntityList(List<String> taskRegisterIdList)
    {
        List<TaskRegisterDept> taskRegisterDeptList = taskRegisterDeptRepository.findByTaskRegisterIdIn(taskRegisterIdList);
        //任务Id分组
        Map<String, List<TaskRegisterDept>> map = taskRegisterDeptList.stream().collect(Collectors.groupingBy(TaskRegisterDept::getTaskRegisterId));
        return map;
    }
}
