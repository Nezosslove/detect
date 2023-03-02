package com.gdctjt.backstage.sys.bs.recordchart.recordchartconfig;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.constants.Constant;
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
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * 记录表配置实体
 * @author linjianhui
 * @date 2022/4/18 14:08
 */
@Entity
@Data
@ApiModel(value = "记录表配置实体")
@Table(name = "ct_sys_record_chart_config")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update ct_sys_record_chart_config set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update ct_sys_record_chart_config set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class RecordChartConfig extends BackEntity
{
	@NotBlank(message = "表名称不能为空")
	@ApiModelProperty(value="表名称", required = true)
	@Column(columnDefinition = ("varchar(255) COMMENT '表名称'"))
	private String tableName;

	@NotBlank(message = "所属分类不能为空")
	@ApiModelProperty(value="所属分类ids")
	@Column(columnDefinition = ("text COMMENT '所属分类ids'"))
	private String classifyIds;

	@NotNull(message = "排序不能为空")
	@Column(columnDefinition = ("varchar(10) COMMENT '排序'"))
	@ApiModelProperty(value="排序")
	private String sortOrder;

	//前端据此进行跳转到对应的表
	@Column(columnDefinition = ("varchar(255) COMMENT '模板'"))
	@ApiModelProperty(value="模板")
	private String template;

	@NotBlank(message = "是否离线不能为空")
	@ApiModelProperty(value="是否离线")
	@Column(columnDefinition = ("varchar(10) COMMENT '是否离线'"))
	private String isOffline;

	@ApiModelProperty(value="是否支持导入导出数据")
	@Column(columnDefinition = ("varchar(1) COMMENT '是否支持导入导出数据'"))
	private String isExport = Constant.operate.No;

	@Transient
	@ApiModelProperty(value="表编号idList")
	private List<String> tableCodeList;

	@Transient
	@ApiModelProperty(value="表编号名称")
	private String tableCodeNames;

	@Transient
	@ApiModelProperty(value="所属分类名称")
	private String classifyNames;


	// 是否离线
	public static final String OFFLINE_YES = "是";
	public static final String OFFLINE_NO = "否";

	public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setCode(getTemplate());
		ztree.setFlag(getIsOffline());
		return ztree;
	}
}
