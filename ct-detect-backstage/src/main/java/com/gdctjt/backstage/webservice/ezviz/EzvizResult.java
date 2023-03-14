package com.gdctjt.backstage.webservice.ezviz;

import lombok.Data;

import java.io.Serializable;

/**
 * 萤石接口返回结果
 * @author yeguanhong
 * @date 2022-04-27 15:30:44
 */
@Data
@SuppressWarnings("serial")
public class EzvizResult<T> implements Serializable {

    /**
     * 反馈信息
     */
    private String msg;

    /**
     * 状态码，成功时为200
     */
    private int code;

    /**
     * 结果数据
     */
    private T data;

}
