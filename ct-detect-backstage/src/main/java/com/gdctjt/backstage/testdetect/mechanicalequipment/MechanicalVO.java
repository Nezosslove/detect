package com.gdctjt.backstage.testdetect.mechanicalequipment;

import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import java.math.BigDecimal;

/**
 * 力学数据实体类
 * @author qianxinghui
 * @date 2023-02-17 08:37:09
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MechanicalVO extends BackEntity
{
    @ApiModelProperty(value="位置值")
    private String PositionValue;

    @ApiModelProperty(value="测试编号")
    private String TestNo;

    @ApiModelProperty(value="扩展值")
    private String ExtendValue;

    @ApiModelProperty(value="按步")
    private String CtrlStep;

    @ApiModelProperty(value="测试时间")
    private String PlayTime;

    @ApiModelProperty(value="负荷值")
    private String LoadValue;

    @ApiModelProperty(value="大变形值")
    private BigDecimal BigDeformValue;

    @ApiModelProperty(value="扩展设备6")
    private BigDecimal ExtendDevice6;

    @ApiModelProperty(value="扩展设备5")
    private BigDecimal ExtendDevice5;

    @ApiModelProperty(value="id")
    private String ID;

    @ApiModelProperty(value="扩展设备4")
    private BigDecimal ExtendDevice4;

    @ApiModelProperty(value="扩展设备3")
    private BigDecimal ExtendDevice3;

    @ApiModelProperty(value="扩展设备2")
    private BigDecimal ExtendDevice2;

    @ApiModelProperty(value="变形开关")
    private String DeformSwitch;

    @ApiModelProperty(value="扩展设备1")
    private BigDecimal ExtendDevice1;

    /**
     * 排序.
     */
    @Column(name = "sortOrder", columnDefinition = ("bigint(20) COMMENT '排序'"))
    private Long sortOrder;
}
