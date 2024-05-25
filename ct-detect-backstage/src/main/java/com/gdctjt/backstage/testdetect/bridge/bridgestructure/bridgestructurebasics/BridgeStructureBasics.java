package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurebasics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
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

/**
 * 桥梁结构信息-基础
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_bridge_structure_basics")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_bridge_structure_basics set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_bridge_structure_basics set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BridgeStructureBasics extends DetectEntity
{
    @ApiModelProperty(value="桥梁基本信息id")
    @Column(name = "bridgeInfoId", columnDefinition = ("varchar(64) COMMENT '桥梁基本信息id'"))
    private String bridgeInfoId;

    @ApiModelProperty(value="墩台号")
    @Column(name = "pierNum", columnDefinition = ("varchar(64) COMMENT '墩台号'"))
    private String pierNum;

    @ApiModelProperty(value="形式")
    @Column(name = "shape", columnDefinition = ("varchar(64) COMMENT '形式'"))
    private String shape;

    @ApiModelProperty(value="材料")
    @Column(name = "material", columnDefinition = ("varchar(64) COMMENT '材料'"))
    private String material;

    public String getMaterial() {
        return Util.blank.isBlank(material)?"":material;
    }

    public String getShape() {
        return Util.blank.isBlank(shape)?"":shape;
    }
    @Override
    public Object toVO() {
        return null;
    }

}
