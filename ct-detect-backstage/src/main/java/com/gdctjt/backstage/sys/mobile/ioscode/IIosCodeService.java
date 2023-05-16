package com.gdctjt.backstage.sys.mobile.ioscode;

import com.gdctjt.core.service.IService;
/**
 * 版本号管理 接口
 * @author xiaoqiang
 * @date 2020年5月27日
 */
public interface IIosCodeService extends IService<IosCode> {

	IosCode findFirstByDelFlag();
	/**
	 * 删除兑换码
	 * @author xiaoqiang
	 * @date 2020年5月29日
	 * @return void
	 */
	void removeIosCode(String code);

	/**
	 * 获取版本号的第一条未被获取过兑换码
	 * @author xiaoqiang
	 * @date 2020年5月31日
	 * @return IosCode
	 */
	IosCode findFirstByDelFlagAndVersionNumAndGetFlag(String versionNum);

	/**
	 * 当更新一个新版本，硬删除旧版本的兑换码
	 * @author xiaoqiang
	 * @date 2020年5月31日
	 * @return void
	 */
	void removeByVersionNum();

	/**
	 *计算getflag的数量
	 * @author xiaoqiang
	 * @date 2020年12月17日
	 * @param
	 * @return IosCode
	 */
	int findFirstDelFlagAndGetFlag();
	
	/**
	 * 获取最新的一条getflag
	 * @author xiaoqiang
	 * @date 2020年12月24日
	 * @param
	 * @return IosCode
	 */
	IosCode findFirstByDelFlagAndGetFlag();
	
	/**
	 * 计算有效数量
	 * @author xiaoqiang
	 * @date 2021年3月2日
	 * @param
	 * @return int
	 */
	int countByDelFlag();

}
