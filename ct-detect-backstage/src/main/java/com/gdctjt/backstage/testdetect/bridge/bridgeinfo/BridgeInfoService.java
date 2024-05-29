package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.io.FileUtil;
import com.alibaba.fastjson.JSONObject;
import com.gdctjt.backstage.core.constant.BridgeConstant;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.BridgeDetectHistory;
import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.BridgeDetectHistoryExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.IBridgeDetectHistoryService;
import com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord.BridgeMaintenanceRecord;
import com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord.BridgeMaintenanceRecordExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord.IBridgeMaintenanceRecordService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.BridgeStructureAbutment;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.BridgeStructureAbutmentExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.IBridgeStructureAbutmentService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage.BridgeStructureAnchorage;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage.BridgeStructureAnchorageExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage.IBridgeStructureAnchorageService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.BridgeStructureBasics;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.BridgeStructureBasicsExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.IBridgeStructureBasicsService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility.BridgeStructureCollisionFacility;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility.BridgeStructureCollisionFacilityExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility.IBridgeStructureCollisionFacilityService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.BridgeStructureDeckPaving;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.BridgeStructureDeckPavingExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.IBridgeStructureDeckPavingService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.BridgeStructureExpansionJoint;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.BridgeStructureExpansionJointExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.IBridgeStructureExpansionJointService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.BridgeStructureKingpost;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.BridgeStructureKingpostExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.IBridgeStructureKingpostService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.BridgeStructurePier;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.BridgeStructurePierExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.IBridgeStructurePierService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.BridgeStructureSupport;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.BridgeStructureSupportExcelVO;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.IBridgeStructureSupportService;
import com.gdctjt.backstage.testdetect.taskregister.ImportResultVo;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * 桥梁基本信息iservice
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Service
@Slf4j
public class BridgeInfoService extends BackService<BridgeInfo> implements IBridgeInfoService
{
    @Autowired
    private BridgeInfoRepository bridgeInfoRepository;

    // 2、保存桥梁结构信息-主梁
    @Autowired
    private IBridgeStructureKingpostService bridgeStructureKingpostService;
    // 3、保存桥梁结构信息-桥面铺装
    @Autowired
    private IBridgeStructureDeckPavingService bridgeStructureDeckPavingService;
    // 4、保存桥梁结构信息-伸缩缝
    @Autowired
    private IBridgeStructureExpansionJointService bridgeStructureExpansionJointService;
    // 5、保存桥梁结构信息-桥台
    @Autowired
    private IBridgeStructureAbutmentService bridgeStructureAbutmentService;
    // 6、保存桥梁结构信息-桥墩
    @Autowired
    private IBridgeStructurePierService bridgeStructurePierService;
    // 7、保存桥梁结构信息-基础
    @Autowired
    private IBridgeStructureBasicsService bridgeStructureBasicsService;
    // 8、保存桥梁结构信息-锚碇（悬索桥）
    @Autowired
    private IBridgeStructureAnchorageService bridgeStructureAnchorageService;
    // 9、保存桥梁结构信息-支座
    @Autowired
    private IBridgeStructureSupportService bridgeStructureSupportService;
    // 10、保存桥梁结构信息-桥梁防撞设施
    @Autowired
    private IBridgeStructureCollisionFacilityService bridgeStructureCollisionFacilityService;
    // 11、保存桥梁养护处治记录
    @Autowired
    private IBridgeMaintenanceRecordService bridgeMaintenanceRecordService;
    // 12、保存桥梁检测评定历史
    @Autowired
    private IBridgeDetectHistoryService bridgeDetectHistoryService;

    @Override
    public Page<BridgeInfo> listJson(String search, Pageable pageable)
    {
        //生成查询条件
        StringBuilder condition = new StringBuilder();
        //查询条件：用户所能看到的部门的任务登记Id
        return fuzzySearch(search, pageable, condition.toString(), null, null);
    }

    @Override
    public void saveBridgeInfo(String taskRegisterId, BridgeInfoVO bridgeInfoVO)
    {
        if(Util.blank.isNotBlank(bridgeInfoVO))
        {
            // 1、保存基本桥梁信息
            BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
            bridgeInfo.setTaskRegisterId(taskRegisterId);
            bridgeInfo = this.saveOrUpdate(bridgeInfo);

            // 2、保存桥梁结构信息-主梁
            List<BridgeStructureKingpost> bridgeStructureKingpostList = bridgeInfoVO.getBridgeStructureKingpostList();
            if(Util.blank.isNotBlank(bridgeStructureKingpostList))
            {
                for (BridgeStructureKingpost bridgeStructureKingpost : bridgeStructureKingpostList)
                {
                    bridgeStructureKingpost.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureKingpostService.saveOrUpdate(bridgeStructureKingpost);
                }
            }

            // 3、保存桥梁结构信息-桥面铺装
            List<BridgeStructureDeckPaving> bridgeStructureDeckPavingList = bridgeInfoVO.getBridgeStructureDeckPavingList();
            if(Util.blank.isNotBlank(bridgeStructureDeckPavingList))
            {
                for (BridgeStructureDeckPaving bridgeStructureDeckPaving : bridgeStructureDeckPavingList)
                {
                    bridgeStructureDeckPaving.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureDeckPavingService.saveOrUpdate(bridgeStructureDeckPaving);
                }
            }

            // 4、保存桥梁结构信息-伸缩缝
            List<BridgeStructureExpansionJoint> bridgeStructureExpansionJointList = bridgeInfoVO.getBridgeStructureExpansionJointList();
            if(Util.blank.isNotBlank(bridgeStructureExpansionJointList))
            {
                for (BridgeStructureExpansionJoint bridgeStructureExpansionJoint : bridgeStructureExpansionJointList)
                {
                    bridgeStructureExpansionJoint.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureExpansionJointService.saveOrUpdate(bridgeStructureExpansionJoint);
                }
            }

            // 5、保存桥梁结构信息-桥台
            List<BridgeStructureAbutment> bridgeStructureAbutmentList = bridgeInfoVO.getBridgeStructureAbutmentList();
            if(Util.blank.isNotBlank(bridgeStructureAbutmentList))
            {
                for (BridgeStructureAbutment bridgeStructureAbutment : bridgeStructureAbutmentList)
                {
                    bridgeStructureAbutment.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureAbutmentService.saveOrUpdate(bridgeStructureAbutment);
                }
            }

            // 6、保存桥梁结构信息-桥墩
            List<BridgeStructurePier> bridgeStructurePierList = bridgeInfoVO.getBridgeStructurePierList();
            if(Util.blank.isNotBlank(bridgeStructurePierList))
            {
                for (BridgeStructurePier bridgeStructurePier : bridgeStructurePierList)
                {
                    bridgeStructurePier.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructurePierService.saveOrUpdate(bridgeStructurePier);
                }
            }

            // 7、保存桥梁结构信息-基础
            List<BridgeStructureBasics> bridgeStructureBasicsList = bridgeInfoVO.getBridgeStructureBasicsList();
            if(Util.blank.isNotBlank(bridgeStructureBasicsList))
            {
                for (BridgeStructureBasics bridgeStructureBasics : bridgeStructureBasicsList)
                {
                    bridgeStructureBasics.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureBasicsService.saveOrUpdate(bridgeStructureBasics);
                }
            }

            // 8、保存桥梁结构信息-锚碇（悬索桥）
            List<BridgeStructureAnchorage> bridgeStructureAnchorageList = bridgeInfoVO.getBridgeStructureAnchorageList();
            if(Util.blank.isNotBlank(bridgeStructureAnchorageList))
            {
                for (BridgeStructureAnchorage bridgeStructureAnchorage : bridgeStructureAnchorageList)
                {
                    bridgeStructureAnchorage.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureAnchorageService.saveOrUpdate(bridgeStructureAnchorage);
                }
            }

            // 9、保存桥梁结构信息-支座
            List<BridgeStructureSupport> bridgeStructureSupportList = bridgeInfoVO.getBridgeStructureSupportList();
            if(Util.blank.isNotBlank(bridgeStructureSupportList))
            {
                for (BridgeStructureSupport bridgeStructureSupport : bridgeStructureSupportList)
                {
                    bridgeStructureSupport.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureSupportService.saveOrUpdate(bridgeStructureSupport);
                }
            }

            // 10、保存桥梁结构信息-桥梁防撞设施
            List<BridgeStructureCollisionFacility> bridgeStructureCollisionFacilityList = bridgeInfoVO.getBridgeStructureCollisionFacilityList();
            if(Util.blank.isNotBlank(bridgeStructureCollisionFacilityList))
            {
                for (BridgeStructureCollisionFacility bridgeStructureCollisionFacility : bridgeStructureCollisionFacilityList)
                {
                    bridgeStructureCollisionFacility.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeStructureCollisionFacilityService.saveOrUpdate(bridgeStructureCollisionFacility);
                }
            }

            // 11、保存桥梁养护处治记录
            List<BridgeMaintenanceRecord> bridgeMaintenanceRecordList = bridgeInfoVO.getBridgeMaintenanceRecordList();
            if(Util.blank.isNotBlank(bridgeMaintenanceRecordList))
            {
                for (BridgeMaintenanceRecord bridgeMaintenanceRecord : bridgeMaintenanceRecordList)
                {
                    bridgeMaintenanceRecord.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeMaintenanceRecordService.saveOrUpdate(bridgeMaintenanceRecord);
                }
            }

            // 12、保存桥梁检测评定历史
            List<BridgeDetectHistory> bridgeDetectHistoryList = bridgeInfoVO.getBridgeDetectHistoryList();
            if(Util.blank.isNotBlank(bridgeDetectHistoryList))
            {
                for (BridgeDetectHistory bridgeDetectHistory : bridgeDetectHistoryList)
                {
                    bridgeDetectHistory.setBridgeInfoId(bridgeInfo.getId());
                    this.bridgeDetectHistoryService.saveOrUpdate(bridgeDetectHistory);
                }
            }
        }
    }

