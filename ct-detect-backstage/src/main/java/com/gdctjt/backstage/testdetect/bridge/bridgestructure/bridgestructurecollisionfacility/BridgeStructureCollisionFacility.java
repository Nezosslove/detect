package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurecollisionfacility;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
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
 * 桥梁结构信息-桥梁防撞设施
 * @author yekuncai
 * @date 2022/8/16 12:03
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_bridge_structure_collision_facility")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_bridge_structure_collision_facility set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_bridge_structure_collision_facility set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BridgeStructureCollisionFacility extends DetectEntity
{
    @ApiModelProperty(value="桥梁基本信息id")
    @Column(name = "bridgeInfoId", columnDefinition = ("varchar(64) COMMENT '桥梁基本信息id'"))
    private String bridgeInfoId;

    @ApiModelProperty(value="位置")
    @Column(name = "position", columnDefinition = ("varchar(64) COMMENT '位置'"))
    private String position;

    @ApiModelProperty(value="形式")
    @Column(name = "shape", columnDefinition = ("varchar(64) COMMENT '形式'"))
    private String shape;

    @ApiModelProperty(value="材料")
    @Column(name = "material", columnDefinition = ("varchar(64) COMMENT '材料'"))
    private String material;

    @Override
    public Object toVO() {
        return null;
    }

}
