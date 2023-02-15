package com.gdctjt.backstage.testdetect.projectregister;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.annotation.SearchField;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;
import org.hibernate.validator.constraints.Length;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotBlank;
import java.util.Date;
import java.util.List;

/**
 * app项目登记实体
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_project_register")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_project_register set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_project_register set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class ProjectRegister extends BackEntity
{

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '委托日期'"))
	@ApiModelProperty(value="委托日期")
	public Date trustDate;

	@NotBlank
	@Length(max = 50)
	@ApiModelProperty(value="工程名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '工程名称'"))
	private String projectName;

	@NotBlank
	@Length(max = 20)
	@ApiModelProperty(value="委托单位")
	@Column(columnDefinition = ("varchar(255) COMMENT '委托单位'"))
	private String trustDept;

	@ApiModelProperty(value = "所属机构ids")
	@Transient
	private String deptIds;

	@ApiModelProperty(value = "所属机构名称")
	@Transient
	@SearchField(mappingField = "id", tableName = "ProjectRegisterDept", searchField = "deptName", resultField = "projectId")
	private String deptNames;

	@ApiModelProperty(value = "任务列表")
	@Transient
	private List<TaskRegister> taskRegisterList;
}
