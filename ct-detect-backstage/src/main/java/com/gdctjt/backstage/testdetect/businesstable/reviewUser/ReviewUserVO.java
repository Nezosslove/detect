package com.gdctjt.backstage.testdetect.businesstable.reviewUser;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/17 10:23
 */
@Data
@JsonInclude
public class ReviewUserVO
{
    private ReviewUser reviewUser;

    private String type = ReviewUser.TYPE;

    private List<String> reviseFieldNames;
}
