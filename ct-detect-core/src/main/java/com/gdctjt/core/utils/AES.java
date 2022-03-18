package com.gdctjt.core.utils;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class AES {


	protected static final String KEY_ALGORITHM = "AES";
	protected static final String CIPHER_ALGORITHM = "AES/ECB/PKCS5Padding";

	public static Key toKey(byte[] key) {
		SecretKey secretKey = new SecretKeySpec(key, KEY_ALGORITHM);
		return secretKey;
	}

	public static byte[] encrypt(byte[] data, byte[] key) throws Exception {
		Key k = toKey(key);
		Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
		cipher.init(Cipher.ENCRYPT_MODE, k);
		return cipher.doFinal(data);
	}

	public static byte[] decrypt(byte[] data, byte[] key) throws Exception {
		Key k = toKey(key);
		Cipher cipher = Cipher.getInstance(CIPHER_ALGORITHM);
		cipher.init(Cipher.DECRYPT_MODE, k);
		return cipher.doFinal(data);
	}

	@SuppressWarnings("static-access")
	public static byte[] initKey() throws Exception {
		//AES密码强度必须是16位或者32位，32需要替换jdk的无限强度加密证书
		return Util.passwordGenerate.init(16).getBytes();
	}

}
