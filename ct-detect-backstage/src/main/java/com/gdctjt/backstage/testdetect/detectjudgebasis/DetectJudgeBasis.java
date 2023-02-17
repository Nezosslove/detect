package com.gdctjt.backstage.testdetect.detectjudgebasis;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gdctjt.backstage.core.entity.BackEntity;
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
 * 检测与判断依据的管理与应用（不使用，变更为数据字典，不做独立模块管理）
 * @author liuxuxin
 * @date 2023-02-16 15:15:06
 */
@Entity
@Data
@ApiModel
@Table(name = "bs_detect_judge_basis")
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(value = {"hibernateLazyInitializer","handler"})
@SQLDelete(sql = "update bs_detect_judge_basis set del_flag= '0' where id=?")
@SQLDeleteAll(sql = "update bs_detect_judge_basis set del_flag= '0' where id=?")
@Where(clause = "del_flag='1' ")
public class DetectJudgeBasis extends BackEntity
{
    @NotBlank
    @Length(max = 20)
    @ApiModelProperty(value="名称")
    @Column(columnDefinition = ("varchar(64) COMMENT '名称'"))
    private String name;

    @NotBlank
    @Length(max = 20)
    @ApiModelProperty(value="文号")
    @Column(columnDefinition = ("varchar(64) COMMENT '文号'"))
    private String documentNo;
}
