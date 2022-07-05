package com.gdctjt.backstage.testdetect.course;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.core.model.BackEntity;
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
import javax.validation.constraints.NotBlank;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:11
 */
@Entity
@Data
@ApiModel("教程")
@Table(name = "td_course")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update td_course set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update td_course set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class Course extends BackEntity
{

    @Length(max = 50)
    @ApiModelProperty(value = "名称")
    @Column(columnDefinition = ("varchar(64) COMMENT '名称'"))
    private String name;

    @NotBlank
    @ApiModelProperty(value="记录表配置id")
    @Column(columnDefinition = ("varchar(64) COMMENT '记录表配置id'"))
    private String recordChartConfigId;

    @NotBlank
    @ApiModelProperty(value="全表名称（带编号）")
    @Column(columnDefinition = ("varchar(255) COMMENT '全表名称（带编号）'"))
    private String fullTableName;

    @NotBlank
    @ApiModelProperty(value = "内容sessionId")
    @Column(columnDefinition = ("varchar(64) COMMENT '内容sessionId'"))
    private String sessionId;

    @NotBlank
    @ApiModelProperty(value = "封面sessionId")
    @Column(columnDefinition = ("varchar(64) COMMENT '封面sessionId'"))
    private String coverSessionId;

    @ApiModelProperty(value = "封面url")
    @Column(columnDefinition = ("varchar(255) COMMENT '封面url'"))
    private String coverUrl;
}