    @Override
    public BridgeInfoVO findByTaskRegisterId(String taskRegisterId)
    {
        BridgeInfoVO bridgeInfoVO = new BridgeInfoVO();
        BridgeInfo bridgeInfo = this.bridgeInfoRepository.findByTaskRegisterId(taskRegisterId);
        if(Util.blank.isBlank(bridgeInfo))
        {
            return bridgeInfoVO;
        }
        bridgeInfoVO.setBridgeInfo(bridgeInfo);
        String bridgeInfoId = bridgeInfo.getId();
        this.getBridgeInfoVO(bridgeInfoVO, bridgeInfoId);
        return bridgeInfoVO;
    }

    @Override
    public BridgeInfoVO findById(String id)
    {
        BridgeInfoVO bridgeInfoVO = new BridgeInfoVO();
        BridgeInfo bridgeInfo = this.bridgeInfoRepository.getOne(id);
        if(Util.blank.isBlank(bridgeInfo))
        {
            return bridgeInfoVO;
        }
        bridgeInfoVO.setBridgeInfo(bridgeInfo);
        String bridgeInfoId = bridgeInfo.getId();
        this.getBridgeInfoVO(bridgeInfoVO, bridgeInfoId);
        return bridgeInfoVO;
    }
    
    /** 
      * 获取桥梁结构等信息
      * @author: yekuncai
      * @date: 2023/3/7 15:59
      * @param bridgeInfoVO 
      * @param bridgeInfoId 
      * @return: 
      */
    private void getBridgeInfoVO(BridgeInfoVO bridgeInfoVO, String bridgeInfoId)
    {
        // 2、保存桥梁结构信息-主梁
        List<BridgeStructureKingpost> bridgeStructureKingpostList = this.bridgeStructureKingpostService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureKingpostList(bridgeStructureKingpostList);

        // 3、保存桥梁结构信息-桥面铺装
        List<BridgeStructureDeckPaving> bridgeStructureDeckPavingList = this.bridgeStructureDeckPavingService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureDeckPavingList(bridgeStructureDeckPavingList);

        // 4、保存桥梁结构信息-伸缩缝
        List<BridgeStructureExpansionJoint> bridgeStructureExpansionJointList = this.bridgeStructureExpansionJointService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureExpansionJointList(bridgeStructureExpansionJointList);

        // 5、保存桥梁结构信息-桥台
        List<BridgeStructureAbutment> bridgeStructureAbutmentList = this.bridgeStructureAbutmentService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureAbutmentList(bridgeStructureAbutmentList);

        // 6、保存桥梁结构信息-桥墩
        List<BridgeStructurePier> bridgeStructurePierList = this.bridgeStructurePierService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructurePierList(bridgeStructurePierList);

        // 7、保存桥梁结构信息-基础
        List<BridgeStructureBasics> bridgeStructureBasicsList = this.bridgeStructureBasicsService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureBasicsList(bridgeStructureBasicsList);

        // 8、保存桥梁结构信息-锚碇（悬索桥）
        List<BridgeStructureAnchorage> bridgeStructureAnchorageList = this.bridgeStructureAnchorageService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureAnchorageList(bridgeStructureAnchorageList);

        // 9、保存桥梁结构信息-支座
        List<BridgeStructureSupport> bridgeStructureSupportList = this.bridgeStructureSupportService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureSupportList(bridgeStructureSupportList);

        // 10、保存桥梁结构信息-桥梁防撞设施
        List<BridgeStructureCollisionFacility> bridgeStructureCollisionFacilityList = this.bridgeStructureCollisionFacilityService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeStructureCollisionFacilityList(bridgeStructureCollisionFacilityList);

        // 11、保存桥梁养护处治记录
        List<BridgeMaintenanceRecord> bridgeMaintenanceRecordList = this.bridgeMaintenanceRecordService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeMaintenanceRecordList(bridgeMaintenanceRecordList);

        // 12、保存桥梁检测评定历史
        List<BridgeDetectHistory> bridgeDetectHistoryList = this.bridgeDetectHistoryService.findByBridgeInfoId(bridgeInfoId);
        bridgeInfoVO.setBridgeDetectHistoryList(bridgeDetectHistoryList);
    }

