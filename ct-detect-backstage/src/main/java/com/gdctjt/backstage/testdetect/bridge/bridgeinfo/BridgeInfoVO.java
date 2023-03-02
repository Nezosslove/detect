package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.testdetect.taskregister.ImportResult;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 桥梁基本信息VO
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Data
@ApiModel
public class BridgeInfoVO
{
    @ApiModelProperty(value="桥梁基本信息")
    BridgeInfo bridgeInfo;

}
