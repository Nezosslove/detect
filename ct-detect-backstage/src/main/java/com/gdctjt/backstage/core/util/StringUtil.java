package com.gdctjt.backstage.core.util;

import cn.hutool.core.util.NumberUtil;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.codec.binary.Base64;

/**
 * 字符串工具类.
 * @author liyuci
 * @date 2022-04-27 11:38:04
 */
@Slf4j
public class StringUtil
{

	/**
	 * 是否为数字.
	 * @author liyuci
	 * @date 2022-04-27 11:39:28
	 * @param str
	 * @return
	 */
	public boolean isNumber(String str)
	{
		return NumberUtil.isNumber(str);
	}

	/**
	 * 首字母小写.
	 * @author liyuci
	 * @date 2022-07-12 10:57:24
	 * @param str
	 * @return
	 */
	public String lowerFirstCase(String str)
	{
		if(BaseUtils.blank.isNotBlank(str))
		{
			char[] chars = str.toCharArray();
			if(Character.isLowerCase(chars[0]))
			{
				// 为小写字母不需要操作.
			}
			else
			{
				chars[0] += 32;
				return String.valueOf(chars);
			}
		}
		return str;
	}

	/**
	 * 首字母大写.
	 * @author liyuci
	 * @date 2022-07-12 10:58:36
	 * @param str
	 * @return
	 */
	public String upperFirstCase(String str)
	{
		if(BaseUtils.blank.isNotBlank(str))
		{
			char[] chars = str.toCharArray();
			if(Character.isUpperCase(chars[0]))
			{
				// 为大写字母不需要操作.
			}
			else
			{
				chars[0] -= 32;
				return String.valueOf(chars);
			}
		}
		return str;
	}

	/**
	 * 使用gzip压缩字符串.
	 * @param str 要压缩的字符串
	 * @return 压缩后的字符串
	 */
	public String compress(String str)
	{
		if(str == null || str.length() <= 0)
		{
			return str;
		}
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		try(GZIPOutputStream gzip = new GZIPOutputStream(out))
		{
			gzip.write(str.getBytes(StandardCharsets.UTF_8));
		}
		catch(IOException e)
		{
			log.error("字符串压缩失败str:{}，错误信息:{}", str, e.getMessage());
			throw new RuntimeException("字符串压缩失败");
		}
		return Base64.encodeBase64String(out.toByteArray());
	}

	/**
	 * 使用gzip解压缩.
	 * @param compressedStr 压缩字符串
	 * @return 解压后的字符串
	 */
	public String uncompress(String compressedStr)
	{
		if(compressedStr == null || compressedStr.length() <= 0)
		{
			return compressedStr;
		}
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		ByteArrayInputStream in;
		GZIPInputStream gzip = null;
		byte[] compressed;
		String decompressed;
		try
		{
			compressed = Base64.decodeBase64(compressedStr);
			in = new ByteArrayInputStream(compressed);
			gzip = new GZIPInputStream(in);
			byte[] buffer = new byte[1024];
			int offset;
			while((offset = gzip.read(buffer)) != -1)
			{
				out.write(buffer, 0, offset);
			}
			decompressed = out.toString(StandardCharsets.UTF_8.name());
		}
		catch(IOException e)
		{
			log.error("字符串解压失败compressedStr:{}，错误信息:{}", compressedStr, e.getMessage());
			throw new RuntimeException("字符串解压失败");
		}
		finally
		{
			if(gzip != null)
			{
				try
				{
					gzip.close();
				}
				catch(IOException ignored)
				{
				}
			}
			try
			{
				out.close();
			}
			catch(IOException ignored)
			{
			}
		}
		return decompressed;
	}

	public static void main(String[] args)
	{
		Long val = 1254325611654365436L;
		System.out.println(val.toString());
	}

}
