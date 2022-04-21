package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig.tablecode;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
 * 表编号实体
 * @author linjianhui
 * @date 2022/4/19 14:08
 */
@Entity
@Data
@ApiModel(value = "表编号实体")
@Table(name = "ct_sys_record_chart_config_table_code")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update ct_sys_record_chart_config_table_code set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update ct_sys_record_chart_config_table_code set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class TableCode extends BaseEntity
{
	@ApiModelProperty(value="表编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '表编号'"))
	private String tableCode;

	@ApiModelProperty(value="记录表配置id")
	@Column(columnDefinition = ("text COMMENT '记录表配置id'"))
	private String recordChartConfigId;
}
