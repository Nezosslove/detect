package com.gdctjt.backstage.testdetect.tablecategory;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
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
 * 表类型 entity
 *
 * @author zhangke
 * @date 2021/1/7 8:51
 */
@Entity
@Table(name = "bs_table_use_record")
@Data
@EqualsAndHashCode(callSuper = false)
@SQLDelete(sql = "update bs_table_use_record set del_flag = '0' where id=?")
@SQLDeleteAll(sql = "update bs_table_use_record set del_flag = '0' where id=?")
@Where(clause = "del_flag = '1' ")
@JsonIgnoreProperties(value = {"hibernateLazyInitializer", "handler"})
@ApiModel
public class UseRecord extends BackEntity
{
  @ApiModelProperty(value = "用户id")
  @Column(columnDefinition = ("varchar(64) COMMENT '用户id'"))
  private String userId;

  @ApiModelProperty(value = "表类别id")
  @Column(columnDefinition = ("varchar(255) COMMENT '表类别id'"))
  private String tableCategoryId;
}