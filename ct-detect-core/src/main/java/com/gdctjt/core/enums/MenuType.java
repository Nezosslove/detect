package com.gdctjt.core.enums;

/**
 * 菜单类型枚举
 * @author chenguang
 * @date 2021年6月30日上午11:26:08
 */
public enum MenuType {
	SYSTEM("1"),
	MODULE("0"),
	URL("2");
	MenuType(String code) {
		this.code = code;
	}
	private final String code;
	public String getCode() {
        return this.code;
    }
}
