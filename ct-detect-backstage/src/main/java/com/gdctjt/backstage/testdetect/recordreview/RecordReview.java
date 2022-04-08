package com.gdctjt.backstage.testdetect.recordreview;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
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
import java.util.Date;

/**
 * 记录与复核实体
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_record_review")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_record_review set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_record_review set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class RecordReview extends BackEntity
{

	@ApiModelProperty(value="任务登记id")
	@Column(columnDefinition = ("varchar(255) COMMENT '任务登记id'"))
	private String taskRegisterId;

	@Transient
	@SearchField(mappingField = "taskRegisterId", tableName = "TaskRegister", searchField = "projectName" , serviceName = "ct-detect-backstage")
	@ApiModelProperty(value="工程名称")
	private String projectName;

	@ApiModelProperty(value="表类别id")
	@Column(columnDefinition = ("varchar(64) COMMENT '表类别id'"))
	private String tableCategoryId;

	@ApiModelProperty(value="记录编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
	private String recordCode;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '委托日期'"))
	@ApiModelProperty(value="记录日期")
	public Date recordDate;

	@ApiModelProperty(value="表名称")
	@Column(columnDefinition = ("varchar(500) COMMENT '表名称'"))
	private String tableName;


	@ApiModelProperty(value = "检测人")
	@Column(columnDefinition = ("text COMMENT '检测人'"))
	private String userNames;

	@ApiModelProperty(value = "检测人ids")
	@Column(columnDefinition = ("text COMMENT '检测人ids'"))
	private String userIds;

	@ApiModelProperty(value = "状态")
	@Column(columnDefinition = ("varchar(255) COMMENT '状态'"))
	private String status;
}
