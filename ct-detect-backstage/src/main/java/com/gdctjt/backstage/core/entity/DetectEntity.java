package com.gdctjt.backstage.core.entity;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import javax.servlet.http.HttpServletRequest;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Date;

/**
 * @author houxiaohui
 * @date 2022/3/23 14:49
 */
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
@SuppressWarnings("serial")
@Slf4j
public abstract class DetectEntity implements Serializable
{

    /**
     * id生成策略的名称.
     */
    public static final String GENERATOR_NAME = "idGenerator";
    /**
     * id生成策略的方式.
     */
    public static final String GENERATOR_STRATEGY = "uuid";

    @Id
    @GenericGenerator(name = GENERATOR_NAME, strategy = GENERATOR_STRATEGY)
    @GeneratedValue(generator = GENERATOR_NAME)
    @Column(name = "id", columnDefinition = ("varchar(255) COMMENT 'id'"))
    @ApiModelProperty(value="id主键")
    public String id;

    @Column(name = "delFlag", columnDefinition = ("varchar(1) COMMENT '删除标志'"))
    @ApiModelProperty(value="删除标志",allowableValues="0,1")
    public String delFlag;
    /**
     * 创建日期.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    @Column(name = "createDate", columnDefinition = ("datetime COMMENT '创建日期'"))
    @ApiModelProperty(value="创建日期")
    public Date createDate;
    /**
     * 更新日期.
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", locale = "zh", timezone = "GMT+8")
    @JSONField(format="yyyy-MM-dd HH:mm:ss")
    @Column(name = "updateDate", columnDefinition = ("datetime COMMENT '更新日期'"))
    @ApiModelProperty(value="更新日期")
    public Date updateDate;

    /**
     * 排序.
     */
    @Column(name = "sortOrder", columnDefinition = ("bigint(20) COMMENT '排序'"))
    @ApiModelProperty(value="排序")
    private Long sortOrder;


    @PreUpdate
    public void preUpdate()
    {
        this.updateDate = new Date();
        this.delFlag = Constant.operate.YES;
        HttpServletRequest request = Util.request.getRequest();
        try
        {
            if(Util.blank.isNotBlank(request) && Util.blank.isNotBlank(request.getHeader("originalName")))
            {
                this.updateBy =  URLDecoder.decode(request.getHeader("originalName"), "UTF-8");
            }
        }
        catch (UnsupportedEncodingException e)
        {
            log.error(Util.exceptionUtil.stackTraceToString(e));
        }
    }

    @Column(name = "createBy", columnDefinition = ("varchar(255) COMMENT '创建人'"))
    @ApiModelProperty(value="创建人")
    public String createBy;

    @Column(name = "updateBy", columnDefinition = ("varchar(255) COMMENT '更新人'"))
    @ApiModelProperty(value="更新人")
    public String updateBy;

    @PrePersist
    public void prePersist()
    {

        this.createDate = new Date();
        this.updateDate = new Date();
        this.delFlag = Constant.operate.YES;
        HttpServletRequest request = Util.request.getRequest();
        try
        {
            if (Util.blank.isBlank(createBy) && Util.blank.isNotBlank(request) && Util.blank.isNotBlank(request.getHeader("originalName")))
            {
                this.createBy = URLDecoder.decode(request.getHeader("originalName"), "UTF-8");
                this.updateBy = URLDecoder.decode(request.getHeader("originalName"), "UTF-8");
            }
        } catch (UnsupportedEncodingException e)
        {
            log.error(Util.exceptionUtil.stackTraceToString(e));
        }
    }

    public abstract Object toVO();
}
