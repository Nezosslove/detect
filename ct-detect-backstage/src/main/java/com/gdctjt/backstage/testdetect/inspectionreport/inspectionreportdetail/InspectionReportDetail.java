package com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.model.BackEntity;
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

/** 桥梁检测报告管理构件列表
 * @author qianxinghui
 * @date 2024/5/14 16:11
 */
@Entity
@Data
@ApiModel("桥梁检测报告管理构件列表")
@Table(name = "td_inspectionreport_detail")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_inspectionreport_detail set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_inspectionreport_detail set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class InspectionReportDetail extends BackEntity
{

    @ApiModelProperty(value = "报告id")
    @Column(columnDefinition = ("varchar(200) COMMENT '报告id'"))
    private String inspectionReportId;

    @Dict("partName")
    @ApiModelProperty(value="部件")
    @Column(columnDefinition = ("varchar(50) COMMENT '部件'"))
    private String partName;

    @ApiModelProperty(value="构件名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '构件名称'"))
    private String componentName;

    @ApiModelProperty(value="排序")
    @Column(columnDefinition = ("varchar(255) COMMENT '排序'"))
    private Long sortOrder;



}
