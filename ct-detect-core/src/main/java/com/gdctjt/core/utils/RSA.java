package com.gdctjt.core.utils;

import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import javax.crypto.Cipher;

/**
 * RSA加解密
 * @author chenguang
 * @date 2019-07-13 10:25:13
 */
public class RSA {
	//

	protected static final String KEY_ALGORITHM = "RSA";
	protected static final String PRIVATE_KEY = "MIICdQIBADANBgkqhkiG9w0BAQEFAASCAl8wggJbAgEAAoGBAMT2pOYQfEjKfx6riUd6dFmozEdw987cr0jz52D2L/sTZSM4+roSFo0t8CiB2IRQP1C/92BxpwNb6e2LhEn0r60wvCPzooVTiRdDMKqXlW2xRhxFK0YX0yN84t1mFxLcC34CwtzHvW/+mZSbSQA4r66cNqQK+Peww7crqBZEOzfbAgMBAAECgYBL1nPzqZFRLbb4hi/bd8jo5NeTAmpIGizbuB309ZXP5M3iXAQeNOy9+1wnHKfTelqGqwOC/P/DiVZvAnMzTqV9KkSokLACMDchR/OHiIShxcs8wehToYf7822dv+rTvhBoLAlzZ1ACq2VYjUUas7XDyRP2KdmdyAJycaUhOqgOsQJBAPZ3PCZRuYL4s5xjD7CPuAqKhEOPOsXynQkS+0Tb2n7IIU40QO42zmtpVc7YHS1hRq4Ybu0DIpqpB35lMqaE3JUCQQDMlS9UyWQ7Rsgtj8lTXqNYZx7c5M8kEOG5IJsJv/Ybrx7Q5/jU2EdUp32cRppGkaHUWibvqRlYkn6dTBy8HTavAkAoTL7NFTfcLoZP3/LEz/sr3hJaaaUWkOEUhsIHNFu5t0ea3fhv+w4tif+53qSGsw03kk8w+f5Cg7jx9eIeUEMxAkAyqTrYTyrP9v45MiMTzxq6GIcvAkY9UyTieC2MY4npXxtNdjRLWOeJEhTr7xvjH8soT87WiFRrd5N9Fk0DVGSnAkBkkV14Fblrf+VChal9WAiWYQsAXRKOf/bfgQwp5XYVmpTPzqORWk5BqHPpOGEfjVT22SiMx3qrs4ZC6hfFuU8D";
	protected static final String PUBLIC_KEY = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQC5Tu/yFJGceVd7+8yNVDJLSh1HFwTnvXgx0Xd9EH6oAt0RZKV5ieU/B70uV6BSLhxOZOqmgOTr38XSUhzDLD+TPL7/FOufezm1wUd20KxxmbYcfcf3rp5GFU2OF3rf9H38GOry8o3+cHEnCqmTVnevoUnDSdqM9Uc4kgtgbe45ewIDAQAB";
	public static String decrypt(String enctyptStr) {
    	byte[] byteArr = null;
    	try {
    		byteArr = decryptByPrivateKey(Base64.getDecoder().decode(enctyptStr), Base64.getDecoder().decode(PRIVATE_KEY));
		} catch (Exception e) {
			e.printStackTrace();
		}

    	return new String(byteArr);
    }

	public static String encrypt(String Str) {
    	byte[] byteArr = null;
    	try {
    		byteArr = encryptByPublicKey(Str.getBytes(), Base64.getDecoder().decode(PUBLIC_KEY));
		} catch (Exception e) {
			e.printStackTrace();
		}
    	for (byte b : byteArr) {
    		System.out.print(b);
		}
    	return Base64.getEncoder().encodeToString(byteArr);
    }

    /**
     * 前台公钥加密，后台密钥解密
     * @author chenguang </p>
     * @date 2019-07-13 10:46:16 </p>
     * @param data
     * @param key
     * @return
     * @throws Exception </p>
     */
    @SuppressWarnings("static-access")
    protected static byte[] decryptByPrivateKey(byte[] data,byte[] key) throws Exception{

    	   PKCS8EncodedKeySpec pkcs8EncodedKeySpec = new PKCS8EncodedKeySpec(key);

    	   KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);

    	   PrivateKey privateKey = keyFactory.generatePrivate(pkcs8EncodedKeySpec);

    	   Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());

    	   cipher.init(cipher.DECRYPT_MODE, privateKey);

    	   return cipher.doFinal(data);
     }

    /**
     * 公钥加密
     * @author chenguang </p>
     * @date 2019-07-13 10:46:16 </p>
     * @param data
     * @param key
     * @return
     * @throws Exception </p>
     */
    @SuppressWarnings("static-access")
    protected static byte[] encryptByPublicKey(byte[] data,byte[] key) throws Exception{

    	   X509EncodedKeySpec x509EncodedKeySpec = new X509EncodedKeySpec(key);

    	   KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);

    	   PublicKey publickey = keyFactory.generatePublic(x509EncodedKeySpec);

    	   Cipher cipher = Cipher.getInstance(keyFactory.getAlgorithm());

    	   cipher.init(cipher.ENCRYPT_MODE, publickey);

    	   return cipher.doFinal(data);
     }



     /**
      * 字节转字符串
      * @author chenguang </p>
      * @date 2019-07-13 10:40:17 </p>
      * @param src
      * @return </p>
      */
    protected static String bytesToHexString(byte[] src){
  	    StringBuilder stringBuilder = new StringBuilder("");
  	    if (src == null || src.length <= 0) {
  	        return null;
  	    }
  	    for (int i = 0; i < src.length; i++) {
  	        int v = src[i] & 0xFF;
  	        String hv = Integer.toHexString(v);
  	        if (hv.length() < 2) {
  	            stringBuilder.append(0);
  	        }
  	        stringBuilder.append(hv);
  	    }
  	    return stringBuilder.toString();
  	}

}
