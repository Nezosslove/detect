package com.gdctjt.backstage.testdetect.datareturnrecord;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 试验数据回传记录表
 * @author leiyunhong
 */
@Entity
@Data
@ApiModel("试验数据回传记录")
@Table(name = "td_data_return_record")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_data_return_record set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_data_return_record set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class DataReturnRecord extends BackEntity
{
    @NotBlank
    @ApiModelProperty(value="设备编号")
    @Column(columnDefinition = ("varchar(64) COMMENT '设备编号'"))
    private String instrumentCode;

    @NotBlank
    @ApiModelProperty(value="所属机构id")
    @Column(columnDefinition = ("varchar(64) COMMENT '所属机构id'"))
    private String deptId;

    @ApiModelProperty(value="文件名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '文件名称'"))
    private String fileName;

    @ApiModelProperty(value="附件id")
    @Column(columnDefinition = ("varchar(255) COMMENT '附件id'"))
    private String sessionId;

    @ApiModelProperty(value="试验类型")
    @Column(columnDefinition = ("varchar(255) COMMENT '试验类型'"))
    private String testType;

    @ApiModelProperty(value="x轴数据类型")
    @Column(columnDefinition = ("varchar(255) COMMENT 'x轴数据'"))
    private String xDataType;

    @ApiModelProperty(value="y轴数据类型")
    @Column(columnDefinition = ("varchar(255) COMMENT 'y轴数据'"))
    private String yDataType;

    @ApiModelProperty(value="实验时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    @Column(columnDefinition = ("datetime COMMENT '实验时间'"))
    private Date testDate;

    @Transient
    @ApiModelProperty(value = "设备名称")
    private String instrumentName;
    @Transient
    @ApiModelProperty(value = "品牌型号")
    private String brandModel;
    @Transient
    @ApiModelProperty(value = "所属机构名称")
    private String deptName;

    /**
     * 试验类型获取表
     */
    public static final String TESTTYPE_TABLE = "ReportParam";
    /**
     * 试验类型获取字段
     */
    public static final String TESTTYPE_COLUMN = "TestPreceptName";
}