    @Override
    public BridgeInfoVO importBridgeExcel(String taskRegisterId, MultipartFile multipartFile)
    {
        BridgeInfoVO bridgeInfoVO = new BridgeInfoVO();
        // lineList是获取到的每一行的值(每个list里面包含了一行所有列的数据)
        List<List<Object>> lineList = new ArrayList<>();
        try
        {
            lineList = ExcelUtils.readExcel(ExcelInUtils.getWorkbookFromExcel(multipartFile), 0);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        // 如果导入的内容格式与导入模板不符，则不导入，提示：导入格式有误，请按【导出】的表格格式进行导入
        // 符合12列的格式才能导入
        if(BaseUtils.blank.isBlank(lineList) || lineList.size() == 1)
        {
            return null;
        }
        else if(BaseUtils.blank.isNotBlank(lineList) && lineList.get(0).size() == 12)
        {
            // 遍历提取出属于子表的内容
            Map<String, List<Object>> nameAndeSubListMap = new LinkedHashMap<>();
            this.getNameAndeSubListMap(lineList, nameAndeSubListMap);
            for (String key : nameAndeSubListMap.keySet())
            {
                System.out.println("key:" + key + " value:" + nameAndeSubListMap.get(key));
            }

            // 桥梁基本信息
            this.getImportBridgeInfo(taskRegisterId, nameAndeSubListMap, bridgeInfoVO);

            // 2、保存桥梁结构信息-主梁
            this.getImportBridgeStructureKingpost(nameAndeSubListMap.getOrDefault("上部结构形式与材料",new ArrayList<>()), bridgeInfoVO);

            // 3、保存桥梁结构信息-桥面铺装
            this.getImportBridgeStructureDeckPaving(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING,new ArrayList<>()), bridgeInfoVO);
            // 4、保存桥梁结构信息-伸缩缝
            this.getImportBridgeStructureExpansionJoint(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT,new ArrayList<>()), bridgeInfoVO);
            // 5、保存桥梁结构信息-桥台
            this.getImportBridgeStructureAbutment(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT,new ArrayList<>()), bridgeInfoVO);
            // 6、保存桥梁结构信息-桥墩
            this.getImportBridgeStructurePier(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_PIER,new ArrayList<>()), bridgeInfoVO);
            // 7、保存桥梁结构信息-基础
            this.getImportBridgeStructureBasics(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_BASICS,new ArrayList<>()), bridgeInfoVO);
            // 8、保存桥梁结构信息-锚碇（悬索桥）
            this.getImportBridgeStructureAnchorage(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE,new ArrayList<>()), bridgeInfoVO);
            // 9、保存桥梁结构信息-支座
            this.getImportBridgeStructureSupport(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_SUPPORT,new ArrayList<>()), bridgeInfoVO);
            // 10、保存桥梁结构信息-桥梁防撞设施
            this.getImportBridgeStructureCollisionFacility(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY,new ArrayList<>()), bridgeInfoVO);
            // 11、保存桥梁养护处治记录
            this.getImportBridgeMaintenanceRecord(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_MAINTENANCE_RECORD,new ArrayList<>()), bridgeInfoVO);
            // 12、保存桥梁检测评定历史
            this.getImportBridgeDetectHistory(nameAndeSubListMap.getOrDefault(BridgeConstant.BRIDGE_DETECT_HISTORY,new ArrayList<>()), bridgeInfoVO);
            return bridgeInfoVO;
        }
        else
        {
            return null;
        }
    }

    @Override
    public Workbook exportBridge(String bridgeInfoId, String exprotFileName)
    {
        BridgeInfoVO bridgeInfoVO = new BridgeInfoVO();
        BridgeInfo bridgeInfo = this.getOne(bridgeInfoId);
        if(Util.blank.isBlank(bridgeInfo))
        {
            return null;
        }
        bridgeInfoVO.setBridgeInfo(bridgeInfo);
        this.getBridgeInfoVO(bridgeInfoVO, bridgeInfoId);
        Map<String, Object> excelVOListNameAndVOListMap = new HashMap<>();
        Map<String, Integer> nameAndAddNumMap = new HashMap<>();
        // 获取导出桥梁基本信息的map数据
        this.getExportMap(bridgeInfoVO, excelVOListNameAndVOListMap, nameAndAddNumMap);

        // 导出Excel
        String templateFileName = "taskRegister_bridge_info.xlsx";
        String parentPath = Util.fileUtil.getFilePath() + File.separator + Util.uuid.get32UUID() + File.separator;
        System.out.println("TaskRegisterController.exportBridge导出目标路径：" + parentPath);
        String path = "";
        try
        {
            if(System.getProperties().getProperty("os.name").toUpperCase().contains("WINDOWS"))
            {
                URL url = this.getClass().getClassLoader().getResource("template/" + templateFileName);
                path = url.getPath().substring(1);
            }
            else
            {
                path = "/data/template/" + templateFileName;
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        String excelFilePath = parentPath + exprotFileName + ".xlsx";
        String tmpPath = parentPath + templateFileName;
        FileUtil.copy(path, tmpPath, false);
        System.out.println("path: " + path);
        System.out.println("excelFilePath: " + excelFilePath);
        FileOutputStream output = null;
        try
        {
            Workbook wb = WorkbookFactory.create(new FileInputStream(tmpPath));
            Sheet sheet = wb.getSheetAt(0);
            // 总行数
            int totalRow = sheet.getLastRowNum();
            int targetIndex = 0;
            int addNum = 0;
            int addTotal = 0;
            CellStyle cellStyle = wb.createCellStyle();
            // 边框
            cellStyle.setBorderBottom(BorderStyle.THIN);
            cellStyle.setBorderLeft(BorderStyle.THIN);
            cellStyle.setBorderRight(BorderStyle.THIN);
            cellStyle.setBorderTop(BorderStyle.THIN);
            //先获取原始的合并单元格address集合
            List<CellRangeAddress> originMerged = sheet.getMergedRegions();
            // 1、桥梁结构信息-主梁--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_KINGPOST))
            {
                // 22是{{fe: bridgeStructureKingpostExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 22 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_KINGPOST);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 21是主梁-序号行
                int startRowIndex = 21 + addTotal;
                int endRowIndex = 21 + addTotal + addNum + 1;
                // 合并第1列
                this.removeMergedRegion(sheet, startRowIndex, 0);
                CellRangeAddress newCellRangeAddress1 = new CellRangeAddress(startRowIndex, endRowIndex, 0, 0);
                sheet.addMergedRegion(newCellRangeAddress1);
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }

            // 23是桥面铺装-序号行
            int rowNum23 = 23 + addTotal;
            // 2、桥梁结构信息-桥面铺装--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING))
            {
                // 24是{{fe: bridgeStructureDeckPavingExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 24 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 23是桥面铺装-序号行
                int startRowIndex = 23 + addTotal;
                int endRowIndex = 23 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }

            // 3、桥梁结构信息-伸缩缝--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT))
            {
                // 26是{{fe: bridgeStructureExpansionJointExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 26 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 25是伸缩缝-序号行
                int startRowIndex = 25 + addTotal;
                int endRowIndex = 25 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }
            // 合并"桥面系形式与材料"单元格
            if(0 != addTotal)
            {
                int startRowIndex = rowNum23;
                int endRowIndex = 23 + 8 + addTotal;
                this.removeMergedRegion(sheet, startRowIndex, 0);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 0, 0);
                sheet.addMergedRegion(newCellRangeAddress2);
            }

            // 32是桥台-序号行
            int rowNum32 = 32 + addTotal;
            // 4、桥梁结构信息-桥台--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT))
            {
                // 33是{{fe: bridgeStructureAbutmentExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 33 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 32是桥台-序号行
                int startRowIndex = 32 + addTotal;
                int endRowIndex = 32 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }

            // 5、桥梁结构信息-桥墩--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_PIER))
            {
                // 35是{{fe: bridgeStructurePierExcelVOList t.index-序号行
                originMerged = sheet.getMergedRegions();
                targetIndex = 35 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_PIER);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 34是桥墩-序号行
                int startRowIndex = 34 + addTotal;
                int endRowIndex = 34 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }

            // 合并"下部结构形式与材料"单元格
            if(0 != addTotal)
            {
                int startRowIndex = rowNum32;
                int endRowIndex = 32 + 11 + addTotal;
                this.removeMergedRegion(sheet, startRowIndex, 0);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 0, 0);
                sheet.addMergedRegion(newCellRangeAddress2);
            }

            // 44是基础-序号行
            int rowNum44 = 44 + addTotal;
            // 6、桥梁结构信息-基础--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_BASICS))
            {
                // 45是{{fe: bridgeStructureBasicsExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 45 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_BASICS);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 44是基础-序号行
                int startRowIndex = 44 + addTotal;
                int endRowIndex = 44 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }

            // 7、桥梁结构信息-锚碇（悬索桥）--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE))
            {
                // 47是{{fe: bridgeStructureAnchorageExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 47 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 46是锚碇（悬索桥）-序号行
                int startRowIndex = 46 + addTotal;
                int endRowIndex = 46 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }
            // 合并"基础形式与材料"单元格
            if(0 != addTotal)
            {
                int startRowIndex = rowNum44;
                int endRowIndex = 44 + 3 + addTotal;
                this.removeMergedRegion(sheet, startRowIndex, 0);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 0, 0);
                sheet.addMergedRegion(newCellRangeAddress2);
            }

            // 8、桥梁结构信息-支座--ExcelVO
            // 48是支座-序号行
            int rowNum48 = 48 + addTotal;
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_SUPPORT))
            {
                // 49是{{fe: bridgeStructureSupportExcelVOList t.index-序号行
                originMerged = sheet.getMergedRegions();
                targetIndex = 49 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_SUPPORT);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 48是支座-序号行
                int startRowIndex = 48 + addTotal;
                int endRowIndex = 48 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }

            // 9、桥梁结构信息-桥梁防撞设施--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY))
            {
                // 51是{{fe: bridgeStructureCollisionFacilityExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 51 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);

                // 50是支座-序号行
                int startRowIndex = 50 + addTotal;
                int endRowIndex = 50 + addTotal + addNum + 1;
                // 合并第2列
                this.removeMergedRegion(sheet, startRowIndex, 1);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 1, 1);
                sheet.addMergedRegion(newCellRangeAddress2);
                // 合并第3、4列
                this.removeMergedRegion(sheet, startRowIndex, 2);
                CellRangeAddress newCellRangeAddress3 = new CellRangeAddress(startRowIndex, endRowIndex, 2, 3);
                sheet.addMergedRegion(newCellRangeAddress3);

                addTotal += addNum;
                totalRow += addNum;
            }
            // 合并"基础形式与材料"单元格
            if(0 != addTotal)
            {
                int startRowIndex = rowNum48;
                int endRowIndex = 48 + 8 + addTotal;
                this.removeMergedRegion(sheet, startRowIndex, 0);
                CellRangeAddress newCellRangeAddress2 = new CellRangeAddress(startRowIndex, endRowIndex, 0, 0);
                sheet.addMergedRegion(newCellRangeAddress2);
            }

            // 10、桥梁检测评定历史--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_DETECT_HISTORY))
            {
                // 65是{{fe: bridgeDetectHistoryExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 65 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_DETECT_HISTORY);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);
                addTotal += addNum;
                totalRow += addNum;
            }

            // 11、桥梁养护处治记录--ExcelVO
            if(nameAndAddNumMap.containsKey(BridgeConstant.BRIDGE_MAINTENANCE_RECORD))
            {
                // 69是{{fe: bridgeMaintenanceRecordExcelVOList t.index行
                originMerged = sheet.getMergedRegions();
                targetIndex = 69 + 1 + addTotal;
                addNum = nameAndAddNumMap.get(BridgeConstant.BRIDGE_MAINTENANCE_RECORD);
                sheet.shiftRows(targetIndex, totalRow, addNum, true, true);
                this.createRow(sheet, targetIndex, addNum, cellStyle);
                this.AftershiftRows(sheet, originMerged, targetIndex, addNum);
            }

            output = new FileOutputStream(tmpPath);
            wb.write(output);
            output.flush();
            ExcelUtils.getExcelFileByTemplate(excelVOListNameAndVOListMap, tmpPath, excelFilePath);

            // 添加边框
            Workbook exportWB = WorkbookFactory.create(new FileInputStream(excelFilePath));
