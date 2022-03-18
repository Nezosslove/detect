package com.gdctjt.upload.base.commandLinerunner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.gdctjt.upload.base.util.TokenUtil;

/**
 * 初始化基础数据
 * 
 * @author chenguang
 * @date 2021-08-27 09:51:46
 */
@Configuration
public class UploadCommandLineRunner implements CommandLineRunner
{

	@Autowired
	private TokenUtil tokenUtil;

	@Override
	public void run(String... args) throws Exception
	{
		if (tokenUtil.isPoolEmpty()) // 令牌池为空
		{
			tokenUtil.initTokenPool();
		}
	}

}
