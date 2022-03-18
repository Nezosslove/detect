package com.gdctjt.core.utils;

/**
 * 高强度密码生成
 * @author chenguang
 * @date 2019-07-16 22:44:40
 */
public class StrengthPasswordGenerate {
	public static String init(int length)  {
		String password = "";
		try {
			if(length < 8)
			{
				throw new Exception("密码长度不得小于8");
			}
			String[] pswdStr = { "qwertyuiopasdfghjklzxcvbnm","QWERTYUIOPASDFGHJKLZXCVBNM", "0123456789"};
			String pswd = " ";
			char[] chs = new char[length];
			for (int i = 0; i < pswdStr.length; i++)
			{
			int idx = (int) (Math.random() * pswdStr[i].length());
			chs[i] = pswdStr[i].charAt(idx);
			}
			for (int i = pswdStr.length; i < length; i++)
			{
			int arrIdx = (int) (Math.random() * pswdStr.length);
			int strIdx = (int) (Math.random() * pswdStr[arrIdx].length());
			chs[i] = pswdStr[arrIdx].charAt(strIdx);
			}
			for (int i = 0; i < 1000; i++)
			{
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
			password = pswd;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return password;
	}
}
