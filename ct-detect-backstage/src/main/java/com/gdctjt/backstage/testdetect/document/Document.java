package com.gdctjt.backstage.testdetect.document;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
import java.util.Date;

/**
 * 文件管理实体
 * @author qianxinghui
 * @date 2022/6/29 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_document")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_document set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_document set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class Document extends BackEntity
{

	@ApiModelProperty(value="模块名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '模块名称'"))
	private String modular;

	@ApiModelProperty(value="文件名")
	@Column(columnDefinition = ("varchar(255) COMMENT '文件名'"))
	private String fileName;

	@Column(name = "sortOrder", columnDefinition = ("bigint(20) COMMENT '排序'"))
	@ApiModelProperty(value="排序")
	private Long sortOrder;

	@ApiModelProperty(value="附件id")
	@Column(columnDefinition = ("varchar(255) COMMENT '附件id'"))
	private String sessionId;
}
