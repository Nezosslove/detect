package com.gdctjt.backstage.testdetect.offlinedetect;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.util.ClassUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.basicdata.companyinfo.CompanyInfo;
import com.gdctjt.backstage.basicdata.companyinfo.ICompanyInfoService;
import com.gdctjt.backstage.core.constant.BusinessTableEnum;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.IRecordChartConfigService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.RecordChartConfig;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.ITableCodeService;
import com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode.TableCode;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.DetectUser;
import com.gdctjt.backstage.testdetect.businesstable.detectuser.IDetectUserService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.RecordReviewTable;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import com.gdctjt.backstage.testdetect.common.CommonService;
import com.gdctjt.backstage.testdetect.componentmanager.IComponentManagerService;
import com.gdctjt.backstage.testdetect.diseasetype.IDiseaseTypeService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.backstage.testdetect.recordreview.RecordReview;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.BackEntity;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.repository.IBaseRepository;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 离线检测controller
 * @author leiyunhong
 * @date 2022-08-29 14:29:14
 */
@Validated
@RestController
@RequestMapping("/offlinedetect")
@AllArgsConstructor
@Api(value = "app离线检测模块", tags = "app离线检测模块")
public class offlineDetectController extends BackController<ProjectRegister>
{
    private final IProjectRegisterService projectRegisterService;
    private final ITaskRegisterService taskRegisterService;
    private final IRecordReviewService recordReviewService;
    private final ICompanyInfoService companyInfoService;
    private final IRecordReviewTableService recordReviewTableService;
    private final IRecordChartConfigService recordChartConfigService;
    private final IInstrumentService instrumentService;
    private final IComponentManagerService componentManagerService;
    private final IDiseaseTypeService diseaseTypeService;
    private final IDeptService deptService;
    private final IRecordUserService recordUserService;
    private final IDetectUserService detectUserService;
    private final IReviewUserService reviewUserService;
    private final ITableCodeService tableCodeService;
    private final CommonService commonService;
    private final ApplicationContext applicationContext;

    @GetMapping(value = "/download")
    @ApiOperation(value = "下载数据")
    public RestResult download()
    {
        Map<String, Object> extMap = new HashMap<>();
        // 检测单位
        CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
        extMap.put("companyInfo", companyInfo);
        // 项目数据
        List<ProjectRegister> projectRegisterList = this.projectRegisterService.findAllByRangDeptIdList(this.getDeptIds());
        List<String> projectRegisterIdList = projectRegisterList.stream().map(ProjectRegister::getId).collect(Collectors.toList());
        extMap.put("projectRegisterList", projectRegisterList);
        // 任务数据
        List<TaskRegister> taskRegisterList = this.taskRegisterService.findAllByProjectIdList(projectRegisterIdList);
        extMap.put("taskRegisterList", taskRegisterList);
        // 记录表树
        List<ZtreeEntity> recordTabTree = recordReviewService.getTree(getUserId(), Constant.entity.NO, RecordChartConfig.OFFLINE_YES);
        extMap.put("recordTabTree", recordTabTree);
        // 记录表编号
        Map<String, List<String>> tableCodeListMap = new HashMap<>();
        List<RecordChartConfig> recordChartConfigList = recordChartConfigService.findByIsOffline(RecordChartConfig.OFFLINE_YES);
        List<String> recordChartConfigIdList = recordChartConfigList.stream().map(RecordChartConfig::getId).collect(Collectors.toList());
        List<TableCode> tableCodeList = tableCodeService.findByRecordChartConfigIdList(recordChartConfigIdList);
        if (Util.blank.isNotBlank(tableCodeList))
        {
            for (TableCode tableCode : tableCodeList)
            {
                List<String> list = tableCodeListMap.getOrDefault(tableCode.getRecordChartConfigId(), new ArrayList<>());
                list.add(tableCode.getTableCode());
                tableCodeListMap.put(tableCode.getRecordChartConfigId(), list);
            }
        }
        extMap.put("tableCodeListMap", tableCodeListMap);
        Map<String, RecordChartConfig> recordChartConfigShowMap = new HashMap<>();
        for (RecordChartConfig recordChartConfig : recordChartConfigList)
        {
            List<String> tableCodes = tableCodeListMap.getOrDefault(recordChartConfig.getId(), null);
            recordChartConfig.setTableCodeList(tableCodes);
            recordChartConfigShowMap.put(recordChartConfig.getId(), recordChartConfig);
        }
        extMap.put("recordChartConfigShowMap", recordChartConfigShowMap);
        // 表格类型
        Map<String, String> tableRecordTypeMap = new HashMap<>();
        // 记录表新增初始化数据
        Map<String, Object> tableCreateAddMap = new HashMap<>();
        // 获取所有页表类
        Set<Class<?>> classSet = ClassUtil.scanPackageBySuper(DetectConstant.BUSINESS_TABLE_PATH, BackEntity.class);
        Map<String, Class<?>> classMap = classSet.stream().collect(Collectors.toMap(c -> ClassUtil.getClassName(c, true), c -> c));
        for (RecordChartConfig recordChartConfig : recordChartConfigList)
        {
            tableRecordTypeMap.put(recordChartConfig.getId(), BusinessTableEnum.getEntityName(recordChartConfig.getTemplate()).toLowerCase());
            String entityName = BusinessTableEnum.getEntityName(recordChartConfig.getTemplate());
            Class<?> aClass = classMap.get(entityName);
            Object object = ReflectUtil.newInstance(aClass);
            // 初始化检测单位
            ReflectUtil.setFieldValue(object, "deptName", companyInfo.getCompanyName());
            // 设置表编号
            String tableCodes = commonService.getTableCodes(entityName);
            ReflectUtil.setFieldValue(object, "tableCodes", tableCodes);
            // 默认总页数
            ReflectUtil.setFieldValue(object, "totalPage", 1);
            // 默认第几页数
            ReflectUtil.setFieldValue(object, "pageNo", 1);
            tableCreateAddMap.put(recordChartConfig.getId(), object);
        }
        extMap.put("tableCreateAddMap", tableCreateAddMap);
        // 试验检测Id对应业务表Id的中间表
        RecordReviewTable recordReviewTable = new RecordReviewTable();
        extMap.put("recordReviewTable", recordReviewTable);
        // 员工信息
        List userTree = Convert.toList(this.deptService.getUserTree(null).get("list"));
        extMap.put("userTree", userTree);
        // 获取编号名称列表(形式：名称+编号)
        List<String> instrumentList = instrumentService.getInstrumentList();
        extMap.put("instrumentList", instrumentList);
        // 构件管理树
        List componentManagerTree = componentManagerService.getTree(null);
        extMap.put("componentManagerTree", componentManagerTree);
        // 病害类型树
        List diseaseTypeTree = diseaseTypeService.getTree(null);
        extMap.put("diseaseTypeTree", diseaseTypeTree);
        // 获取表格类型
        extMap.put("tableRecordTypeMap", tableRecordTypeMap);
        // 需要的数据字典
        Map<String, String> fieldNameAndDictValueMap = new HashMap<>();
        fieldNameAndDictValueMap.put("isOffline", "isOffline");
        return toOpExt(fieldNameAndDictValueMap, extMap);
    }

