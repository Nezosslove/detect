package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.core.util.ExcelInUtils;
import com.gdctjt.backstage.core.util.ExcelUtils;
import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.BridgeDetectHistory;
import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.IBridgeDetectHistoryService;
import com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord.BridgeMaintenanceRecord;
import com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord.IBridgeMaintenanceRecordService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.BridgeStructureAbutment;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.IBridgeStructureAbutmentService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage.BridgeStructureAnchorage;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage.IBridgeStructureAnchorageService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.BridgeStructureBasics;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.IBridgeStructureBasicsService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility.BridgeStructureCollisionFacility;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility.IBridgeStructureCollisionFacilityService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.BridgeStructureDeckPaving;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.IBridgeStructureDeckPavingService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.BridgeStructureExpansionJoint;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.IBridgeStructureExpansionJointService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.BridgeStructureKingpost;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.IBridgeStructureKingpostService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.BridgeStructurePier;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.IBridgeStructurePierService;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.BridgeStructureSupport;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.IBridgeStructureSupportService;
import com.gdctjt.backstage.testdetect.taskregister.ImportResultVo;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.ApiModelProperty;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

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
    public BridgeInfoVO importBridgeExcel(String taskRegisterId, MultipartFile multipartFile)
    {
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
        return null;
    }

}
