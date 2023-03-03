package com.gdctjt.backstage.testdetect.boardset;

import com.alibaba.fastjson.annotation.JSONField;
import com.fasterxml.jackson.annotation.JsonFormat;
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
import java.math.BigDecimal;
import java.util.Date;

/**
 * 看板设置信息
 * @author qianxinghui
 * @date 2023/3/2 12:03
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_board_set")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_board_set set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_board_set set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class BoardSet extends BackEntity
{
    @ApiModelProperty(value="刷新时间（秒）")
    @Column(name = "refreshTime", columnDefinition = ("varchar(64) COMMENT '刷新时间（秒）'"))
    private String refresh;

    @ApiModelProperty(value="轮播间隔（秒）")
    @Column(name = "rotationInterval", columnDefinition = ("varchar(64) COMMENT '轮播间隔（秒）'"))
    private String rotationInterval;

    @ApiModelProperty(value="停留时长（秒）")
    @Column(name = "stayLength", columnDefinition = ("varchar(64) COMMENT '停留时长（秒）'"))
    private String stayLength;


}
