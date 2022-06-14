package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 记录人员签名实体
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_record_user")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_record_user set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_record_user set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@TableMetadataAnno(code = "RecordUser", name = "记录人签名表")
public class RecordUser extends BackEntity
{
	@NotBlank
	@ApiModelProperty(value="业务数据id，即各表保存后的Id")
	@Column(columnDefinition = ("varchar(64) COMMENT '业务数据id'"))
	private String busKey;

	@ApiModelProperty(value="试验检测实体id")
	@Column(columnDefinition = ("varchar(64) COMMENT '试验检测实体id'"))
	private String recordReviewId;

	@NotBlank
	@ApiModelProperty(value="用户id")
	@Column(columnDefinition = ("varchar(255) COMMENT '用户id'"))
	private String userId;

	@ApiModelProperty(value="用户名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '用户名称'"))
	private String userName;

	@NotBlank
	@ApiModelProperty(value = "当前位置")
	@Column(columnDefinition = ("varchar(500)  COMMENT '当前位置'"))
	private String currentPlace;

	@NotBlank
	@ApiModelProperty(value="签名sessionId")
	@Column(columnDefinition = ("varchar(64) COMMENT '签名sessionId'"))
	private String signSessionId;

	@ApiModelProperty(value="记录签名url")
	@Column(columnDefinition = ("varchar(200) COMMENT '记录签名url'"))
	private String signUrl;

	@NotBlank
	@ApiModelProperty(value = "自拍照sessionId")
	@Column(columnDefinition = ("varchar(64) COMMENT '自拍照sessionId'"))
	private String imgSessionId;

	@ApiModelProperty(value = "自拍照url")
	@Column(columnDefinition = ("varchar(255) COMMENT '自拍照url'"))
	private String imgUrl;

	@FieldMetadataAnno(keys = {"字段名称"}, values = {"修改人"})
	@ApiModelProperty(value = "修改人")
	@Column(columnDefinition = ("varchar(255) COMMENT '修改人'"))
	private String modifier;

	@FieldMetadataAnno(keys = {"字段名称"}, values = {"修改时间"})
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "modifyDate", columnDefinition = ("datetime COMMENT '修改时间'"))
	public Date modifyDate;

}