    @PostMapping(value = "/upload")
    @ApiOperation(value = "上传数据")
    public RestResult upload(@RequestBody OfflineDTO offlineDTO)
    {
        List<OfflineDetectUploadDTO> listJsonSaveList = offlineDTO.getListJsonSaveList();
        if (Util.blank.isBlank(listJsonSaveList))
        {
            return toOpSuccess();
        }
        // 获取所有页表类
        Set<Class<?>> classSet = ClassUtil.scanPackageBySuper(DetectConstant.BUSINESS_TABLE_PATH, BackEntity.class);
        Map<String, Class<?>> classMap = classSet.stream().collect(Collectors.toMap(c -> ClassUtil.getClassName(c, true), c -> c));
        for (OfflineDetectUploadDTO offlineDetectUploadDTO : listJsonSaveList)
        {
            // 实验检测信息
            RecordReview recordReview = new RecordReview();
            BeanUtil.copyProperties(offlineDetectUploadDTO, recordReview);
            recordReview.setUpdateBy(offlineDetectUploadDTO.getCreateBy());
            // 对应页表类
            String entityName = BusinessTableEnum.getEntityName(recordReview.getTemplate());
            Class<?> aClass = classMap.get(entityName);
            // 第一次创建：未完成检测
            recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_DETECT);
            recordReview = this.recordReviewService.saveOrUpdate(recordReview);
            // 记录页表信息
            List<Object> pageSaveList = offlineDetectUploadDTO.getPageSaveList();
            if (Util.blank.isNotBlank(pageSaveList))
            {
                List<Object> tableList = new ArrayList<>();
                for (Object object : pageSaveList)
                {
                    Object bean = BeanUtil.toBean(object, aClass);
                    tableList.add(bean);
                }
                // 获取主要仪器设备名称编号
                String equipmentNo = Util.reflect.getString(tableList.get(0), "equipmentNo");
                if (Util.blank.isNotBlank(equipmentNo))
                {
                    recordReview.setInstrumentCode(equipmentNo);
                }
                //改为首字母小写
                String beanName = StrUtil.lowerFirst(entityName) + "Service";
                BackService backService = (BackService) applicationContext.getBean(beanName);
                List<BackEntity> list = new ArrayList<>();
                for (Object o : tableList)
                {
                    BackEntity backEntity = (BackEntity) backService.saveOrUpdate(o);
                    list.add(backEntity);
                }
                // List<BackEntity> list = Convert.toList(BackEntity.class, backService.baseRepository.saveAll(tableList));
                this.recordReviewTableService.batchSave(recordReview.getId(), list.stream().map(BackEntity::getId)
                        .collect(Collectors.toList()), entityName);
            }
            // 记录人
            if (Util.blank.isNotBlank(offlineDetectUploadDTO.getSignRecordSaveList()))
            {
                // 去掉删除的签名
                List<RecordUser> recordUserList = offlineDetectUploadDTO.getSignRecordSaveList();
                if (Util.blank.isNotBlank(offlineDetectUploadDTO.getSignRecordRemoveList()))
                {
                    List<String> idList = offlineDetectUploadDTO.getSignRecordRemoveList().stream().map(RecordUser::getId).collect(Collectors.toList());
                    if (Util.blank.isNotBlank(idList))
                    {
                        recordUserList = recordUserList.stream().filter(r -> !idList.contains(r.getId())).collect(Collectors.toList());
                    }
                }
                if (Util.blank.isNotBlank(recordUserList))
                {
                    // 记录人签名后：未完成复核
                    recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_NOT_REVIEW);
                    this.recordUserService.saveAll(recordUserList);
                }
            }
            // 检测人
            if (Util.blank.isNotBlank(offlineDetectUploadDTO.getSignDetectSaveList()))
            {
                // 去掉删除的签名
                List<DetectUser> detectUserList = offlineDetectUploadDTO.getSignDetectSaveList();
                if (Util.blank.isNotBlank(offlineDetectUploadDTO.getSignDetectRemoveList()))
                {
                    List<String> idList = offlineDetectUploadDTO.getSignDetectRemoveList().stream().map(DetectUser::getId).collect(Collectors.toList());
                    if (Util.blank.isNotBlank(idList))
                    {
                        detectUserList = detectUserList.stream().filter(d -> !idList.contains(d.getId())).collect(Collectors.toList());
                    }
                }
                if (Util.blank.isNotBlank(detectUserList))
                {
                    this.detectUserService.saveAll(detectUserList);
                }
            }
            // 复核人
            if (Util.blank.isNotBlank(offlineDetectUploadDTO.getSignReviewSaveList()))
            {
                // 去掉删除的签名
                List<ReviewUser> reviewUserList = offlineDetectUploadDTO.getSignReviewSaveList();
                if (Util.blank.isNotBlank(offlineDetectUploadDTO.getSignReviewRemoveList()))
                {
                    List<String> idList = offlineDetectUploadDTO.getSignReviewRemoveList().stream().map(ReviewUser::getId).collect(Collectors.toList());
                    if (Util.blank.isNotBlank(idList))
                    {
                        reviewUserList = reviewUserList.stream().filter(r -> !idList.contains(r.getId())).collect(Collectors.toList());
                    }
                }
                if (Util.blank.isNotBlank(reviewUserList))
                {
                    // 复核人签名后：已完成
                    recordReview.setStatus(DetectConstant.RECORD_REVIEW_STATUS_COMPLETE);
                    this.reviewUserService.saveAll(reviewUserList);
                }
            }
            this.recordReviewService.saveOrUpdate(recordReview);
            // 作废页面处理
            if (Util.blank.isNotBlank(offlineDetectUploadDTO.getPageCancelList()))
            {
                List<String> idList = getOneParameter(offlineDetectUploadDTO.getPageCancelList(), "id");
                for (String id : idList)
                {
                    recordReviewTableService.updateStatus(id, DetectConstant.RECORD_REVIEW_STATUS_CANCEL);
                }
            }
        }
        return toOpSuccess();
    }

    /**
     * 批量解析app参数
     * 类似"id=XXXXXX&recordReviewId=XXXXXX"
     * @author leiyunhong
     * @date 2022-10-19 19:19:35
     * @param contents 参数url列表
     * @param keyWord 取参
     */
    public List<String> getOneParameter(List<String> contents, String keyWord)
    {
        List<String> retValueList = new ArrayList<>();
        for (String content : contents)
        {
            String[] keyValues = content.split("&");
            for (int i = 0; i < keyValues.length; i++) {
                String key = keyValues[i].substring(0, keyValues[i].indexOf("="));
                String value = keyValues[i].substring(keyValues[i].indexOf("=") + 1);
                if (keyWord.equals(key) && Util.blank.isNotBlank(value))
                {
                    retValueList.add(value);
                }
            }
        }
        return retValueList;
    }
}
