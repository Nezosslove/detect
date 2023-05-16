package com.gdctjt.backstage.sys.mobile.appversion;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

/**
 * android版本控制 持久层
 * @author xiaoqiang
 * @date 2020年6月8日
 */
@Repository
public interface AppVersionRepository extends IBaseRepository<AppVersion, String> {

	/**
	 * 获取最新的一条
	 * @author xiaoqiang
	 * @date 2020年6月18日
	 * @return AndroidVersionManage
	 */
	AppVersion findFirstByDelFlagOrderByCreateDateDesc(String delFlag);
	
	/**
	 * @MethodName: findLatestByPlatformAndUserId
	 * @Description: 查询当前用户最新的
	 * @author durenniu
	 * @param delFlag
	 * @return AppVersion
	 * @date 2023-05-15 11:35:44
	 */
//	AppVersion findLatestByPlatformAndUserId(String delFlag);
	
}
