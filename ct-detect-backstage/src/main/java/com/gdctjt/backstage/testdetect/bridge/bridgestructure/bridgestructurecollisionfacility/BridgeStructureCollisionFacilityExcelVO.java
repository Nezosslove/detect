package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * 桥梁结构信息-桥梁防撞设施ExcelVO
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Data
@ApiModel
public class BridgeStructureCollisionFacilityExcelVO
{

    @ApiModelProperty(value="序号")
    private Integer index;

    @ApiModelProperty(value="位置")
    private String position;

    @ApiModelProperty(value="形式")
    private String shape;

    @ApiModelProperty(value="材料")
    private String material;

}
