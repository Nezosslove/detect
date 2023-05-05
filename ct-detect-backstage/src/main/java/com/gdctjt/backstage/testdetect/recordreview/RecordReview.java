package com.gdctjt.backstage.testdetect.recordreview;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.model.BackEntity;
import com.gdctjt.core.model.ZtreeEntity;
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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 试验检测实体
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

	@ApiModelProperty(value="工程名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '工程名称'"))
	private String projectName;

	@ApiModelProperty(value="任务登记名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '任务登记名称'"))
	public String taskRegisterName;

	@ApiModelProperty(value="工程id")
	@Column(columnDefinition = ("varchar(255) COMMENT '工程id'"))
	public String projectId;

	@ApiModelProperty(value="记录编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
	private String recordCode;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '记录日期，检测日期'"))
	@ApiModelProperty(value="记录日期，检测日期")
	private Date recordDate;

	@ApiModelProperty(value="记录表配置id")
	@Column(columnDefinition = ("varchar(64) COMMENT '记录表配置id'"))
	private String recordChartConfigId;

	@ApiModelProperty(value="全表名称（带编号）")
	@Column(columnDefinition = ("varchar(255) COMMENT '全表名称（带编号）'"))
	private String fullTableName;

	@ApiModelProperty(value="表名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '表名称'"))
	private String tableName;

	//前端据此进行跳转到对应的表
	@Column(columnDefinition = ("varchar(255) COMMENT '模板'"))
	@ApiModelProperty(value="模板")
	private String template;

	@ApiModelProperty(value = "状态")
	@Column(columnDefinition = ("varchar(64) COMMENT '状态'"))
	private String status;

	@ApiModelProperty(value = "创建人用户Id")
	@Column(columnDefinition = ("varchar(64) COMMENT '创建人用户'"))
	private String createUserId;

	@ApiModelProperty(value = "主要仪器")
	@Column(columnDefinition = ("varchar(255) COMMENT '主要仪器'"))
	private String instrumentCode;

	@ApiModelProperty(value="记录")
	@Column(columnDefinition = ("text COMMENT '记录'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"记录"})
	private String recordUserName;

	@ApiModelProperty(value = "记录人id")
	@Column(columnDefinition = ("text COMMENT '记录人id'"))
	private String recordUserId;

	@ApiModelProperty(value = "检测人")
	@Column(columnDefinition = ("text COMMENT '检测人'"))
	private String userNames;

	@ApiModelProperty(value = "检测人ids")
	@Column(columnDefinition = ("text COMMENT '检测人ids'"))
	private String userIds;

	@ApiModelProperty(value="复核")
	@Column(columnDefinition = ("text COMMENT '复核'"))
	@FieldMetadataAnno(keys = {"字段名称"}, values = {"复核"})
	private String reviewUserName;

	@ApiModelProperty(value = "复核id")
	@Column(columnDefinition = ("text COMMENT '复核id'"))
	private String reviewUserId;

	/*******************************/
	@ApiModelProperty(value = "更新人用户id")
	@Column(name = "updateUserId", columnDefinition = ("varchar(64) COMMENT '更新人用户id'"))
	private String updateUserId;
	/*****************************/


	@Transient
	@ApiModelProperty("对应的业务表表实体Id")
	private String tableRealId;

	@Transient
	@ApiModelProperty("共几页")
	private String pageNum;


	@Transient
	@ApiModelProperty(value = "状态拼接")
	private String statusTable;

	@Transient
	@ApiModelProperty("路径拼接")
	private String recordType;

	/**
	 * 自定义按钮.
	 */
	@Transient
	private List<String> showTableBtns = new ArrayList<String>();

	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setCode(getTemplate());
		return ztree;
	}
}
