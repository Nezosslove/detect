package com.gdctjt.backstage.core.enums;

/**
 * 工作台类型
 * @author zhangke
 * @date 2020/12/30 8:23
 */
public enum AppSystemTypeEnum
{

    ANDROID("android","安卓" ),
    IOS("ios","苹果"),
    APP("app","app"),
    MINA("mina","小程序");


    AppSystemTypeEnum(String value, String description) {
        this.value = value;
        this.description = description;

    }

    private final String value;
    private final String description;

    public String getValue()
    {
        return value;
    }
    public String getDescription() {return description; }

}
