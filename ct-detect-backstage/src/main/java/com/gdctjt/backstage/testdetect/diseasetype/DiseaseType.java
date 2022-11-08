package com.gdctjt.backstage.testdetect.diseasetype;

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
import javax.validation.constraints.NotBlank;

/**
 * 病害类型
 * @author yeguanhong
 * @date 2022-09-09 10:49:24
 */
@Entity
@Data
@ApiModel("病害类型")
@Table(name = "td_disease_type")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_disease_type set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_disease_type set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class DiseaseType extends BaseTreeEntity
{
    @NotBlank
    @ApiModelProperty(value="名称")
    @Column(columnDefinition = ("varchar(255) COMMENT '名称'"))
    private String name;

    @Override
    public ZtreeEntity toZtree()
    {
        ZtreeEntity ztree = new ZtreeEntity();
        ztree.setId(getId());
        ztree.setParentId(getParentId());
        ztree.setParentIds(getParentIds());
        ztree.setText(getName());
        return ztree;
    }
}
