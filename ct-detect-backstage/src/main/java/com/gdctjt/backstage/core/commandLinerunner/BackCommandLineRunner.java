package com.gdctjt.backstage.core.commandLinerunner;

import javax.annotation.Resource;

import com.gdctjt.backstage.core.commandLinerunner.init.MetadataRunner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.gdctjt.backstage.core.commandLinerunner.init.DictionaryResourceInit;
import com.gdctjt.backstage.core.commandLinerunner.init.SecurityResourceInit;
import com.gdctjt.backstage.core.hikvision.runners.ISUPRunner;

/**
 * 初始化权限资源数据
 * 
 * @author chenguang
 * @date 2020-06-01 09:51:46
 */
@Configuration
public class BackCommandLineRunner implements CommandLineRunner
{

	@Autowired
	private SecurityResourceInit securityResourceInit;
	@Autowired
	private DictionaryResourceInit dictionaryResourceInit;
	@Autowired
	private MetadataRunner metadataRunner;
	@Autowired
	private ISUPRunner isupRunner;
	@Resource
	private ApplicationArguments arguments;

	private static final Logger LOGGER = LoggerFactory.getLogger(BackCommandLineRunner.class);

	@Override
	public void run(String... args) throws Exception
	{
		if (arguments.getNonOptionArgs().size() != 0)
		{
			if (arguments.getNonOptionArgs().get(0).equals("notOverrideData"))
			{// 有这个参数，不用刷新数据
				LOGGER.info("不刷新权限数据");
			}
			else
			{
				initData();
			}
		}
		else
		{
			initData();
		}
	}

	/**
	 * 初始化权限数据
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2019-09-03 15:52:09
	 *       </p>
	 * @throws Exception
	 *                   </p>
	 */
	private void initData() throws Exception
	{
		LOGGER.info("字典数据初始化。。。。。");
		boolean flag = dictionaryResourceInit.storeDictionary();
		dictionaryResourceInit.storePermitBtn();
		dictionaryResourceInit.storePublicResources();
		dictionaryResourceInit.storePermitAllResources();
		if (flag)
		{
			LOGGER.info("字典数据初始化完成。");
		}
		else
		{
			LOGGER.info("字典数据初始化失败。");
		}
		LOGGER.info("权限数据初始化。。。。。");
		securityResourceInit.storeRoleUsers();

		securityResourceInit.storePermissions();

		securityResourceInit.storeIgnorePermissions();

		securityResourceInit.storeMenu();

		LOGGER.info("权限数据初始化完成。");

		LOGGER.info("生成痕迹元数据信息初始化。。。。。");
		this.metadataRunner.run();
		LOGGER.info("生成痕迹元数据信息完成。");
		
		// ISUP协议获取设备GPS数据信息
		this.isupRunner.run();
	}

}
