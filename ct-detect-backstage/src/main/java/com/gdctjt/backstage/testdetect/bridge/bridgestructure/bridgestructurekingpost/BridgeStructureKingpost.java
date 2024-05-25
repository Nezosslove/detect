package com.gdctjt.backstage.testdetect.bridge.bridgestructure.bridgestructurekingpost;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.DetectEntity;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.core.utils.BlankUtil;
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
 * 桥梁结构信息-主梁
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_bridge_structure_kingpost")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_bridge_structure_kingpost set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_bridge_structure_kingpost set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BridgeStructureKingpost extends DetectEntity
{
    @ApiModelProperty(value="桥梁基本信息id")
    @Column(name = "bridgeInfoId", columnDefinition = ("varchar(64) COMMENT '桥梁基本信息id'"))
    private String bridgeInfoId;

    @ApiModelProperty(value="孔号")
    @Column(name = "holeNum", columnDefinition = ("varchar(64) COMMENT '孔号'"))
    private String holeNum;

    @ApiModelProperty(value="结构形式")
    @Column(name = "structuralForm", columnDefinition = ("varchar(64) COMMENT '结构形式'"))
    private String structuralForm;

    @ApiModelProperty(value="材料")
    @Column(name = "material", columnDefinition = ("varchar(64) COMMENT '材料'"))
    private String material;

    public String getMaterial() {
        return Util.blank.isBlank(material)?"":material;
    }

    @Override
    public Object toVO() {
        return null;
    }

}
