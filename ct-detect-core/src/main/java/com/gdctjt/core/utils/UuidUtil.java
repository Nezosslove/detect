package com.gdctjt.core.utils;

import java.util.UUID;

public class UuidUtil {

	/**
	 * 封装JDK自带的UUID, 通过Random数字生成, 中间无-分割.
	 */
	public String get32UUID() {
		String uuid = UUID.randomUUID().toString().trim().replaceAll("-", "");
		return uuid;
	}

	/**
	 * 封装JDK自带的UUID, 通过Random数字生成, 中间有-分割.
	 */
	public String uuid() {
		return UUID.randomUUID().toString();
	}

	/**
	 * 生成复杂码
	 * @author chenguang
	 * @date 2021年6月29日上午9:16:37
	 * @param length 长度
	 */
    public String getCode(int length) {

        String[] pswdStr = { "qwertyuiopasdfghjklzxcvbnm",
          "QWERTYUIOPASDFGHJKLZXCVBNM", "0123456789"};

        int pswdLen = length;
        String pswd = " ";
        char[] chs = new char[pswdLen];
        for (int i = 0; i < pswdStr.length; i++) {
         int idx = (int) (Math.random() * pswdStr[i].length());
         chs[i] = pswdStr[i].charAt(idx);

        }

        for (int i = pswdStr.length; i < pswdLen; i++) {

         int arrIdx = (int) (Math.random() * pswdStr.length);
         int strIdx = (int) (Math.random() * pswdStr[arrIdx].length());

         chs[i] = pswdStr[arrIdx].charAt(strIdx);
        }

        for (int i = 0; i < 1000; i++) {
         int idx1 = (int) (Math.random() * chs.length);
         int idx2 = (int) (Math.random() * chs.length);

         if (idx1 == idx2) {
          continue;
         }

         char tempChar = chs[idx1];
         chs[idx1] = chs[idx2];
         chs[idx2] = tempChar;
        }

        pswd = new String(chs);
        return pswd;
    }
}

