package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost;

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
 * 桥梁结构信息-主梁-ExcelVO
 * @author yekuncai
 * @date 2023/3/7 15:05
 */
@Data
@ApiModel
public class BridgeStructureKingpostExcelVO
{

    @ApiModelProperty(value="序号")
    private Integer index;

    @ApiModelProperty(value="孔号")
    private String holeNum;

    @ApiModelProperty(value="结构形式")
    private String structuralForm;

    @ApiModelProperty(value="材料")
    private String material;

    @ApiModelProperty(value="空白单元格")
    private String empty = "/";
}
