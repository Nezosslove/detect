package com.gdctjt.backstage.sys.mobile.appdeskshow;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BaseSortEntity;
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
 * app工作台默认展示功能
 * @author yefengfan
 * @date 2020年9月10日
 */

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "sys_bs_app_desk_show")
@SQLDelete(sql = "update sys_bs_app_desk_show set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update sys_bs_app_desk_show set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
@JsonIgnoreProperties(value = { "hibernateLazyInitializer", "handler" })
public class AppDeskShow extends BaseSortEntity
{

    @Column(columnDefinition = ("text COMMENT '权限用户Ids'"))
    @ApiModelProperty(value = "权限用户Ids")
    private String userIds;

    @Column(columnDefinition = ("text COMMENT '功能ID'"))
    @ApiModelProperty(value = "功能ID")
    private String childrenMenuId;

    @Column(columnDefinition = ("text COMMENT '是否默认展示'"))
    @ApiModelProperty(value = "是否默认展示")
    private String isShow;
}
