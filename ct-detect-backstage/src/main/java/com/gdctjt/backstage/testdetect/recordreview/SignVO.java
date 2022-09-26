package com.gdctjt.backstage.testdetect.recordreview;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUser;
import lombok.Data;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/17 10:23
 */
@Data
@JsonInclude
public class SignVO
{
    private String recordCode;

    private String status;

    private String reportName;

    private String userName;
}
