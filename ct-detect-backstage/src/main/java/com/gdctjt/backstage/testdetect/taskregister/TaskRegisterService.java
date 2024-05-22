package com.gdctjt.backstage.testdetect.taskregister;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class TaskRegisterService extends BackService<TaskRegister> implements ITaskRegisterService
{
    private final TaskRegisterRepository taskRegisterRepository;
    private final IProjectRegisterService projectRegisterService;
    private final IRecordReviewService recordReviewService;
    private final IDictionaryService dictionaryService;
    private final IUserService userService;

    @Override
    public List<TaskRegister> findByIdIn(List<String> idList)
    {
        return taskRegisterRepository.findByIdIn(idList);
    }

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

    @Override
    public List<TaskRegisterExcelForm> getExcelFormByProjectId(String projectId) {
        List<TaskRegisterExcelForm> excelFormList = new ArrayList<>();
        // 数据字典
        Map<String, String> taskRegisterStatusMap = this.dictionaryService.getMapByValue("taskRegisterStatus");
        Map<String, String> isBridgeDetectMap = this.dictionaryService.getMapByValue("isBridgeDetect");
        // 任务数据
        List<TaskRegister> list = this.taskRegisterRepository.findByProjectId(projectId);
        for (TaskRegister taskRegister : list) {
            TaskRegisterExcelForm excelForm = new TaskRegisterExcelForm();
            BeanUtil.copyProperties(taskRegister, excelForm);
            // 设置任务日期
            if (BaseUtils.blank.isNotBlank(taskRegister.getTaskDateStart()) && BaseUtils.blank.isNotBlank(taskRegister.getTaskDateEnd())) {
                excelForm.setTaskDate(DateUtil.formatDate(taskRegister.getTaskDateStart())+"至"+DateUtil.formatDate(taskRegister.getTaskDateEnd()));
            }
            // 匹配数据字典
            excelForm.setStatus(taskRegisterStatusMap.getOrDefault(taskRegister.getStatus(), ""));
            excelForm.setIsBridgeDetect(isBridgeDetectMap.getOrDefault(taskRegister.getIsBridgeDetect(), ""));
            excelFormList.add(excelForm);
        }
        return excelFormList;
    }

    @Override
    public List<TaskRegister> findByUserIdAndStatus(String userId, String status)
    {
        if(Util.blank.isNotBlank(status))
        {
            return this.taskRegisterRepository.findByUserIdsLikeAndStatusAndDelFlagOrderByTaskDateStartAsc("%" + userId + "%", status,Constant.operate.YES);
        }
        else
        {
            return this.taskRegisterRepository.findByUserIdsLikeAndDelFlagOrderByTaskDateStartAsc("%" + userId + "%",Constant.operate.YES);
        }
    }

    @Override
    public List<TaskRegister> findByUserIdAndStatusAndSearch(String userId, String status, String search)
    {
        if(Util.blank.isNotBlank(status))
        {
            if(Util.blank.isNotBlank(search))
            {
                return this.taskRegisterRepository.findByUserIdsLikeAndStatusAndProjectNameLikeOrTaskRegisterNameLikeOrderByTaskDateStartAsc("%" + userId + "%", status,"%" + search + "%","%" + search + "%",Constant.operate.YES);
            }
            else
            {
                return this.taskRegisterRepository.findByUserIdsLikeAndStatusAndDelFlagOrderByTaskDateStartAsc("%" + userId + "%", status,Constant.operate.YES);
            }
        }
        else
        {
            if(Util.blank.isNotBlank(search))
            {
                return this.taskRegisterRepository.findByUserIdsLikeAndProjectNameLikeOrTaskRegisterNameLikeOrderByTaskDateStartAsc("%" + userId + "%","%" + search + "%","%" + search + "%",Constant.operate.YES);
            }
            else
            {
                return this.taskRegisterRepository.findByUserIdsLikeAndDelFlagOrderByTaskDateStartAsc("%" + userId + "%",Constant.operate.YES);
            }
        }
    }

    @Override
    public List<TaskRegister> findByYear(String year)
    {
        String yearStart = year+"";
        String yearEnd = year+"";
        return this.taskRegisterRepository.findByTaskDateStartAndDelFlag(yearStart,yearEnd,Constant.operate.YES);
    }

    @Override
    public ImportResultVo importTaskExcel(String projectId, String projectName, MultipartFile multipartFile)
    {
        //导入结果汇总
        ImportResultVo importResultVo = new ImportResultVo();
        // lineList是获取到的每一行的值(每个list里面包含了一行所有列的数据)
        List<List<Object>> lineList = new ArrayList<>();
        try
        {
            lineList = ExcelUtils.readExcel(ExcelInUtils.getWorkbookFromExcel(multipartFile), 0);
            /**
             * 导入规则：
             * 一次上传逐条导入。在导入之前，
             * 先检查上传的数据文件是否符合导入模板格式。如果不符合，则提示：导入格式有误，请按【项目管理】模块【导出任务】的表格格式进行导入。
             * 再检查导入文件中任务名称是否有重复，如果有重复，则不导入并提示：导入文件中有重复的任务名称。
             * 如果任务名称无重复，则开始导入，一行数据中：
             * （1）如果一行数据中，必填项都不为空，并且是否桥梁检测为是或者否，任务日期为日期范围，指派的检测人/记录人/复核人在系统里都存在，任务完成状态为未完成或已完成。则可进行导入，
             * （1.1）如果任务名称在系统中已存在，则更新该数据，导入结果的更新数+1。
             * （1.2）如果任务名称不存在，则新增一条数据，导入结果的新增数+1。
             * （2）如果一行数据中，有的必填项为空，则不导入，失败原因=必填项不能为空。
             * （3）如果一行数据中，是否桥梁检测为其他值，则不导入，失败原因=是否桥梁检测格式不符。
             * （4）如果一行数据中，指派的检测人/记录人/复核人在系统里有的人不存在，则不导入，失败原因=张三在系统中不存在。张三是指姓名。
             * （5）如果一行数据中，任务完成状态为其他值，则不导入，失败原因=任务完成状态格式不符。
             * （6）如果一行数据导入失败，则导入结果提示的失败数量+1。
             */
            if(BaseUtils.blank.isBlank(lineList) || lineList.size() == 1)
            {
                importResultVo.setFailMsg(ImportResultVo.FAIL_MSG_ERROR);
            }
            else if(BaseUtils.blank.isNotBlank(lineList) && lineList.get(0).size() != 7)
            {
                importResultVo.setFailMsg(ImportResultVo.FAIL_MSG_ERROR);
            }
            // 从第二行开始，属于具体的任务内容
            else if(BaseUtils.blank.isNotBlank(lineList) && lineList.size() >= 2)
            {
                boolean isImportFlag = true;
                // 第一次获取用户姓名
                Set<String> taskRegisterNameSet = new HashSet<>();
                List<String> userNameList = new ArrayList<>();
                for(int len=1; len < lineList.size(); len++)
                {
                    List<Object> columnList = lineList.get(len);
                    // 第4列：任务名称（必填）
                    String taskRegisterName = this.parseObjectToString(columnList.get(0));
                    // 导入文件中有重复的任务名称
                    if(taskRegisterNameSet.contains(taskRegisterName))
                    {
                        isImportFlag = false;
                        break;
                    }
                    else
                    {
                        taskRegisterNameSet.add(taskRegisterName);
                    }

                    // 第4列：指派的检测人（必填）
                    // 第5列：指派的记录人
                    // 第6列：指派的复核人
                    userNameList.addAll(Arrays.asList(this.parseObjectToString(columnList.get(3)).replaceAll("，", ",").split(",")));
                    userNameList.addAll(Arrays.asList(this.parseObjectToString(columnList.get(4)).replaceAll("，", ",").split(",")));
                    userNameList.addAll(Arrays.asList(this.parseObjectToString(columnList.get(5)).replaceAll("，", ",").split(",")));
                }
                if(isImportFlag)
                {
                    //导入失败行号和原因列表
                    List<ImportResult> resultList = new ArrayList<>();
                    // 已有的任务list
                    List<TaskRegister> taskRegisterList = this.taskRegisterRepository.findByProjectId(projectId);
                    Map<String, TaskRegister> taskRegisterNameAndTaskRegisterMap = new HashMap<>();
                    for (TaskRegister taskRegister : taskRegisterList)
                    {
                        taskRegisterNameAndTaskRegisterMap.put(taskRegister.getTaskRegisterName(), taskRegister);
                    }
                    // 系统用户
                    List<User> userList = this.userService.findByUsernameIn(userNameList);
                    Map<String, String> userNameAndUserIdMap = new HashMap<>();
                    for (User user : userList)
                    {
                        userNameAndUserIdMap.put(user.getUsername(), user.getId());
                    }

                    // 遍历表格数据
                    int addNum = 0;
                    int updateNum = 0;
                    int failNum = 0;
                    for(int len=1; len < lineList.size(); len++)
                    {
                        ImportResult importResult = new ImportResult();
                        importResult.setLineNo(len + 1);
                        TaskRegister taskRegister = new TaskRegister();

                        List<Object> columnList = lineList.get(len);
                        // 第1列：任务名称（必填）
                        String taskRegisterName = this.parseObjectToString(columnList.get(0));
                        // 第2列：是否桥梁检测（必填）
                        String isBridgeDetect = this.parseObjectToString(columnList.get(1));
                        // 第3列：任务日期（必填），格式：2023-02-08至2023-02-08
                        String taskDateStr = this.parseObjectToString(columnList.get(2));
                        // 第4列：指派的检测人（必填）
                        String userNames = this.parseObjectToString(columnList.get(3));
                        userNames = userNames.replaceAll("，", ",");
                        // 第5列：指派的记录人
                        String recordUserName = this.parseObjectToString(columnList.get(4));
                        recordUserName = recordUserName.replaceAll("，", ",");
                        // 第6列：指派的复核人
                        String reviewUserName = this.parseObjectToString(columnList.get(5));
                        reviewUserName = reviewUserName.replaceAll("，", ",");
                        // 第7列：任务完成状态（必填）
                        String status = this.parseObjectToString(columnList.get(6));
                        // 判断是否符合导入条件
                        if(BaseUtils.blank.isBlank(taskRegisterName) || BaseUtils.blank.isBlank(isBridgeDetect) || BaseUtils.blank.isBlank(taskDateStr)
                            || BaseUtils.blank.isBlank(userNames) || BaseUtils.blank.isBlank(status))
                        {
                            importResult.setFailReason(ImportResult.FAIL_REASON_EMPTY);
                            resultList.add(importResult);
                            failNum++;
                            continue;
                        }
                        else if(!ImportResult.YES.equals(isBridgeDetect) && !ImportResult.NO.equals(isBridgeDetect))
                        {
                            importResult.setFailReason(ImportResult.FAIL_REASON_IS_NOT_BRIDGE_DETECT);
                            resultList.add(importResult);
                            failNum++;
                            continue;
                        }
                        else if(!taskDateStr.contains("至"))
                        {
                            importResult.setFailReason(ImportResult.FAIL_REASON_TASK_DATE);
                            resultList.add(importResult);
                            failNum++;
                            continue;
                        }
                        else if(!ImportResult.TASK_REGISTER_STATUS_NOTCOMPLETE.equals(status) && !ImportResult.TASK_REGISTER_STATUS_COMPLETED.equals(status))
                        {
                            importResult.setFailReason(ImportResult.FAIL_REASON_STATUS);
                            resultList.add(importResult);
                            failNum++;
                            continue;
                        }

                        // 任务名称
                        if (taskRegisterNameAndTaskRegisterMap.containsKey(taskRegisterName))
                        {
                            TaskRegister taskRegisterOld = taskRegisterNameAndTaskRegisterMap.get(taskRegisterName);
                            BeanUtil.copyProperties(taskRegisterOld, taskRegister);
                            updateNum++;
                        }
                        else
                        {
                            taskRegister.setProjectId(projectId);
                            taskRegister.setProjectName(projectName);
                            taskRegister.setTaskRegisterName(taskRegisterName);
                            addNum++;
                        }

                        // 是否桥梁检测
                        if(ImportResult.YES.equals(isBridgeDetect))
                        {
                            taskRegister.setIsBridgeDetect(Constant.operate.YES);
                        }
                        else
                        {
                            taskRegister.setIsBridgeDetect(Constant.operate.No);
                        }

                        // 任务日期
                        String[] taskDateArr = taskDateStr.split("至");
                        DateTime taskDateStart = DateUtil.parse(taskDateArr[0]);
                        taskRegister.setTaskDateStart(taskDateStart);
                        DateTime taskDateEnd = DateUtil.parse(taskDateArr[1]);
                        taskRegister.setTaskDateEnd(taskDateEnd);

                        Map<String, String> userNamesAndUserIdsMap = new HashMap<>();
                        // 指派的检测人
                        taskRegister.setUserNames(userNames);
                        this.getUserIds(userNameAndUserIdMap, userNames, userNamesAndUserIdsMap);
                        taskRegister.setUserIds(userNamesAndUserIdsMap.get(userNames));

                        // 指派的记录人
                        taskRegister.setRecordUserName(recordUserName);
                        if(Util.blank.isNotBlank(recordUserName))
                        {
                            this.getUserIds(userNameAndUserIdMap, recordUserName, userNamesAndUserIdsMap);
                        }
                        // 指派的复核人
                        taskRegister.setReviewUserName(reviewUserName);
                        if(Util.blank.isNotBlank(reviewUserName))
                        {
                            this.getUserIds(userNameAndUserIdMap, reviewUserName, userNamesAndUserIdsMap);
                        }
                        if(userNamesAndUserIdsMap.containsKey("userNameNotExist"))
                        {
                            importResult.setFailReason(userNamesAndUserIdsMap.get("userNameNotExist") + ImportResult.FAIL_REASON_USER_NAME_NOT_EXIST);
                            resultList.add(importResult);
                            failNum++;
                            continue;
                        }
                        taskRegister.setRecordUserId(userNamesAndUserIdsMap.get(recordUserName));
                        taskRegister.setReviewUserId(userNamesAndUserIdsMap.get(reviewUserName));

                        // 任务完成状态
                        if(ImportResult.TASK_REGISTER_STATUS_NOTCOMPLETE.equals(status))
                        {
                            taskRegister.setStatus(DetectConstant.TASK_REGISTER_STATUS_NOTCOMPLETE);
                        }
                        else if(ImportResult.TASK_REGISTER_STATUS_COMPLETED.equals(status))
                        {
                            taskRegister.setStatus(DetectConstant.TASK_REGISTER_STATUS_COMPLETED);
                        }
                        this.saveOrUpdate(taskRegister);
                    }
                    importResultVo.setImportResultList(resultList);
                    importResultVo.setAddNum(addNum);
                    importResultVo.setUpdateNum(updateNum);
                    importResultVo.setFailNum(failNum);
                }
                else
                {
                    importResultVo.setFailMsg(ImportResultVo.FAIL_MSG_TASK_EXIST);
                }
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return importResultVo;
    }

    @Override
    public void updateProjectName(String projectId, String projectName) {
        if(Util.blank.isNotBlank(projectId))
        {
            taskRegisterRepository.updateProjectName(projectId, projectName);
        }
    }

    /**
     * string转date
     * @author: yekuncai
     * @date: 2023/2/20 15:55
     * @param dateStr
     * @return:
     */
    private Date parseDate(String dateStr)
    {
        try
        {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            if(dateStr.contains("-"))
            {
                return sdf.parse(dateStr);
            }
            else if(dateStr.contains("."))
            {
                sdf = new SimpleDateFormat("yyyy.MM.dd");
                return sdf.parse(dateStr);
            }
        }
        catch (ParseException e)
        {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * 将object转为string
     * 如果是/、空字符串、null，则返回""
     * @author: yekuncai
     * @date: 2023/2/21 9:14
     * @param object
     * @return:
     */
    private String parseObjectToString(Object object)
    {
        String str = String.valueOf(object);
        if("/".equals(str) || BaseUtils.blank.isBlank(str) || "null".equals(str))
        {
            return "";
        }
        else
        {
            return str;
        }
    }

    /** 
      * 获取存在以及不存在的系统用户
      * @author: yekuncai
      * @date: 2023/2/24 14:20
      * @param userNameAndUserIdMap
      * @param userNames
      * @return:
      */
    private void getUserIds(Map<String, String> userNameAndUserIdMap, String userNames, Map<String, String> userNamesAndUserIdsMap)
    {
        String[] userNameArr = userNames.split(",");
        String userIds = "";
        Set<String> userNameSet = new HashSet<>();
        for (String userName : userNameArr)
        {
            if(userNameAndUserIdMap.containsKey(userName))
            {
                userIds += userNameAndUserIdMap.get(userName) + ",";
            }
            else
            {
                userNameSet.add(userName);
            }
        }
        if(BaseUtils.blank.isNotBlank(userIds))
        {
            userIds = userIds.substring(0, userIds.length() - 1);
            userNamesAndUserIdsMap.put(userNames, userIds);
        }
        if(BaseUtils.blank.isNotBlank(userNameSet))
        {
            String userNameNotExist = userNamesAndUserIdsMap.get("userNameNotExist");
            if(BaseUtils.blank.isBlank(userNameNotExist))
            {
                userNameNotExist = userNameSet.stream().collect(Collectors.joining(","));
            }
            else
            {
                userNameNotExist += "," + userNameSet.stream().collect(Collectors.joining(","));
            }
            userNamesAndUserIdsMap.put("userNameNotExist", userNameNotExist);
        }
    }

}
