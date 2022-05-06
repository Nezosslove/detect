package com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseTreeEntity;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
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
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 记录表分类实体
 * @author linjianhui
 * @date 2022/4/14 14:08
 */
@Entity
@Data
@ApiModel(value = "记录表分类实体")
@Table(name = "ct_sys_record_chart_classify")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update ct_sys_record_chart_classify set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update ct_sys_record_chart_classify set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class RecordChartClassify extends BaseTreeEntity
{
	@NotBlank(message = "名称不能为空")
	@ApiModelProperty(value="名称", required = true)
	@Column(name = "name", columnDefinition = ("varchar(255) COMMENT '名称'"))
	private String name;

	@ApiModelProperty(value="编号")
	@Column(name = "code", columnDefinition = ("varchar(255) COMMENT '编号'"))
	private String code;

	@NotNull(message = "层级不能为空")
	@ApiModelProperty(value="层级", required = true)
	@Column(name = "grade", columnDefinition = ("bigint(20) COMMENT '层级'"))
	private Long grade;

	@Override
	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setParentId(getParentId());
		ztree.setParentIds(getParentIds());
		if(Util.blank.isNotBlank(getCode()))
		{
			ztree.setCode(getCode());
			ztree.setText(getCode() + " " + getName());
		}
		else
		{
			ztree.setCode("");
			ztree.setText(getName());
		}
		ztree.setGrade(getGrade());
		return ztree;
	}
}
