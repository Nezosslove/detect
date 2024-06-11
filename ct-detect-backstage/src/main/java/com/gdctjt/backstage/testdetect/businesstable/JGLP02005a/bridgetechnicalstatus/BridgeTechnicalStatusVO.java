package com.gdctjt.backstage.testdetect.businesstable.JGLP02005a.bridgetechnicalstatus;

import com.gdctjt.core.annotation.FieldMetadataAnno;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.hibernate.validator.constraints.Range;

import javax.persistence.Column;
import java.math.BigDecimal;

/**
 * 桥梁检测评定历史-ExcelVO
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Data
@ApiModel
public class BridgeTechnicalStatusVO
{
    @ApiModelProperty(value="数量第1行")
    @Range(min = 0)
    private Integer numRow1;

    @ApiModelProperty(value="数量第2行")
    @Range(min = 0)
    private Integer numRow2;

    @ApiModelProperty(value="数量第3行")
    @Range(min = 0)
    private Integer numRow3;

    @ApiModelProperty(value="数量第4行")
    @Range(min = 0)
    private Integer numRow4;

    @ApiModelProperty(value="数量第5行")
    @Range(min = 0)
    private Integer numRow5;

    @ApiModelProperty(value="数量第6行")
    @Range(min = 0)
    private Integer numRow6;

    @ApiModelProperty(value="数量第7行")
    @Range(min = 0)
    private Integer numRow7;

    @ApiModelProperty(value="数量第8行")
    @Range(min = 0)
    private Integer numRow8;

    @ApiModelProperty(value="数量第9行")
    @Range(min = 0)
    private Integer numRow9;

    @ApiModelProperty(value="数量第10行")
    @Range(min = 0)
    private Integer numRow10;

    @ApiModelProperty(value="数量第11行")
    @Range(min = 0)
    private Integer numRow11;

    @ApiModelProperty(value="数量第12行")
    @Range(min = 0)
    private Integer numRow12;

    @ApiModelProperty(value="数量第13行")
    @Range(min = 0)
    private Integer numRow13;

    @ApiModelProperty(value="数量第14行")
    @Range(min = 0)
    private Integer numRow14;

    @ApiModelProperty(value="数量第15行")
    @Range(min = 0)
    private Integer numRow15;

    @ApiModelProperty(value="数量第16行")
    @Range(min = 0)
    private Integer numRow16;

    @ApiModelProperty(value="数量第17行")
    @Range(min = 0)
    private Integer numRow17;

    @ApiModelProperty(value="数量第18行")
    @Range(min = 0)
    private Integer numRow18;

    @ApiModelProperty(value="数量第19行")
    @Range(min = 0)
    private Integer numRow19;

    @ApiModelProperty(value="数量第20行")
    @Range(min = 0)
    private Integer numRow20;

}
