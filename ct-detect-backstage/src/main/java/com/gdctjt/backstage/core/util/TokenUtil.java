package com.gdctjt.backstage.core.util;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.gdctjt.redis.util.RedisUtil;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.RandomUtil;

/**
 * 下载令牌工具类
 * 
 * @author chenguang
 * @date 2021年8月27日上午11:18:29
 */
@Component
public class TokenUtil
{

	@Autowired
	private RedisUtil redisUtil;

	private final static String DOWNLOAD_TOKEN = "downloadTokenPool";

	/**
	 * 获取一个令牌
	 * 
	 * @author chenguang
	 * @date 2021年8月27日上午11:16:15
	 */
	public String getToken()
	{
		int index = RandomUtil.randomInt(0, 101);
		String token = (String) redisUtil.lGetIndex(DOWNLOAD_TOKEN, index);
		return token;
	}

	/**
	 * 初始化令牌池
	 * 
	 * @author chenguang
	 * @date 2021年8月27日上午11:21:46
	 */
	public void initTokenPool()
	{
		List<Object> list = new ArrayList<Object>();
		for (int i = 0; i < 100; i++) // 初始化100个下载令牌
		{
			String token = IdUtil.simpleUUID();
			list.add(token);
		}
		redisUtil.lSet(DOWNLOAD_TOKEN, list);
	}

	/**
	 * 判断令牌池是否为空
	 * 
	 * @author chenguang
	 * @date 2021年8月27日上午11:23:38
	 */
	public boolean isPoolEmpty()
	{
		return !redisUtil.hasKey(DOWNLOAD_TOKEN);
	}

	/**
	 * 令牌校验
	 * 
	 * @author chenguang
	 * @date 2021年8月27日下午1:58:13
	 */
	public boolean validateKey(String token)
	{
		List<Object> list = redisUtil.lGet(DOWNLOAD_TOKEN, 0, -1);
		if (list.contains(token))
		{
			return true;
		}
		return false;
	}

	/**
	 * 更新令牌池()
	 * 
	 * @author chenguang
	 * @date 2021年8月27日上午11:22:47
	 */
	public void updateTokenPool()
	{
		List<Object> list = new ArrayList<Object>();
		for (int i = 0; i < 100; i++) // 初始化100个下载令牌
		{
			String token = IdUtil.simpleUUID();
			list.add(token);
		}
		redisUtil.lSet(DOWNLOAD_TOKEN, list);
	}
}
