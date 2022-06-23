package com.gdctjt.core.model;

import com.gdctjt.core.utils.Util;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.extern.slf4j.Slf4j;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Date;

/**
 * 基础实体类
 * @author chenguang
 * @date 2019-06-23 11:11:28
 */
@Slf4j
@Data
@EqualsAndHashCode(callSuper = false)
@MappedSuperclass
public class BackEntity extends BaseEntity
{

    private static final long serialVersionUID = 1L;

    @Column(name = "createBy", columnDefinition = ("varchar(255) COMMENT '创建人'"))
    @ApiModelProperty(value="创建人")
    public String createBy;

    @Column(name = "updateBy", columnDefinition = ("varchar(255) COMMENT '更新人'"))
    @ApiModelProperty(value="更新人")
    public String updateBy;

    @Override
    @PrePersist
    public void prePersist()
    {
        this.createDate = new Date();
        this.updateDate = new Date();
        HttpServletRequest request = Util.request.getRequest();
        try
        {
            if (Util.blank.isNotBlank(request) && Util.blank.isNotBlank(request.getHeader("originalName")))
            {
                this.createBy = URLDecoder.decode(request.getHeader("originalName"), "UTF-8");
            }
            this.updateBy = this.createBy;
        } catch (UnsupportedEncodingException e)
        {
            log.error(Util.exceptionUtil.stackTraceToString(e));
        }
    }

    @Override
    @PreUpdate
    public void preUpdate()
    {
        this.updateDate = new Date();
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
}
