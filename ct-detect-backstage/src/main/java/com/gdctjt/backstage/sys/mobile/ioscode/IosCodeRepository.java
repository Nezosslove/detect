package com.gdctjt.backstage.sys.mobile.ioscode;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.gdctjt.core.repository.IBaseRepository;
/**
 * 版本号管理 持久层
 * @author xiaoqiang
 * @date 2020年5月27日
 */
@Repository
public interface IosCodeRepository extends IBaseRepository<IosCode, String> {

	IosCode findFirstByDelFlag(String delFlag);
	/**
	 * 删除兑换码
	 * @author xiaoqiang
	 * @date 2020年5月29日
	 * @return void
	 */
	@Query("update IosCode set delFlag = '0' where iosCode =:iosCode")
	@Modifying(clearAutomatically=true)
	void removeIosCode(@Param("iosCode")String iosCode);
	/**
	 * 当更新一个新版本，硬删除旧版本的兑换码
	 * @author xiaoqiang
	 * @date 2020年5月31日
	 * @return void
	 */
	@Query("delete from IosCode ")
	@Modifying(clearAutomatically = true)
	void removeByVersionNum();

	/**
	 * 获取最新的一条getflag
	 * @author xiaoqiang
	 * @date 2020年12月17日
	 * @param
	 * @return IosCode
	 */
	IosCode findFirstByDelFlagAndGetFlagOrderByCreateDate(String delFlag, String getFlag);

	/**
	 * 计算getflag的数量
	 * @author xiaoqiang
	 * @date 2020年12月17日
	 * @param
	 * @return IosCode
	 */
	@Query(value = "SELECT COUNT(get_flag) from sys_bs_ios_code_manage where get_flag = '1'", nativeQuery = true)
	int findFirstByDelFlagAndGetFlag();
	/**
	 * 获取最新的一条
	 * @author xiaoqiang
	 * @date 2020年12月17日
	 * @return IosCode
	 */
	IosCode findFirstByDelFlagOrderByCreateDate(String delFlag);
	/**
	 * 计算有效数量
	 * @author xiaoqiang
	 * @date 2021年3月2日
	 * @param delFlag
	 * @return int
	 */
	int countByDelFlag(String delFlag);
}
