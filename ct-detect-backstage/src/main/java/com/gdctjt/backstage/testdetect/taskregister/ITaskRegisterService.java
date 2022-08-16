package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.core.service.IBackService;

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
}
