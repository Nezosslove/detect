package com.gdctjt.backstage.testdetect.businesstable.recordreviewtable;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.core.model.BaseEntity;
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
 * @author houxiaohui
 * @date 2022/6/14 14:35
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "bs_tb_record_review_table")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
@ApiModel("试验检测Id对应业务表Id的中间表")
@SQLDelete(sql = "update bs_tb_record_review_table set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_tb_record_review_table set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class RecordReviewTable extends BaseEntity
{
    @Column(name="recordReviewId", columnDefinition=("varchar(64) COMMENT '试验检测id.'"))
    private String recordReviewId;

    @Column(name="objId", columnDefinition=("varchar(64) COMMENT '业务id.'"))
    private String objId;

    @Column(name="type", columnDefinition=("varchar(200) COMMENT '业务类型/类名.'"))
    private String type;

    @Column(name="reportName", columnDefinition=("varchar(200) COMMENT '报表名称.'"))
    private String reportName;

    @ApiModelProperty(value = "状态")
    @Column(columnDefinition = ("varchar(64) COMMENT '状态'"))
    private String status = "正常";
}
