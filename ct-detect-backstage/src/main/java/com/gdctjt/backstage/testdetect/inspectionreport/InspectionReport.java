package com.gdctjt.backstage.testdetect.inspectionreport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.testdetect.inspectionreport.inspectionreportdetail.InspectionReportDetail;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import java.util.ArrayList;
import java.util.List;

/** 桥梁检测报告管理
 * @author houxiaohui
 * @date 2022/6/28 16:11
 */
@Entity
@Data
@ApiModel("桥梁检测报告管理")
@Table(name = "td_inspectionreport")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_inspectionreport set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_inspectionreport set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class InspectionReport extends BackEntity
{

    @ApiModelProperty(value = "报告名称")
    @Column(columnDefinition = ("varchar(200) COMMENT '报告名称'"))
    private String name;

    @ApiModelProperty(value="工程id")
    @Column(columnDefinition = ("varchar(255) COMMENT '工程id'"))
    private String projectId;

    @ApiModelProperty(value="工程名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '工程名称'"))
    private String projectName;

    @ApiModelProperty(value="任务登记名称")
    @Column(columnDefinition = ("varchar(500) COMMENT '任务登记名称'"))
    private String taskRegisterName;

    @ApiModelProperty(value="任务登记id")
    @Column(columnDefinition = ("varchar(500) COMMENT '任务登记id'"))
    private String taskRegisterId;

    @ApiModelProperty(value="桥梁基本信息")
    @Column(columnDefinition = ("varchar(255) COMMENT '桥梁基本信息'"))
    private String bridgeInfoName;

    @ApiModelProperty(value="任务id")
    @Column(columnDefinition = ("varchar(255) COMMENT '桥梁基本信息id'"))
    private String taskId;

    @ApiModelProperty(value="桥梁基本信息id")
    @Column(columnDefinition = ("varchar(255) COMMENT '桥梁基本信息id'"))
    private String bridgeInfoId;

    @Dict("reportStatus")
    @ApiModelProperty(value = "报告生成状态")
    @Column(columnDefinition = ("varchar(64) COMMENT '报告生成状态'"))
    private String status ;

    @ApiModelProperty(value="文件关联sessionId")
    @Column(name = "sessionId", columnDefinition = ("varchar(255) COMMENT '文件关联sessionId'"))
    private String sessionId;

    @Transient
    @ApiModelProperty("构件列表")
    private List<InspectionReportDetail> inspectionReportDetailList;
    /**
     * 自定义按钮.
     */
    @Transient
    private List<String> showTableBtns = new ArrayList<String>();
}
