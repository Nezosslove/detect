package com.gdctjt.core.utils;

/**
 * 工具类集合
 * @author chenguang
 * @date 2019-06-23 11:25:08
 */
public class Util {

	public static BlankUtil blank= new BlankUtil();

	public static UuidUtil uuid = new UuidUtil();

	public static ReflectUtil reflect = new ReflectUtil();

	public static AES aes = new AES();

	public static RSA rsa = new RSA();

	public static CollectionUtil collection = new CollectionUtil();

	public static StrengthPasswordGenerate passwordGenerate = new StrengthPasswordGenerate();

	public static RequestUtil request = new RequestUtil();

	public static ExceptionUtil exceptionUtil = new ExceptionUtil();
	
	public static JSONUtil json = new JSONUtil();
	
	/**
	 * 数字操作工具类（防止数字失真）.
	 */
	public static MathUtil math = new MathUtil();

}
