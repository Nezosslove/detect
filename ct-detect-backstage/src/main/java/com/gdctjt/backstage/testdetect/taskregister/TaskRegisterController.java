package com.gdctjt.backstage.testdetect.taskregister;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.config.ExcelExportStylerColor;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfo;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.IBridgeInfoService;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUserVO;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.backstage.testdetect.instrument.InstrumentExcelForm;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.Collator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author houxiaohui
 * @date 2022/8/16 13:40
 */
@Validated
@RestController
@RequestMapping("/taskregister")
@AllArgsConstructor
@Api(value = "app任务登记模块",tags = "app任务登记模块")
public class TaskRegisterController extends BackController<TaskRegister>
{
    private final ITaskRegisterService taskRegisterService;
    private final IRecordReviewService recordReviewService;
    private final IProjectRegisterService projectRegisterService;
    private final IUserService userService;
    private final IBridgeInfoService bridgeInfoService;
    private final IDetectUserService detectUserService;
    private final IRecordUserService recordUserService;
    private final IReviewUserService reviewUserService;
    private final IRecordReviewTableService recordReviewTableService;



    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
            @ApiImplicitParam(name = "projectName", value = "项目名称"),
            @ApiImplicitParam(name = "taskRegisterName", value = "任务名称"),
            @ApiImplicitParam(name = "taskDateStart", value = "任务日期-起"),
            @ApiImplicitParam(name = "taskDateEnd", value = "任务日期-止"),
            @ApiImplicitParam(name = "userName", value = "指派检测人"),
            @ApiImplicitParam(name = "status", value = "任务完成状态")})
    public RestPageResult listJson(String search, String projectName, String taskRegisterName, String taskDateStart, String taskDateEnd,
                                   String userName, String status, GridPageInfo gridPageInfo)
    {
//        if(Util.blank.isBlank(userName))
//        {
//            userName = getOriginalUserName();
//        }
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("taskDateStart");
            gridPageInfo.setDirection(Constant.sortDirection.ASC);
        }
        Page<TaskRegister> page = taskRegisterService.listJson(getDeptIds(), search, projectName, taskRegisterName, taskDateStart, taskDateEnd, userName, status, buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/listTaskRegister")
    @ApiOperation(value = "查询项目下的任务列表")
    public RestResult listTaskRegister(String projectId,String taskRegisterName)
    {
        List<TaskRegister> taskRegisterList = taskRegisterService.findByProjectIdAndTaskRegisterName(projectId,taskRegisterName);
        return toList(taskRegisterList);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        TaskRegister taskRegister = new TaskRegister();
        Map<String, Object> map = this.setParams();
        return toAddEditExt(taskRegister, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@RequestBody TaskRegister register)
    {
        TaskRegister taskRegister = taskRegisterService.saveOrUpdate(register);
        // 同步任务名称到试验检测表
        recordReviewService.updateTaskRegisterName(taskRegister.getId(),taskRegister.getTaskRegisterName());
        return toOpSuccess();
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult show(@NotBlank String id)
    {
        return edit(id);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult edit(@NotBlank String id)
    {
        // 注：使用getOne会导致数据字典不返回，getOne获取到的clazz对象不是TaskRegister
//        TaskRegister taskRegister = taskRegisterService.getOne(id);
        TaskRegister taskRegister = taskRegisterService.findById(id);
        Map<String, Object> map = this.setParams();
        BridgeInfoVO bridgeInfoVO = this.bridgeInfoService.findByTaskRegisterId(taskRegister.getId());
        map.put("bridgeInfoVO", bridgeInfoVO);
        return toAddEditExt(taskRegister, map);
    }


    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true, paramType = "query")})
    public RestResult remove(@NotBlank String ids)
    {
        List<String> idList = StrUtil.split(ids, ',');
        // T023144 任务登记优化，去除删除限制条件
//        if(recordReviewService.isExistRecordReview(idList))
//        {
//            return toOpFailure("任务已关联记录表，不能删除。");
//        }
        taskRegisterService.removeByIds(ids);
        return toOpSuccess();
    }

    /**
     * 在选择任务的时候，显示满足以下条件的任务：
     * （1）指派的检测人含有我的任务。
     * （2）任务完成状态=未完成。
     * （3）按任务日期的开始日期进行升序排序。
     * @author leiyunhong
     * @date 2023-02-15 13:55:47
     * @param
     */
    @GetMapping(value = "/listDetectTask")
    @ApiOperation(value = "实验检测-任务列表")
    @ApiImplicitParams({})
    public RestPageResult listDetectTask(GridPageInfo gridPageInfo)
    {
        Page<TaskRegister> taskRegisterPage = taskRegisterService.listByUserIdAndStatus(this.getUserId(), DetectConstant.TASK_REGISTER_STATUS_NOTCOMPLETE, buildPageRequest(gridPageInfo));
        return toList(taskRegisterPage);
    }

    /**
     * APP提交完成
     * @author qianxinghui
     * @date 2023-02-22 13:55:47
     * @param
     */
    @Ignore
    @GetMapping(value = "/updateStatus")
    @ApiOperation(value = "提交完成")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult updateStatus(@NotBlank String id)
    {
        TaskRegister taskRegister = taskRegisterService.findById(id);
        List<RecordReview> recordReviewList = this.recordReviewService.findByTaskRegisterId(id);
        List<String> recordReviewIdList = recordReviewList.stream().map(RecordReview::getId).collect(Collectors.toList());
        List<RecordReviewTable> recordReviewTableList =  recordReviewTableService.findByRecordReviewIdIn(recordReviewIdList);
        boolean flag = true;
        for(RecordReviewTable recordReviewTable:recordReviewTableList)
        {
            DetectUserVO detectUser = this.detectUserService.getByBusKey(recordReviewTable.getObjId());
            RecordUserVO recordUser = this.recordUserService.getByBusKey(recordReviewTable.getObjId());
            ReviewUserVO reviewUser = this.reviewUserService.getByBusKey(recordReviewTable.getObjId());
            if(Util.blank.isBlank(detectUser.getDetectUserList())||Util.blank.isBlank(recordUser.getRecordUser())||Util.blank.isBlank(reviewUser.getReviewUser()))
            {
                flag = false;
                return new RestResult(RestCode.FAILURE.getCode(), "请先完成该任务所有记录表的填写与签名");
            }
        }
        if(flag)
        {
            if(Util.blank.isNotBlank(taskRegister))
            {
                taskRegister.setStatus(DetectConstant.TASK_REGISTER_STATUS_COMPLETED);
                taskRegisterService.saveOrUpdate(taskRegister);
            }
        }
        return toAddEdit(taskRegister);
    }

    @PostMapping(value = "/importTask")
    @ApiOperation(value = "导入任务")
    @ApiImplicitParams({@ApiImplicitParam(name = "projectId", value = "项目登记Id", required = true),
            @ApiImplicitParam(name = "projectName", value = "项目登记的工程名称", required = true)})
    public RestResult importTask(@NotBlank @RequestParam(value = "projectId")String projectId, @NotBlank @RequestParam(value = "projectName")String projectName, MultipartFile multipartFile)
    {
        ImportResultVo importResultVo = this.taskRegisterService.importTaskExcel(projectId, projectName, multipartFile);
        if(Util.blank.isNotBlank(importResultVo.getFailMsg()))
        {
            return new RestResult(RestCode.CUSTOM_ERROR.getCode(), importResultVo.getFailMsg(), importResultVo);
        }
        else if(Util.blank.isNotBlank(importResultVo.getFailNum()) && importResultVo.getFailNum() != 0)
        {
            return new RestResult(RestCode.CUSTOM_ERROR.getCode(), "操作失败", importResultVo);
        }
        else
        {
            return toOp(importResultVo);
        }
    }

    @PostMapping(value = "/web/save")
    @ApiOperation(value = "web-保存")
    public RestResult saveWeb(@RequestBody TaskRegisterVO taskRegisterVO)
    {
        try
        {
            TaskRegister taskRegister = taskRegisterService.saveOrUpdate(taskRegisterVO.getTaskRegister());
            // 保存桥梁基本信息
            this.bridgeInfoService.saveBridgeInfo(taskRegister.getId(), taskRegisterVO.getBridgeInfoVO());
            // 同步任务名称到试验检测表
            recordReviewService.updateTaskRegisterName(taskRegister.getId(),taskRegister.getTaskRegisterName());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return toOpSuccess();
    }

    @PostMapping(value = "/importBridge")
    @ApiOperation(value = "导入桥梁基本信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "taskRegisterId", value = "任务登记id", required = false)})
    public RestResult importBridge(String taskRegisterId, MultipartFile multipartFile)
    {
        Map<String, Object> map = new HashMap<>();
        BridgeInfoVO bridgeInfoVO = this.bridgeInfoService.importBridgeExcel(taskRegisterId, multipartFile);
        if(Util.blank.isNotBlank(bridgeInfoVO))
        {
            map.put("bridgeInfoVO", bridgeInfoVO);
        }
        // 如果导入的内容格式与导入模板不符，则不导入，提示：导入格式有误，请按【导出】的表格格式进行导入
        else
        {
            return toOpFailure("导入格式有误，请按【导出】的表格格式进行导入");
        }
        return toOpExt(map);
    }

    @PostMapping("/exportBridge")
    @ApiOperation(value = "导出桥梁基本信息")
    @ApiImplicitParams({@ApiImplicitParam(name = "bridgeInfoId", value = "桥梁基本信息id", required = true)})
    public ResponseEntity<byte[]> export(String bridgeInfoId) throws IOException
    {
        String exprotFileName = "桥梁基本状况";
        Workbook workbook = this.bridgeInfoService.exportBridge(bridgeInfoId, exprotFileName);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        workbook.write(os);
        byte[] b = os.toByteArray();
        String fileName = URLEncoder.encode(exprotFileName + DateUtil.format(DateUtil.date(), "yyyyMMdd-HHmmss") + ".xlsx", "UTF-8");
        HttpHeaders headers = new HttpHeaders();
        // 桥梁基本信息
        headers.add("filename", fileName);
        List<String> exposeHeaders = new ArrayList<>();
        exposeHeaders.add("filename");
        headers.setAccessControlExposeHeaders(exposeHeaders);
        HttpStatus httpStatus = HttpStatus.OK;
        return new ResponseEntity<>(b, headers, httpStatus);
    }

    /**
      * 设置项目list、用户list
      * @author: yekuncai
      * @date: 2023/2/22 15:04
      * @return:
      */
    private Map<String, Object> setParams()
    {
        Map<String, Object> map = new HashMap<>();
        // 用户所能选择的项目
        List<ProjectRegister> projectRegisterList = this.projectRegisterService.findAllByRangDeptIdList(this.getDeptIds());
        // 按委托日期降序
        projectRegisterList = projectRegisterList.stream().sorted(Comparator.comparing(ProjectRegister::getTrustDate).reversed()).collect(Collectors.toList());
        map.put("projectRegisterList", projectRegisterList);

        // 系统用户list，按姓名升序
        List<User> userList = this.userService.findAll();
        Comparator comparator = Collator.getInstance(Locale.CHINA);
        Collections.sort(userList, (user1, user2) -> {
            return comparator.compare(user1.getUsername(), user2.getUsername());
        });
        map.put("userList", userList);
        return map;
    }
}
