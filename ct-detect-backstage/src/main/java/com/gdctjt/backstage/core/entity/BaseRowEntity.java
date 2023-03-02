package com.gdctjt.backstage.core.entity;

import com.gdctjt.core.model.BackEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

/**
 * 基础行实体类
 * @author leiyunhong
 * @date 2023-02-17 08:37:09
 */
@Slf4j
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
public class BaseRowEntity extends BackEntity
{
    @ApiModelProperty(value="试验检测实体id")
    @Column(columnDefinition = ("varchar(64) COMMENT '试验检测实体id'"))
    private String recordReviewId;

    @ApiModelProperty(value="表头实体id")
    @Column(columnDefinition = ("varchar(64) COMMENT '表头实体id'"))
    private String rowParentId;

    @ApiModelProperty(value="第几页")
    @Column(columnDefinition = ("integer(5) COMMENT '第几页'"))
    private Integer pageNo;

    @ApiModelProperty(value="第几行")
    @Column(columnDefinition = ("integer(5) COMMENT '第几行'"))
    private Integer rowNo;

    /**
     * 排序.
     */
    @Column(name = "sortOrder", columnDefinition = ("bigint(20) COMMENT '排序'"))
    private Long sortOrder;

    public void InitBaseRowEntity()
    {
        this.setRowNo(1);
        this.setPageNo(1);
    }
}
