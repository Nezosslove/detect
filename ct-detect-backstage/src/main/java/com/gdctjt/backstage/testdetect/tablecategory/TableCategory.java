package com.gdctjt.backstage.testdetect.tablecategory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseTreeEntity;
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

/**
 * 表类型 entity
 * @author zhangke
 * @date 2021/1/7 8:51
 */
@Entity
@Table(name = "bs_table_category")
@Data
@EqualsAndHashCode(callSuper = false)
@SQLDelete(sql = "update bs_table_category set del_flag = '0' where id=?")
@SQLDeleteAll(sql = "update bs_table_category set del_flag = '0' where id=?")
@Where(clause = "del_flag = '1' ")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
@ApiModel
public class TableCategory extends BaseTreeEntity
{

	@ApiModelProperty(value = "编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '编号'"))
	private String code;

	@ApiModelProperty(value = "表名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '名称'"))
	private String tableName;

	@ApiModelProperty(value = "表类名")
	@Column(columnDefinition = ("varchar(255) COMMENT '表类名'"))
	private String className;

	@ApiModelProperty(value = "路由")
	@Column(columnDefinition = ("varchar(64) COMMENT '路由'"))
	private String router;


	@Override
	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getParentId());
		ztree.setParentIds(getParentIds());
		ztree.setText(getTableName());
		ztree.setType(getClassName());
		ztree.setCode(getCode());
		ztree.setIconSkin("ct-icon-type2-light-blue");
		return ztree;
	}
}