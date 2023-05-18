package com.gdctjt.backstage.testdetect.laboratorymanager;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.annotation.Dict;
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
import java.math.BigDecimal;

/**
 * 实验室信息管理（场所信息管理）
 * 2023.5.8 变更为场所信息管理模块
 * @author leiyunhong
 * @date 2023-02-20 11:26:50
 */
@Entity
@Data
@ApiModel("实验室信息管理（场所管理）")
@Table(name = "bs_laboratory_manager")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_laboratory_manager set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_laboratory_manager set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class LaboratoryManager extends BackEntity
{
    @ApiModelProperty(value = "机构Id")
    @Column(columnDefinition = ("varchar(36) COMMENT '机构Id'"))
    private String deptId;

    @ApiModelProperty(value = "机构名称（场所类型）")
    @Column(columnDefinition = ("varchar(255) COMMENT '机构名称（场所类型）'"))
    private String deptName;

    @Dict("locationType")
    @ApiModelProperty(value = "场所类型")
    @Column(columnDefinition = ("varchar(36) COMMENT '场所类型'"))
    private String type;

    @ApiModelProperty(value = "所在地")
    @Column(columnDefinition = ("varchar(255) COMMENT '所在地'"))
    private String location;

    @ApiModelProperty(value = "持证人员数")
    @Column(columnDefinition = ("int COMMENT '持证人员数'"))
    private Integer certifiedPersonNum;

    @ApiModelProperty(value = "占地面积")
    @Column(columnDefinition = ("decimal(8,2) COMMENT '占地面积'"))
    private BigDecimal areaCovered;

    @ApiModelProperty(value = "授权参数数量")
    @Column(columnDefinition = ("int COMMENT '授权参数数量'"))
    private Integer authorizationNum;

    @ApiModelProperty(value = "负责人")
    @Column(columnDefinition = ("varchar(255) COMMENT '负责人'"))
    private String principal;

    @ApiModelProperty(value = "联系方式")
    @Column(columnDefinition = ("varchar(255) COMMENT '联系方式'"))
    private String contact;

    @ApiModelProperty(value = "地图描点")
    @Column(columnDefinition = ("varchar(255) COMMENT '地图描点'"))
    private String mapPoint;

    @Dict("projectCompleteStatus")
    @ApiModelProperty(value = "项目完成状态")
    @Column(columnDefinition = ("varchar(36) COMMENT '项目完成状态'"))
    private String projectCompleteStatus;
    
    
    public ZtreeEntity toTypeZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId() + Constant.operate.ROOT);
		ztree.setParentId("");
		ztree.setParentIds("");
		ztree.setText(getType());
		ztree.setIconSkin("id card");
		ztree.setType("type");
		return ztree;
	}
    
    public ZtreeEntity toZtree()
	{
		ZtreeEntity ztree = new ZtreeEntity();
		ztree.setId(getId());
		ztree.setSourceId(getDeptId());
		ztree.setParentId(getId() + Constant.operate.ROOT);
		ztree.setParentIds(getId() + Constant.operate.ROOT);
		ztree.setText(getDeptName());
		ztree.setIconSkin("id card");
		ztree.setType("LaboratoryManager");
		return ztree;
	}
}
