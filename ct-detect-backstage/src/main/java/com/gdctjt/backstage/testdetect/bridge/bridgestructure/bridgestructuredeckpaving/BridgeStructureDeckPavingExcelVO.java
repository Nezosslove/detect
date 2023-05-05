package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructuredeckpaving;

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
 * 桥梁结构信息-桥面铺装ExcelVO
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Data
@ApiModel
public class BridgeStructureDeckPavingExcelVO
{

    @ApiModelProperty(value="序号")
    private Integer index;

    @ApiModelProperty(value="孔号")
    private String holeNum;

    @ApiModelProperty(value="材料")
    private String material;

}
