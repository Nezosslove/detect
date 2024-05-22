package com.gdctjt.backstage.testdetect.inspectionreport.cellrenderdatagroup;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 设备VO
 * @author leiyunhong
 */
@Data
@ApiModel("部件分类VO")
public class CellRenderDataGroupVO
{

    @ApiModelProperty(value="部件名称")
    private String partName;

    @ApiModelProperty(value="构件编号")
    private String componentNo;

    @ApiModelProperty(value="缺损类型")
    private String diseaseType;

    @ApiModelProperty(value="标度")
    private String scale;

    @ApiModelProperty(value="构件评分")
    private String componentScore;

    @ApiModelProperty(value = "部件评分")
    private String partScore;

}
