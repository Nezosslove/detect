package com.gdctjt.backstage.testdetect.mechanicalequipment;

import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.persistence.Column;
import java.math.BigDecimal;

/**
 * 力学设备文件路径实体类
 * @author qianxinghui
 * @date 2023-02-17 08:37:09
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MechanicalSimpleVO extends BackEntity
{
    @ApiModelProperty(value="设备名称")
    private String instrumentName;

    @ApiModelProperty(value="设备id")
    private String instrumentId;

    @ApiModelProperty(value="路径")
    private String path;

}
