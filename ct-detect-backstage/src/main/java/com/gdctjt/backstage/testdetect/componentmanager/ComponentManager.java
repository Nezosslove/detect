package com.gdctjt.backstage.testdetect.componentmanager;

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
 * 构件管理
 * @author leiyunhong
 * @date 2022-09-07 09:05:30
 */
@Entity
@Data
@ApiModel("构件管理")
@Table(name = "td_component_manager")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_component_manager set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_component_manager set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class ComponentManager extends BaseTreeEntity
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
