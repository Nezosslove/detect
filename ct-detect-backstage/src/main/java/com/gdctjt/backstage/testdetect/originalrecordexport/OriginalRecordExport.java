package com.gdctjt.backstage.testdetect.originalrecordexport;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
import com.gdctjt.core.annotation.SearchField;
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

/**
 * 原始记录导出实体
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_original_record_export")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_original_record_export set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_original_record_export set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class OriginalRecordExport extends BackEntity
{

	@ApiModelProperty(value="任务登记id")
	@Column(columnDefinition = ("varchar(255) COMMENT '任务登记id'"))
	private String taskRegisterId;

	@Transient
	@SearchField(mappingField = "taskRegisterId", tableName = "TaskRegister", searchField = "projectName" , serviceName = "ct-detect-backstage")
	@ApiModelProperty(value="工程名称")
	private String projectName;

	@ApiModelProperty(value="委托单位")
	@Column( columnDefinition = ("varchar(255) COMMENT '委托单位'"))
	private String trustDept;

	@ApiModelProperty(value="检测内容")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测内容'"))
	public String detectContent;

	@ApiModelProperty(value = "报告名称及编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '报告名称及编号'"))
	private String reportName;

	@ApiModelProperty(value = "记录页数")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录页数'"))
	private String pages;

	@ApiModelProperty(value = "电子记录")
	@Column(columnDefinition = ("varchar(255) COMMENT '电子记录'"))
	private String electronicRecord;
}
