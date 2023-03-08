package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.testdetect.bridge.bridgedetecthistory.BridgeDetectHistory;
import com.gdctjt.backstage.testdetect.bridge.bridgemaintenancerecord.BridgeMaintenanceRecord;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureabutment.BridgeStructureAbutment;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureanchorage.BridgeStructureAnchorage;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics.BridgeStructureBasics;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility.BridgeStructureCollisionFacility;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving.BridgeStructureDeckPaving;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructureexpansionjoint.BridgeStructureExpansionJoint;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost.BridgeStructureKingpost;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurepier.BridgeStructurePier;
import com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuresupport.BridgeStructureSupport;
import com.gdctjt.backstage.testdetect.taskregister.ImportResult;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 桥梁基本信息VO
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Data
@ApiModel
public class BridgeInfoVO
{
    @ApiModelProperty(value="桥梁基本信息")
    BridgeInfo bridgeInfo;

    @ApiModelProperty(value="桥梁结构信息-主梁")
    List<BridgeStructureKingpost> bridgeStructureKingpostList;

    @ApiModelProperty(value="桥梁结构信息-桥面铺装")
    List<BridgeStructureDeckPaving> bridgeStructureDeckPavingList;

    @ApiModelProperty(value="桥梁结构信息-伸缩缝")
    List<BridgeStructureExpansionJoint> bridgeStructureExpansionJointList;

    @ApiModelProperty(value="桥梁结构信息-桥台")
    List<BridgeStructureAbutment> bridgeStructureAbutmentList;

    @ApiModelProperty(value="桥梁结构信息-桥墩")
    List<BridgeStructurePier> bridgeStructurePierList;

    @ApiModelProperty(value="桥梁结构信息-基础")
    List<BridgeStructureBasics> bridgeStructureBasicsList;

    @ApiModelProperty(value="桥梁结构信息-锚碇（悬索桥）")
    List<BridgeStructureAnchorage> bridgeStructureAnchorageList;

    @ApiModelProperty(value="桥梁结构信息-支座")
    List<BridgeStructureSupport> bridgeStructureSupportList;

    @ApiModelProperty(value="桥梁结构信息-桥梁防撞设施")
    List<BridgeStructureCollisionFacility> bridgeStructureCollisionFacilityList;

    @ApiModelProperty(value="桥梁检测评定历史")
    List<BridgeDetectHistory> bridgeDetectHistoryList;

    @ApiModelProperty(value="桥梁养护处治记录")
    List<BridgeMaintenanceRecord> bridgeMaintenanceRecordList;


}