//            output = new FileOutputStream(excelFilePath);
//            exportWB.write(output);
//            output.flush();
            return exportWB;
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            if(Util.blank.isNotBlank(output))
            {
                try
                {
                    output.close();
                }
                catch (IOException e)
                {
                    e.printStackTrace();
                }
            }
            File excelFile = new File(excelFilePath);
            if(Util.blank.isNotBlank(excelFile))
            {
                excelFile.delete();
            }
            File tmpFile = new File(tmpPath);
            if(Util.blank.isNotBlank(tmpFile))
            {
                tmpFile.delete();
            }
        }

        return null;
    }

    /**
      * 获取导出桥梁基本信息的map数据
      * @author: yekuncai
      * @date: 2023/3/9 9:02
      * @param
      * @return:
      */
    private void getExportMap(BridgeInfoVO bridgeInfoVO, Map<String, Object> excelVOListNameAndVOListMap, Map<String, Integer> nameAndAddNumMap)
    {
        // 桥梁基本信息表
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        Field[] declaredFieldArr = BridgeInfo.class.getDeclaredFields();
        for (Field field : declaredFieldArr)
        {
            if(field.getType().getSimpleName().equals("String"))
            {
                excelVOListNameAndVOListMap.put(field.getName(), this.getObjectString(bridgeInfo, field.getName()));
            }
        }
        
        // 1、桥梁结构信息-主梁--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureKingpostList(), BridgeStructureKingpostExcelVO.class.getDeclaredFields(),
                "bridgeStructureKingpostExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_KINGPOST, nameAndAddNumMap);

        // 2、桥梁结构信息-桥面铺装--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureDeckPavingList(), BridgeStructureDeckPavingExcelVO.class.getDeclaredFields(),
                "bridgeStructureDeckPavingExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING, nameAndAddNumMap);

        // 3、桥梁结构信息-伸缩缝--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureExpansionJointList(), BridgeStructureExpansionJointExcelVO.class.getDeclaredFields(),
                "bridgeStructureExpansionJointExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT, nameAndAddNumMap);

        // 4、桥梁结构信息-桥台--ExcelVO
        List<BridgeStructureAbutment> bridgeStructureAbutmentList;
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureAbutmentList(), BridgeStructureAbutmentExcelVO.class.getDeclaredFields(),
                "bridgeStructureAbutmentExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT, nameAndAddNumMap);

        // 5、桥梁结构信息-桥墩--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructurePierList(), BridgeStructurePierExcelVO.class.getDeclaredFields(),
                "bridgeStructurePierExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_PIER, nameAndAddNumMap);

        // 6、桥梁结构信息-基础--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureBasicsList(), BridgeStructureBasicsExcelVO.class.getDeclaredFields(),
                "bridgeStructureBasicsExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_BASICS, nameAndAddNumMap);

        // 7、桥梁结构信息-锚碇（悬索桥）--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureAnchorageList(), BridgeStructureAnchorageExcelVO.class.getDeclaredFields(),
                "bridgeStructureAnchorageExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE, nameAndAddNumMap);

        // 8、桥梁结构信息-支座--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureSupportList(), BridgeStructureSupportExcelVO.class.getDeclaredFields(),
                "bridgeStructureSupportExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_SUPPORT, nameAndAddNumMap);

        // 9、桥梁结构信息-桥梁防撞设施--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeStructureCollisionFacilityList(), BridgeStructureCollisionFacilityExcelVO.class.getDeclaredFields(),
                "bridgeStructureCollisionFacilityExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY, nameAndAddNumMap);

        // 10、桥梁检测评定历史--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeDetectHistoryList(), BridgeDetectHistoryExcelVO.class.getDeclaredFields(),
                "bridgeDetectHistoryExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_DETECT_HISTORY, nameAndAddNumMap);

        // 11、桥梁养护处治记录--ExcelVO
        this.getExcelVOList(bridgeInfoVO.getBridgeMaintenanceRecordList(), BridgeMaintenanceRecordExcelVO.class.getDeclaredFields(),
                "bridgeMaintenanceRecordExcelVOList", excelVOListNameAndVOListMap, BridgeConstant.BRIDGE_MAINTENANCE_RECORD, nameAndAddNumMap);
    }

    /**
      * 获取ExcelVOList
      * @author: yekuncai
      * @date: 2023/3/8 15:59
      * @param targetObjectList
      * @param declaredFieldArr
      * @return:
      */
    private void getExcelVOList(List<?> targetObjectList, Field[] declaredFieldArr,
                                String excelVOListName, Map<String, Object> excelVOListNameAndVOListMap,
                                String name, Map<String, Integer> nameAndAddNumMap)
    {
        try
        {
            List<Object> resultObjectList = new ArrayList<>();
            int index = 1;
            if(Util.blank.isNotBlank(targetObjectList))
            {
                for (Object targetObject : targetObjectList)
                {
                    JSONObject resultObject = new JSONObject();
                    for (Field field : declaredFieldArr)
                    {
                        if(field.getType().getSimpleName().equals("String"))
                        {
                            resultObject.put(field.getName(), this.getObjectString(targetObject, field.getName()));
                        }
                    }
                    BeanUtil.setProperty(resultObject, "index", index);
                    resultObjectList.add(resultObject);
                    index++;
                }
            }
            else
            {
                JSONObject resultObject = new JSONObject();
                for (Field field : declaredFieldArr)
                {
                    if(field.getType().getSimpleName().equals("String"))
                    {
                        resultObject.put(field.getName(), "/");
                    }
                }
                BeanUtil.setProperty(resultObject, "index", index);
                resultObjectList.add(resultObject);
            }
            excelVOListNameAndVOListMap.put(excelVOListName, resultObjectList);
            if(resultObjectList.size() > 1)
            {
                nameAndAddNumMap.put(name, resultObjectList.size()-1);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }


    }

    /**
      * 新增行
      * @author: yekuncai
      * @date: 2023/3/8 18:40
      * @param sheet
      * @param targetIndex
      * @param addNum
      * @return:
      */
    private void createRow(Sheet sheet, int targetIndex, int addNum, CellStyle cellStyle)
    {
        for (int i = 0; i < addNum; i++)
        {
            Row row = sheet.createRow(targetIndex);
            for(int columnLen=0; columnLen < 12; columnLen++)
            {
                Cell cell = row.createCell(columnLen);
                cell.setCellStyle(cellStyle);
            }
        }
    }

    /**
      * 修复执行shiftRows方法后，格式错乱问题
      * @author: yekuncai
      * @date: 2023/3/8 15:07
      * @param sheet
      * @param originMerged
      * @param targetIndex
      * @param addNum
      * @return:
      */
    private void AftershiftRows(Sheet sheet, List<CellRangeAddress> originMerged, int targetIndex, int addNum)
    {
        //关键逻辑再这个for循环
        for(CellRangeAddress cellRangeAddress : originMerged)
        {
            //这里的8是插入行的index，表示这行之后才重新合并
            int firstRow1 = cellRangeAddress.getFirstRow();
            if(firstRow1 > targetIndex)
            {
                try
                {
                    //你插入了几行就加几，我这里插入了一行，加1
                    int firstRow = firstRow1 + addNum;
                    CellRangeAddress newCellRangeAddress = new CellRangeAddress(firstRow, (firstRow + (cellRangeAddress
                            .getLastRow() - cellRangeAddress.getFirstRow())), cellRangeAddress.getFirstColumn(),
                            cellRangeAddress.getLastColumn());
                    sheet.addMergedRegion(newCellRangeAddress);
                }
                catch (Exception e)
                {
//                    e.printStackTrace();
                }
            }
        }
    }

    /**
      * 解除合并的单元格
      * @author: yekuncai
      * @date: 2023/3/8 18:34
      * @param sheet
      * @param row
      * @param column
      * @return:
      */
    private void removeMergedRegion(Sheet sheet, int row , int column)
    {
        int sheetMergeCount = sheet.getNumMergedRegions();//获取所有的单元格
        int index = 0;//用于保存要移除的那个单元格序号
        for (int i = 0; i < sheetMergeCount; i++)
        {
            CellRangeAddress ca = sheet.getMergedRegion(i); //获取第i个单元格
            int firstColumn = ca.getFirstColumn();
            int lastColumn = ca.getLastColumn();
            int firstRow = ca.getFirstRow();
            int lastRow = ca.getLastRow();
            if(row >= firstRow && row <= lastRow)
            {
                if(column >= firstColumn && column <= lastColumn)
                {
                    index = i;
                }
            }
        }
        sheet.removeMergedRegion(index);//移除合并单元格
    }

    /**
     * 提取名称-子项list的map
     * @author: yekuncai
     * @date: 2023/3/6 15:00
     * @return:
     */
    private void getNameAndeSubListMap(List<List<Object>> lineList, Map<String, List<Object>> nameAndeSubListMap)
    {
        for(int len=0; len<lineList.size(); len++)
        {
            List<Object> columnList = lineList.get(len);

            // 2、桥梁结构信息-主梁
            if("37.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_KINGPOST.equals(this.parseObjectToString(columnList.get(2)))||("37".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_KINGPOST.equals(this.parseObjectToString(columnList.get(2)))))
            {
                this.setNameAndeSubListMap(lineList, len+1, "上部结构形式与材料", nameAndeSubListMap);
            }
            // 3、桥梁结构信息-桥面铺装
            else if("45.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING.equals(this.parseObjectToString(columnList.get(2)))||("45".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING.equals(this.parseObjectToString(columnList.get(2)))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_DECK_PAVING, nameAndeSubListMap);
            }
            // 4、桥梁结构信息-伸缩缝
            else if("46.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT.equals(this.parseObjectToString(columnList.get(2)))||("46".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT.equals(this.parseObjectToString(columnList.get(2)))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_EXPANSION_JOINT, nameAndeSubListMap);
            }
            // 5、桥梁结构信息-桥台
            else if("50.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT.equals(this.parseObjectToString(columnList.get(2)))||"50".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT.equals(this.parseObjectToString(columnList.get(2))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_ABUTMENT, nameAndeSubListMap);
            }
            // 6、桥梁结构信息-桥墩
            else if("51.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_PIER.equals(this.parseObjectToString(columnList.get(2)))||"51".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_PIER.equals(this.parseObjectToString(columnList.get(2))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_PIER, nameAndeSubListMap);
            }
            // 7、桥梁结构信息-基础
            else if("54.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_BASICS.equals(this.parseObjectToString(columnList.get(2)))||"54".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_BASICS.equals(this.parseObjectToString(columnList.get(2))))
            {
                this.setNameAndeSubListMap(lineList, len+1, "基础", nameAndeSubListMap);
            }
            // 8、保存桥梁结构信息-锚碇（悬索桥）
            else if("55.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE.equals(this.parseObjectToString(columnList.get(2)))||"55".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE.equals(this.parseObjectToString(columnList.get(2))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_ANCHORAGE, nameAndeSubListMap);
            }
            // 9、桥梁结构信息-支座
            else if("56.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_SUPPORT.equals(this.parseObjectToString(columnList.get(2)))||"56".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_SUPPORT.equals(this.parseObjectToString(columnList.get(2))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_SUPPORT, nameAndeSubListMap);
            }
            // 10、桥梁结构信息-桥梁防撞设施
            else if("57.0".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY.equals(this.parseObjectToString(columnList.get(2)))||"57".equals(this.parseObjectToString(columnList.get(1))) && BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY.equals(this.parseObjectToString(columnList.get(2))))
            {
                this.setNameAndeSubListMap(lineList, len+1, BridgeConstant.BRIDGE_STRUCTURE_COLLISION_FACILITY, nameAndeSubListMap);
            }
            // 11、桥梁检测评定历史
            else if(BridgeConstant.BRIDGE_DETECT_HISTORY_F.equals(this.parseObjectToString(columnList.get(0))))
            {
                // 从"F桥梁检测评定历史"开始，第4行才是需要保存的数据
                List<Object> lineListTmp = new ArrayList<>();
                for(int columnLen= len+3; columnLen < lineList.size(); columnLen++)
                {
                    List<Object> columnListTmp = lineList.get(columnLen);
                    if(BridgeConstant.BRIDGE_MAINTENANCE_RECORD_G.equals(this.parseObjectToString(columnListTmp.get(0))))
                    {
                        break;
                    }
                    else
                    {
                        boolean isEmpty = true;
                        String columnValue = "";
                        for(int columnLenTmp=1; columnLenTmp < columnListTmp.size(); columnLenTmp++)
                        {
                            columnValue = this.parseObjectToString(columnListTmp.get(columnLenTmp));
                            if(Util.blank.isNotBlank(columnValue))
                            {
                                isEmpty = false;
                                break;
                            }
                        }
                        if(!isEmpty)
                        {
                            lineListTmp.add(columnListTmp);
                        }
                    }
                }
                nameAndeSubListMap.put(BridgeConstant.BRIDGE_DETECT_HISTORY, lineListTmp);
            }
            // 12、桥梁养护处治记录
            else if(BridgeConstant.BRIDGE_MAINTENANCE_RECORD_G.equals(this.parseObjectToString(columnList.get(0))))
            {
                // 从"G养护处治记录"开始，第4行才是需要保存的数据
                List<Object> lineListTmp = new ArrayList<>();
                for(int columnLen= len+3; columnLen < lineList.size(); columnLen++)
                {
                    List<Object> columnListTmp = lineList.get(columnLen);
                    if(BridgeConstant.OTHER_H.equals(this.parseObjectToString(columnListTmp.get(0))))
                    {
                        break;
                    }
                    else
                    {
                        boolean isEmpty = true;
                        String columnValue = "";
                        for(int columnLenTmp=1; columnLenTmp < columnListTmp.size(); columnLenTmp++)
                        {
                            columnValue = this.parseObjectToString(columnListTmp.get(columnLenTmp));
                            if(Util.blank.isNotBlank(columnValue))
                            {
                                isEmpty = false;
                                break;
                            }
                        }
                        if(!isEmpty)
                        {
                            lineListTmp.add(columnListTmp);
                        }
                    }
                }
                nameAndeSubListMap.put(BridgeConstant.BRIDGE_MAINTENANCE_RECORD, lineListTmp);
            }
            else if(nameAndeSubListMap.containsKey("28.0") && !nameAndeSubListMap.containsKey("28.1"))
            {
                nameAndeSubListMap.put("28.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("31.0") && !nameAndeSubListMap.containsKey("31.1"))
            {
                nameAndeSubListMap.put("31.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("47.0") && !nameAndeSubListMap.containsKey("47.1"))
            {
                nameAndeSubListMap.put("47.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("48.0") && !nameAndeSubListMap.containsKey("48.1"))
            {
                nameAndeSubListMap.put("48.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("52.0") && !nameAndeSubListMap.containsKey("52.1"))
            {
                nameAndeSubListMap.put("52.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("52.0") && !nameAndeSubListMap.containsKey("52.2"))
            {
                nameAndeSubListMap.put("52.2", columnList);
            }
            else if(nameAndeSubListMap.containsKey("52.0") && !nameAndeSubListMap.containsKey("52.3"))
            {
                nameAndeSubListMap.put("52.3", columnList);
            }
            else if(nameAndeSubListMap.containsKey("53.0") && !nameAndeSubListMap.containsKey("53.1"))
            {
                nameAndeSubListMap.put("53.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("53.0") && !nameAndeSubListMap.containsKey("53.2"))
            {
                nameAndeSubListMap.put("53.2", columnList);
            }
            else if(nameAndeSubListMap.containsKey("53.0") && !nameAndeSubListMap.containsKey("53.3"))
            {
                nameAndeSubListMap.put("53.3", columnList);
            }
            else if(nameAndeSubListMap.containsKey("58.0") && !nameAndeSubListMap.containsKey("58.1"))
            {
                nameAndeSubListMap.put("58.1", columnList);
            }
            else if(nameAndeSubListMap.containsKey("58.0") && !nameAndeSubListMap.containsKey("58.2"))
            {
                nameAndeSubListMap.put("58.2", columnList);
            }
            else
            {
                String column0 = this.parseObjectToString(columnList.get(0));
                String column1 = this.parseObjectToString(columnList.get(1));
                if(Util.blank.isNotBlank(column0) && !nameAndeSubListMap.containsKey(column0))
                {
                    nameAndeSubListMap.put(column0, columnList);
                }
                else if(Util.blank.isNotBlank(column1) && !nameAndeSubListMap.containsKey(column1))
                {
                    nameAndeSubListMap.put(column1, columnList);
                }
            }
        }
    }

    /**
      * 设置名称-子项list的map
      * @author: yekuncai
      * @date: 2023/3/6 15:00
      * @return:
      */
    private void setNameAndeSubListMap(List<List<Object>> lineList, int lineLen, String name, Map<String, List<Object>> nameAndeSubListMap)
    {
        List<Object> lineListTmp = new ArrayList<>();
        for(int len=lineLen; len < lineList.size(); len++)
        {
            List<Object> columnList = lineList.get(len);
            String column0 = this.parseObjectToString(columnList.get(0));
            String column1 = this.parseObjectToString(columnList.get(1));
            String column2 = this.parseObjectToString(columnList.get(2));
            String column3 = this.parseObjectToString(columnList.get(3));
            boolean isEmpty = true;
            String columnValue = "";
            for(int columnLen=6; columnLen < columnList.size(); columnLen++)
            {
                columnValue = this.parseObjectToString(columnList.get(columnLen));
                if(Util.blank.isNotBlank(columnValue))
                {
                    isEmpty = false;
                    break;
                }
            }
            // 前面4个为空，则需要设置
            if(Util.blank.isBlank(column0) && Util.blank.isBlank(column1)
                    && Util.blank.isBlank(column2) && Util.blank.isBlank(column3) && !isEmpty)
            {
                lineListTmp.add(columnList);
            }
            else
            {
                break;
            }
        }
        nameAndeSubListMap.put(name, lineListTmp);
    }
    
    /** 
      * 导入时提取桥梁基本信息
      * @author: yekuncai
      * @date: 2023/3/6 13:50
      * @return:
      */
    private void getImportBridgeInfo(String taskRegisterId, Map<String, List<Object>> nameAndeSubListMap, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfoOld = this.bridgeInfoRepository.findByTaskRegisterId(taskRegisterId);
        if(Util.blank.isNotBlank(bridgeInfoOld))
        {
            bridgeInfoRepository.delete(bridgeInfoOld);
        }
        BridgeInfo bridgeInfo = new BridgeInfo();
                // 第3行：行政识别数据
        List<Object> columnList = nameAndeSubListMap.get("A桥梁所处行政区划代码");
        bridgeInfo.setAreaCode(this.parseObjectToString(columnList.get(2)));
        // 第4行：路线编号、路线名称、路线等级
        columnList = nameAndeSubListMap.getOrDefault("1.0",nameAndeSubListMap.get("1"));
        bridgeInfo.setRouteCode(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setRouteName(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setRouteGrade(this.parseObjectToString(columnList.get(10)));

        // 第5行：桥梁编号、桥梁名称、桥位桩号
        columnList = nameAndeSubListMap.getOrDefault("4.0",nameAndeSubListMap.get("4"));
        bridgeInfo.setBridgeCode(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setBridgeName(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setBridgePositionNum(this.parseObjectToString(columnList.get(10)));

        // 第6行：功能类型、被跨越道路（通道）名称、被跨越道路（通道）桩号
        columnList = nameAndeSubListMap.getOrDefault("7.0",nameAndeSubListMap.get("7"));
        bridgeInfo.setFunctionType(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setAcrossRoadName(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setAcrossRoadNum(this.parseObjectToString(columnList.get(10)));
        // 第7行：设计荷载、桥梁坡度、桥梁平曲线半径
        columnList = nameAndeSubListMap.getOrDefault("10.0",nameAndeSubListMap.get("10"));
        bridgeInfo.setDesignLoad(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setBridgeGrade(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setBridgeFlatCurveRadius(this.parseObjectToString(columnList.get(10)));
        // 第8行：建成时间、设计单位、施工单位
        columnList = nameAndeSubListMap.getOrDefault("13.0",nameAndeSubListMap.get("13"));
        bridgeInfo.setBuildDate(this.parseObjectToDateStr(columnList.get(2)));
        bridgeInfo.setDesignUnit(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setConstructionUnit(this.parseObjectToString(columnList.get(10)));
        // 第9行：监理单位、业主单位、管养单位
        columnList = nameAndeSubListMap.getOrDefault("16.0",nameAndeSubListMap.get("16"));
        bridgeInfo.setSupervisionUnit(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setOwnerUnit(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setCustodyUnit(this.parseObjectToString(columnList.get(10)));
        // 第11行：桥梁全长(m)、桥面总宽(m)、车道宽度(m)
        columnList = nameAndeSubListMap.getOrDefault("19.0",nameAndeSubListMap.get("19"));
        bridgeInfo.setBridgeLength(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setBridgeWidth(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setLaneWidth(this.parseObjectToString(columnList.get(10)));
        // 第12行：人行道宽度(m)、护栏或防撞墙高度(m)、中央分隔带宽度(m)
        columnList = nameAndeSubListMap.getOrDefault("22.0",nameAndeSubListMap.get("22"));
        bridgeInfo.setSidewalkWidth(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setGuardrailHeight(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setCentralDividerWidth(this.parseObjectToString(columnList.get(10)));
        // 第13行：桥面标准净空(m)、桥面实际净空(m)、桥下通航等级及标准净空(m)
        columnList = nameAndeSubListMap.getOrDefault("25.0",nameAndeSubListMap.get("25"));
        bridgeInfo.setBridgeStandardClearance(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setBridgeActualClearance(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setUnderBridgeStandardClearance(this.parseObjectToString(columnList.get(10)));
        // 14、15行是合并在一起的
        // 第14行：桥下实际净空、引道总宽(m)、引道线形或曲线半径(m)
        columnList = nameAndeSubListMap.getOrDefault("28.0",nameAndeSubListMap.get("28"));
        bridgeInfo.setUnderBridgeActualClearance(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setApproachWidth(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setApproachCurveRadiusOne(this.parseObjectToString(columnList.get(10)));
        // 第15行：引道线形或曲线半径(m)
        columnList = nameAndeSubListMap.get("28.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setApproachCurveRadiusTwo(this.parseObjectToString(columnList.get(10)));
        }

        // 16、17行是合并在一起的
        // 第16行：设计洪水频率及其水位、历史洪水位、设计地震动峰值加速度系数
        columnList = nameAndeSubListMap.getOrDefault("31.0",nameAndeSubListMap.get("31"));
        bridgeInfo.setDesignFloodFrequencyOne(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setHistoricalFloodLevel(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setDesignEarthquakeCoefficient(this.parseObjectToString(columnList.get(10)));
        // 第17行：
        columnList = nameAndeSubListMap.get("31.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setDesignFloodFrequencyTwo(this.parseObjectToString(columnList.get(3)));
        }

        // 第18行：桥面高程(m)
        columnList = nameAndeSubListMap.getOrDefault("34.0",nameAndeSubListMap.get("34"));
        bridgeInfo.setBridgeElevation(this.parseObjectToString(columnList.get(2)));
        // 第20行：桥梁分孔（m）
        columnList = nameAndeSubListMap.getOrDefault("35.0",nameAndeSubListMap.get("35"));
        bridgeInfo.setBridgeHole(this.parseObjectToString(columnList.get(2)));
        // 第21行：结构体系
        columnList = nameAndeSubListMap.getOrDefault("36.0",nameAndeSubListMap.get("36"));
        bridgeInfo.setStructuralSystem(this.parseObjectToString(columnList.get(2)));

        // 22行之前是固定的行数内容，后面因为可以自由添加子项，所以结合数字和名称
        // 第28行：人行道、路缘-左
        columnList = nameAndeSubListMap.getOrDefault("47.0",nameAndeSubListMap.get("47"));
        bridgeInfo.setSidewalkRight(this.parseObjectToString(columnList.get(6)));
        // 第29行：人行道、路缘-右
        columnList = nameAndeSubListMap.get("47.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setSidewalkLeft(this.parseObjectToString(columnList.get(6)));
        }

        // 第30行：栏杆、护栏-中护栏
        columnList = nameAndeSubListMap.getOrDefault("48.0",nameAndeSubListMap.get("48"));
        bridgeInfo.setCenterFenceGuardrailGrade(this.parseObjectToString(columnList.get(6)));
        // 第31行：栏杆、护栏-边护栏
        columnList = nameAndeSubListMap.get("48.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setSideFenceGuardrailGrade(this.parseObjectToString(columnList.get(6)));
        }

        // 第32行：照明、标志
        columnList = nameAndeSubListMap.getOrDefault("49.0",nameAndeSubListMap.get("49"));
        bridgeInfo.setLightingAndSign(this.parseObjectToString(columnList.get(6)));
        // 第37行：锥坡、护坡-左（小桩号侧）
        columnList = nameAndeSubListMap.getOrDefault("52.0",nameAndeSubListMap.get("52"));
        bridgeInfo.setConicalSlopeLeftSmallPile(this.parseObjectToString(columnList.get(6)));
        // 第38行：锥坡、护坡-右（小桩号侧）
        columnList = nameAndeSubListMap.get("52.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setConicalSlopeRightSmallPile(this.parseObjectToString(columnList.get(6)));
        }
        // 第39行：锥坡、护坡-左（大桩号侧）
        columnList = nameAndeSubListMap.get("52.2");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setConicalSlopeLeftBigPile(this.parseObjectToString(columnList.get(6)));
        }
        // 第40行：锥坡、护坡-右（大桩号侧）
        columnList = nameAndeSubListMap.get("52.3");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setConicalSlopeRightBigPile(this.parseObjectToString(columnList.get(6)));
        }
        // 第41行：翼墙、耳墙-左（小桩号侧）
        columnList = nameAndeSubListMap.getOrDefault("53.0",nameAndeSubListMap.get("53"));
        bridgeInfo.setWingWallLeftSmallPile(this.parseObjectToString(columnList.get(6)));
        // 第42行：翼墙、耳墙-右（小桩号侧）
        columnList = nameAndeSubListMap.get("53.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setWingWallRightSmallPile(this.parseObjectToString(columnList.get(6)));
        }

        // 第43行：翼墙、耳墙-左（大桩号侧）
        columnList = nameAndeSubListMap.get("53.2");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setWingWallLeftBigPile(this.parseObjectToString(columnList.get(6)));
        }

        // 第44行：翼墙、耳墙-右（大桩号侧）
        columnList = nameAndeSubListMap.get("53.3");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setWingWallRightBigPile(this.parseObjectToString(columnList.get(6)));
        }

        // 第53行：航标及排水系统-航标-位置、形式
        // 第54行：位置、形式的值
        columnList = nameAndeSubListMap.get("58.1");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setBeaconPosition(this.parseObjectToString(columnList.get(6)));
            bridgeInfo.setBeaconForm(this.parseObjectToString(columnList.get(10)));
        }

        // 第55行：航标及排水系统-排水系统-位置、形式
        // 第56行：位置、形式的值
        columnList = nameAndeSubListMap.get("58.2");
        if(Util.blank.isNotBlank(columnList))
        {
            bridgeInfo.setDrainageSystemPosition(this.parseObjectToString(columnList.get(6)));
            bridgeInfo.setDrainageSystemForm(this.parseObjectToString(columnList.get(10)));
        }

        // 第57行：调治构造物
        columnList = nameAndeSubListMap.getOrDefault("59.0",nameAndeSubListMap.get("59"));
        bridgeInfo.setRegulatingStructure(this.parseObjectToString(columnList.get(4)));
        // 第59行：设计图纸、设计文件、竣工图纸
        columnList = nameAndeSubListMap.getOrDefault("60.0",nameAndeSubListMap.get("60"));
        bridgeInfo.setDesignDrawing(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setDesignDocument(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setCompletionDrawing(this.parseObjectToString(columnList.get(10)));

        // 第60行：施工文件（含施工缺陷处理）、验收文件、行政审批文件
        columnList = nameAndeSubListMap.getOrDefault("63.0",nameAndeSubListMap.get("63"));
        bridgeInfo.setConstructionDocument(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setAcceptanceDocument(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setAdministrationApproveFile(this.parseObjectToString(columnList.get(10)));
        // 第61行：定期检查资料、特殊检查资料、历次维修、加固资料
        columnList = nameAndeSubListMap.getOrDefault("66.0",nameAndeSubListMap.get("66"));
        bridgeInfo.setPeriodicCheckData(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setSpecialCheckData(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setPreviousMaintenanceInfo(this.parseObjectToString(columnList.get(10)));
        // 第62行：其他档案、档案形式、建档时间
        columnList = nameAndeSubListMap.getOrDefault("69.0",nameAndeSubListMap.get("69"));
        bridgeInfo.setOtherFile(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setFileForm(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setFilingDate(this.parseObjectToDateStr(columnList.get(10)));
        // 第74行：桥梁总体照片、桥梁正面照片
//        columnList = nameAndeSubListMap.get("89.0");
//        bridgeInfo.setBridgeOverallSessionId(this.parseObjectToString(columnList.get(2)));
//        bridgeInfo.setBridgeFrontSessionId(this.parseObjectToString(columnList.get(8)));
        // 第75行：桥梁工程师、填卡人、填卡日期
        columnList = nameAndeSubListMap.getOrDefault("91.0",nameAndeSubListMap.get("91"));
        bridgeInfo.setBridgeEngineerUserName(this.parseObjectToString(columnList.get(2)));
        bridgeInfo.setCardFillerUserName(this.parseObjectToString(columnList.get(6)));
        bridgeInfo.setCardFillingDate(this.parseObjectToDateStr(columnList.get(10)));

        if(Util.blank.isNotBlank(taskRegisterId))
        {
            bridgeInfo.setTaskRegisterId(taskRegisterId);
            bridgeInfo = this.saveOrUpdate(bridgeInfo);
        }
        bridgeInfoVO.setBridgeInfo(bridgeInfo);
    }

    /**
      * 提取桥梁结构信息-主梁
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureKingpost(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureKingpost> bridgeStructureKingpostList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureKingpost bridgeStructureKingpost = new BridgeStructureKingpost();
            bridgeStructureKingpost.setHoleNum(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureKingpost.setStructuralForm(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructureKingpost.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureKingpost.setBridgeInfoId(bridgeInfoId);
                bridgeStructureKingpost = this.bridgeStructureKingpostService.saveOrUpdate(bridgeStructureKingpost);
            }
            bridgeStructureKingpostList.add(bridgeStructureKingpost);
        }
        bridgeInfoVO.setBridgeStructureKingpostList(bridgeStructureKingpostList);
    }

    /**
      * 提取桥梁结构信息-桥面铺装
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureDeckPaving(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureDeckPaving> bridgeStructureDeckPavingList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureDeckPaving bridgeStructureDeckPaving = new BridgeStructureDeckPaving();
            bridgeStructureDeckPaving.setHoleNum(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureDeckPaving.setMaterial(this.parseObjectToString(subColumnList.get(9)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureDeckPaving.setBridgeInfoId(bridgeInfoId);
                bridgeStructureDeckPaving = this.bridgeStructureDeckPavingService.saveOrUpdate(bridgeStructureDeckPaving);
            }
            bridgeStructureDeckPavingList.add(bridgeStructureDeckPaving);
        }
        bridgeInfoVO.setBridgeStructureDeckPavingList(bridgeStructureDeckPavingList);
    }

    /**
      * 提取桥梁结构信息-伸缩缝
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureExpansionJoint(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureExpansionJoint> bridgeStructureExpansionJointList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureExpansionJoint bridgeStructureExpansionJoint = new BridgeStructureExpansionJoint();
            bridgeStructureExpansionJoint.setPosition(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureExpansionJoint.setMaterial(this.parseObjectToString(subColumnList.get(9)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureExpansionJoint.setBridgeInfoId(bridgeInfoId);
                bridgeStructureExpansionJoint = this.bridgeStructureExpansionJointService.saveOrUpdate(bridgeStructureExpansionJoint);
            }
            bridgeStructureExpansionJointList.add(bridgeStructureExpansionJoint);
        }
        bridgeInfoVO.setBridgeStructureExpansionJointList(bridgeStructureExpansionJointList);
    }

    /**
      * 提取桥梁结构信息-桥台
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureAbutment(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureAbutment> bridgeStructureAbutmentList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureAbutment bridgeStructureAbutment = new BridgeStructureAbutment();
            bridgeStructureAbutment.setAbutmentNum(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureAbutment.setShape(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructureAbutment.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureAbutment.setBridgeInfoId(bridgeInfoId);
                bridgeStructureAbutment = this.bridgeStructureAbutmentService.saveOrUpdate(bridgeStructureAbutment);
            }
            bridgeStructureAbutmentList.add(bridgeStructureAbutment);
        }
        bridgeInfoVO.setBridgeStructureAbutmentList(bridgeStructureAbutmentList);
    }

    /**
      * 提取桥梁结构信息-桥墩
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructurePier(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructurePier> bridgeStructurePierList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructurePier bridgeStructurePier = new BridgeStructurePier();
            bridgeStructurePier.setPierNum(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructurePier.setShape(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructurePier.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructurePier.setBridgeInfoId(bridgeInfoId);
                bridgeStructurePier = this.bridgeStructurePierService.saveOrUpdate(bridgeStructurePier);
            }
            bridgeStructurePierList.add(bridgeStructurePier);
        }
        bridgeInfoVO.setBridgeStructurePierList(bridgeStructurePierList);
    }

    /**
      * 提取桥梁结构信息-基础
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureBasics(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureBasics> bridgeStructureBasicsList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureBasics bridgeStructureBasics = new BridgeStructureBasics();
            bridgeStructureBasics.setPierNum(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureBasics.setShape(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructureBasics.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureBasics.setBridgeInfoId(bridgeInfoId);
                bridgeStructureBasics = this.bridgeStructureBasicsService.saveOrUpdate(bridgeStructureBasics);
            }
            bridgeStructureBasicsList.add(bridgeStructureBasics);
        }
        bridgeInfoVO.setBridgeStructureBasicsList(bridgeStructureBasicsList);
    }

    /**
      * 提取桥梁结构信息-锚碇（悬索桥）
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureAnchorage(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureAnchorage> bridgeStructureAnchorageList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureAnchorage bridgeStructureAnchorage = new BridgeStructureAnchorage();
            bridgeStructureAnchorage.setPosition(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureAnchorage.setShape(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructureAnchorage.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureAnchorage.setBridgeInfoId(bridgeInfoId);
                bridgeStructureAnchorage = this.bridgeStructureAnchorageService.saveOrUpdate(bridgeStructureAnchorage);
            }
            bridgeStructureAnchorageList.add(bridgeStructureAnchorage);
        }
        bridgeInfoVO.setBridgeStructureAnchorageList(bridgeStructureAnchorageList);
    }

    /**
      * 提取桥梁结构信息-支座
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureSupport(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureSupport> bridgeStructureSupportList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureSupport bridgeStructureSupport = new BridgeStructureSupport();
            bridgeStructureSupport.setPosition(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureSupport.setShape(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructureSupport.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureSupport.setBridgeInfoId(bridgeInfoId);
                bridgeStructureSupport = this.bridgeStructureSupportService.saveOrUpdate(bridgeStructureSupport);
            }
            bridgeStructureSupportList.add(bridgeStructureSupport);
        }
        bridgeInfoVO.setBridgeStructureSupportList(bridgeStructureSupportList);
    }

    /**
      * 提取桥梁结构信息-桥梁防撞设施
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeStructureCollisionFacility(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeStructureCollisionFacility> bridgeStructureCollisionFacilityList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeStructureCollisionFacility bridgeStructureCollisionFacility = new BridgeStructureCollisionFacility();
            bridgeStructureCollisionFacility.setPosition(this.parseObjectToString(subColumnList.get(6)));
            bridgeStructureCollisionFacility.setShape(this.parseObjectToString(subColumnList.get(8)));
            bridgeStructureCollisionFacility.setMaterial(this.parseObjectToString(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeStructureCollisionFacility.setBridgeInfoId(bridgeInfoId);
                bridgeStructureCollisionFacility = this.bridgeStructureCollisionFacilityService.saveOrUpdate(bridgeStructureCollisionFacility);
            }
            bridgeStructureCollisionFacilityList.add(bridgeStructureCollisionFacility);
        }
        bridgeInfoVO.setBridgeStructureCollisionFacilityList(bridgeStructureCollisionFacilityList);
    }

    /**
      * 提取桥梁结构信息-桥梁养护处治记录
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeMaintenanceRecord(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeMaintenanceRecord> bridgeMaintenanceRecordList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeMaintenanceRecord bridgeMaintenanceRecord = new BridgeMaintenanceRecord();
            bridgeMaintenanceRecord.setEvaluateDate(this.parseObjectToDateStr(subColumnList.get(1)));
            bridgeMaintenanceRecord.setTreatmentType(this.parseObjectToString(subColumnList.get(2)));
            bridgeMaintenanceRecord.setTreatmentReason(this.parseObjectToString(subColumnList.get(3)));
            bridgeMaintenanceRecord.setTreatmentScope(this.parseObjectToString(subColumnList.get(4)));
            bridgeMaintenanceRecord.setProjectCost(this.parseObjectToString(subColumnList.get(5)));
            bridgeMaintenanceRecord.setFundSource(this.parseObjectToString(subColumnList.get(6)));
            bridgeMaintenanceRecord.setTreatmentQualityEvaluation(this.parseObjectToString(subColumnList.get(7)));
            bridgeMaintenanceRecord.setBuildUnit(this.parseObjectToString(subColumnList.get(8)));
            bridgeMaintenanceRecord.setDesignUnit(this.parseObjectToString(subColumnList.get(9)));
            bridgeMaintenanceRecord.setConstructionUnit(this.parseObjectToString(subColumnList.get(10)));
            bridgeMaintenanceRecord.setSupervisionUnit(this.parseObjectToString(subColumnList.get(11)));

            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                bridgeMaintenanceRecord.setBridgeInfoId(bridgeInfoId);
                bridgeMaintenanceRecord = this.bridgeMaintenanceRecordService.saveOrUpdate(bridgeMaintenanceRecord);
            }
            bridgeMaintenanceRecordList.add(bridgeMaintenanceRecord);
        }
        bridgeInfoVO.setBridgeMaintenanceRecordList(bridgeMaintenanceRecordList);
    }

    /**
      * 提取桥梁结构信息-桥梁检测评定历史
      * @author: yekuncai
      * @date: 2023/3/6 14:31
      * @return:
      */
    private void getImportBridgeDetectHistory(List<Object> columnList, BridgeInfoVO bridgeInfoVO)
    {
        BridgeInfo bridgeInfo = bridgeInfoVO.getBridgeInfo();
        String bridgeInfoId = bridgeInfo.getId();
        List<BridgeDetectHistory> bridgeDetectHistoryList = new ArrayList<>();
        for (Object columnObj : columnList)
        {
            List<Object> subColumnList = (List<Object>) columnObj;
            BridgeDetectHistory hridgeDetectHistory = new BridgeDetectHistory();
            hridgeDetectHistory.setEvaluateDate(this.parseObjectToDateStr(subColumnList.get(1)));
            hridgeDetectHistory.setDetectType(this.parseObjectToString(subColumnList.get(3)));
            hridgeDetectHistory.setBridgeEvaluateResult(this.parseObjectToString(subColumnList.get(5)));
            hridgeDetectHistory.setTreatmentStrategy(this.parseObjectToString(subColumnList.get(8)));
            hridgeDetectHistory.setNextDetectDate(this.parseObjectToDateStr(subColumnList.get(10)));
            if(Util.blank.isNotBlank(bridgeInfoId))
            {
                hridgeDetectHistory.setBridgeInfoId(bridgeInfoId);
                hridgeDetectHistory = this.bridgeDetectHistoryService.saveOrUpdate(hridgeDetectHistory);
            }
            bridgeDetectHistoryList.add(hridgeDetectHistory);
        }
        bridgeInfoVO.setBridgeDetectHistoryList(bridgeDetectHistoryList);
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
     * 将object转为string
     * 如果是/、空字符串、null，则返回""
     * @author: yekuncai
     * @date: 2023/2/21 9:14
     * @param object
     * @return:
     */
    private String parseObjectToDateStr(Object object)
    {
        String dateStr = String.valueOf(object);
        if(BaseUtils.blank.isNotBlank(dateStr) && !"/".equals(dateStr))
        {
            String format = "";
            try
            {
                Date date = null;
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                if(dateStr.contains("-"))
                {
                    date = sdf.parse(dateStr);
                }
                else if(dateStr.contains("."))
                {
                    sdf = new SimpleDateFormat("yyyy.MM.dd");
                    date = sdf.parse(dateStr);
                }
                else if(dateStr.contains("/"))
                {
                    sdf = new SimpleDateFormat("yyyy/MM/dd");
                    date = sdf.parse(dateStr);
                }
                else if(dateStr.contains("CST"))
                {
                    sdf = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.US);
                    date = sdf.parse(dateStr);
                }

                if(Util.blank.isNotBlank(date))
                {
                    sdf = new SimpleDateFormat("yyyy-MM-dd");
                    format = sdf.format(date);
                }

            }
            catch (ParseException e)
            {
                e.printStackTrace();
            }
            return format;
        }
        else
        {
            return "";
        }
    }

    /**
      * 如果字符串为空，则替换为"/"
      * @author: yekuncai
      * @date: 2023/3/7 16:24
      * @return:
      */
    private String getObjectString(Object object, String name)
    {
        String value = Util.reflect.getString(object, name);
        if(Util.blank.isNotBlank(value))
        {
            return value;
        }
        else
        {
            return "/";
        }
    }
}
