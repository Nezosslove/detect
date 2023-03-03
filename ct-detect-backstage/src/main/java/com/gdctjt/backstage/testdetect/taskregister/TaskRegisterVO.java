package com.gdctjt.backstage.testdetect.taskregister;

import com.gdctjt.backstage.testdetect.bridge.bridgeinfo.BridgeInfoVO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.persistence.Transient;
import java.util.List;

/**
 * 任务登记VO
 * @author yekuncai
 * @date 2023/2/23 16:32
 */
@Data
@ApiModel
public class TaskRegisterVO
{
    @ApiModelProperty(value = "任务登记")
    TaskRegister taskRegister;

    @ApiModelProperty(value = "桥梁基本信息VO")
    BridgeInfoVO bridgeInfoVO;
}
