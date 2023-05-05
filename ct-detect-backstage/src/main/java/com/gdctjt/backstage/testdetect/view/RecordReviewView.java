package com.gdctjt.backstage.testdetect.view;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.io.Serializable;
import java.util.Date;

/**
 * 试验检测实体
 * @author zhangke
 * @date 2022/4/1 14:08
 */
@Data
@Entity
//worker_info_wrapper_view 对应数据库名为 worker_info_wrapper_view 的视图
//要先将视图创建出来，否则 JPA 会自动创建表
/*
创建视图语句
create VIEW record_review_view
as
select t6.*,f.dept_name from
(
	select t5.*,e.user_name as user_names from
	(
		select t4.*,d.user_name as review from
		(
			select t3.*,c.user_name as record from
			(
				select t1.id as record_review_id,t1.obj_id,t1.project_name,t1.project_id,t1.task_register_name,t1.task_register_id,t1.record_code,t1.table_name,t2.equipment_no,t2.date as detect_date,create_date from
				(
					select a.instrument_code,a.id,b.obj_id,a.project_name,a.project_id,a.task_register_name,a.task_register_id,a.record_code,a.table_name,a.create_date from bs_record_review a LEFT JOIN bs_tb_record_review_table b on b.record_review_id = a.id
					where a.del_flag = 1 and b.del_flag = 1
				)t1
				LEFT JOIN
				(
					select t.* from
					(
						SELECT id,detect_date as date,record_review_id,instrument_name as equipment_no FROM bs_tb_bridge_technical_condition
						UNION all
						SELECT id,detect_date as date,record_review_id,instrument_code as equipment_no FROM bs_tb_culvert_technical_status
						UNION all
						SELECT id,detect_date as date,record_review_id,null as equipment_no FROM bs_tb_culvert_technical_status_img
						UNION all
						SELECT id,detect_date as date,record_review_id,instrument_code as equipment_no FROM bs_tb_bridge_technical_status
						UNION all
						SELECT id,detect_date as date,record_review_id,null as equipment_no FROM bs_tb_bridge_technical_condition_schedule
						UNION all
						SELECT id,detect_date as date,record_review_id,equipment_no FROM bs_tb_soil_limit_moisture
						UNION all
						SELECT id,detect_date as date,record_review_id,equipment_no FROM bs_tb_cement_water_condense
						UNION all
						SELECT id,detect_date as date,record_review_id,instrument_code as equipment_no FROM bs_tb_tunnel_technical_status
						UNION all
						SELECT id,detect_date as date,record_review_id,null as equipment_no FROM bs_tb_tunnel_technical_status_img
					)t
				)t2  on t1.id = t2.record_review_id and t1.obj_id=t2.id
			)t3 LEFT JOIN bs_record_user c on c.bus_key = t3.obj_id
		)t4 LEFT JOIN bs_review_user d on d.bus_key = t4.obj_id
	)t5 LEFT JOIN bs_detect_user e on e.bus_key = t5.obj_id
)t6 LEFT JOIN (SELECT project_id,group_concat(dept_name) as dept_name from bs_project_register_dept WHERE del_flag='1' GROUP BY project_id) f on f.project_id = t6.project_id
*/
@Table(name = "record_review_view")
@ApiModel
public class RecordReviewView implements Serializable
{

	@ApiModelProperty(value = "试验检测id")
	@Column(name = "record_review_id", columnDefinition = ("varchar(64) COMMENT 'record_review_id'"))
	private String recordReviewId;

	@Id
	@ApiModelProperty(value = "记录表id")
	@Column(name = "obj_id", columnDefinition = ("varchar(64) COMMENT 'obj_id'"))
	private String objId;

	@ApiModelProperty(value="工程名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '工程名称'"))
	private String projectName;

	@ApiModelProperty(value="任务登记名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '任务登记名称'"))
	public String taskRegisterName;

	@ApiModelProperty(value="任务登记id")
	@Column(columnDefinition = ("varchar(255) COMMENT '任务登记id'"))
	public String taskRegisterId;

	@ApiModelProperty(value="记录编号")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录编号'"))
	private String recordCode;

	@ApiModelProperty(value="项目id")
	@Column(columnDefinition = ("varchar(255) COMMENT '项目id'"))
	public String projectId;

	@ApiModelProperty(value="所属机构")
	@Column(columnDefinition = ("varchar(255) COMMENT '所属机构'"))
	public String deptName;

	@ApiModelProperty(value="表名称")
	@Column(columnDefinition = ("varchar(255) COMMENT '表名称'"))
	private String tableName;

	@ApiModelProperty(value="主要仪器")
	@Column(columnDefinition = ("varchar(255) COMMENT '主要仪器'"))
	private String equipmentNo;

	@JsonFormat(pattern = "yyyy-MM-dd", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd")
	@Column(columnDefinition = ("datetime COMMENT '记录日期'"))
	@ApiModelProperty(value="记录日期")
	private Date detectDate;

	/**
	 * 创建日期.
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
	@JSONField(format="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	@Column(name = "createDate", columnDefinition = ("datetime COMMENT '创建日期.'"))
	public Date createDate;

	@ApiModelProperty(value="记录")
	@Column(columnDefinition = ("varchar(255) COMMENT '记录'"))
	private String record;

	@ApiModelProperty(value="复核")
	@Column(columnDefinition = ("varchar(255) COMMENT '复核'"))
	private String review;

	@ApiModelProperty(value = "检测人")
	@Column(columnDefinition = ("varchar(255) COMMENT '检测人'"))
	private String userNames;

}
