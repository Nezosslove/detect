package com.gdctjt.backstage.testdetect.projectregisterdept;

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
public class ProjectRegisterDeptService extends BackService<ProjectRegisterDept> implements IProjectRegisterDeptService
{
    private final ProjectRegisterDeptRepository projectRegisterDeptRepository;

    @Override
    @Transactional
    public void removeByProjectId(String projectId)
    {
        projectRegisterDeptRepository.removeByProjectId(projectId);
    }

    @Override
    public void removeByProjectRegisterIdIn(List<String> projectRegisterIdList)
    {
        projectRegisterDeptRepository.removeByProjectIdIn(projectRegisterIdList);
    }

    @Override
    @Transactional
    public void saveAll(List<ProjectRegisterDept> projectRegisterDeptList)
    {
        projectRegisterDeptRepository.saveAll(projectRegisterDeptList);
    }

    @Override
    public Map<String, String> getProjcetRegisterDeptInfo(String projectId)
    {
        List<ProjectRegisterDept> projectRegisterDeptList = projectRegisterDeptRepository.findByProjectId(projectId);
        Map<String, String> map = new HashMap<>();
        String deptIds = projectRegisterDeptList.stream().map(ProjectRegisterDept::getDeptId).collect(Collectors.joining(Util.str.COMMA));
        String deptNames = projectRegisterDeptList.stream().map(ProjectRegisterDept::getDeptName).collect(Collectors.joining(Util.str.COMMA));
        map.put("deptIds", deptIds);
        map.put("deptNames", deptNames);
        return map;
    }

    @Override
    public List<String> findByDeptIdIn(List<String> deptIdList)
    {
        return projectRegisterDeptRepository.findByDeptIdIn(deptIdList, Constant.operate.YES);
    }

    @Override
    public Map<String, List<ProjectRegisterDept>> getProjectRegisterIdEntityList(List<String> projectIdList)
    {
        List<ProjectRegisterDept> projectRegisterDeptList = projectRegisterDeptRepository.findByProjectIdIn(projectIdList);
        //任务Id分组
        Map<String, List<ProjectRegisterDept>> map = projectRegisterDeptList.stream().collect(Collectors.groupingBy(ProjectRegisterDept::getProjectId));
        return map;
    }

    @Override
    public void updateTaskRegisterName(String deptId, String deptName) {
        if(Util.blank.isNotBlank(deptId))
        {
            projectRegisterDeptRepository.updateTaskRegisterName(deptId, deptName);
        }
    }
}
