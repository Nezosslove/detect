package com.gdctjt.backstage.testdetect.businesstable.recorduser;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

/**
 * @author houxiaohui
 * @date 2022/6/17 10:18
 */
@Data
@JsonInclude
public class RecordUserVO
{
    private RecordUser recordUser;

    private String type = RecordUser.TYPE;

    private List<String> reviseFieldNames;
}
