package com.gdctjt.backstage.testdetect.businesstable.detectuser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUser;
import lombok.Data;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/17 10:18
 */
@Data
@JsonInclude
public class DetectUserVO
{
    private List<DetectUser> detectUserList;

    private String type = RecordUser.TYPE;

    private List<String> reviseFieldNames;
}
