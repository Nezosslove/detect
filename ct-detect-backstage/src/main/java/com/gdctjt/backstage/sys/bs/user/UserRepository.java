package com.gdctjt.backstage.sys.bs.user;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.gdctjt.core.repository.IBaseRepository;

/**
 * 用户模块reposiroty
 * @author chenguang
 * @date 2019-07-08 18:57:17
 */
@Repository
public interface UserRepository extends IBaseRepository<User, String>
{

	   @Modifying
	   @Transactional(readOnly=false)
	   @Query("delete from User where id in (:ids)")
	   public void delBatch(@Param("ids")String[] ids);

	   /**
	    * 根据登录名查询用户信息
	    * @author chenguang </p>
	    * @date 2019-07-10 12:31:01 </p>
	    * @param userAccount
	    * @return </p>
	    */
	   User findByLoginname(String userAccount);

	   /**
	    * 根据手机号码查询用户
	    * @author chenguang </p>
	    * @date 2019-07-10 17:17:59 </p>
	    * @param phone
	    * @return </p>
	    */
	   User findByPhone(String phone);

	   /**
	    * 查询用户列表信息
	    * @author chenguang
	    * @date 2021年7月12日上午11:04:05
	    * @param ids
	    * @param delFlag
	    * @param buildPageRequest
	    * @return
	    */
	   Page<User> findByIdInAndDelFlag(List<String> ids, String delFlag, Pageable buildPageRequest);

	   /**
	    * 根据用户id列表查询用户
	    * @author chenguang </p>
	    * @date 2019-09-22 22:32:16 </p>
	    * @param listUserId
	    * @param delFlag
	    * @return </p>
	    */
	   List<User> findByIdInAndDelFlag(List<String> listUserId, String delFlag);

	   /**
	    * 根据状态查询用户
	    * @author chenguang </p>
	    * @date 2020-06-01 10:19:14 </p>
	    * @param yes
	    * @param string
	    * @return </p>
	    */
	   List<User> findByDelFlagAndStatus(String delFlag, String string);

	   /**
	    * 软删除用户
	    * @author chenguang </p>
	    * @date 2020-06-01 16:21:51 </p>
	    * @param userIdList </p>
	    */
	   @Modifying
	   @Query(value = "UPDATE ct_sys_user SET delFlag = '0' where id IN :userIdList", nativeQuery = true)
	   void removeByIdIn(@Param("userIdList")List<String> userIdList);

	   /**
	    * 保存用户头像信息
	    * @author chenguang </p>
	    * @date 2020年12月27日上午10:29:53</p>
	    * @param userId
	    * @param avator</p>
	    */
	   @Modifying
	   @Transactional(readOnly=false)
	   @Query("update User u set u.avatar=:avatar where id =:id")
	   void updateAvatar(@Param("id")String userId, @Param("avatar")String avatar);

	    /**
	     * 验证邮箱唯一性
	     * @author chenguang </p>
	     * @date 2020年10月1日下午8:52:00</p>
	     * @param email
	     * @param yes
	     * @return</p>
	     */
		Integer countByEmailAndDelFlag(String email, String yes);

		/**
		 * 验证邮箱唯一性
		 * @author chenguang </p>
		 * @date 2020年10月1日下午8:52:18</p>
		 * @param email
		 * @param id
		 * @param yes
		 * @return</p>
		 */
		Integer countByEmailAndIdNotAndDelFlag(String email, String id, String yes);

		/**
		 * 验证手机号码唯一性
		 * @author chenguang </p>
		 * @date 2020年10月1日下午8:53:07</p>
		 * @param phone
		 * @param yes
		 * @return</p>
		 */
	    Integer countByPhoneAndDelFlag(String phone, String yes);

	    /**
	     * 验证手机号码唯一性
	     * @author chenguang </p>
	     * @date 2020年10月1日下午8:53:23</p>
	     * @param phone
	     * @param id
	     * @param yes
	     * @return</p>
	     */
		Integer countByPhoneAndIdNotAndDelFlag(String phone, String id, String yes);

		List<User> findByDelFlag(String delFlag);

		public Integer countByLoginnameAndDelFlag(String loginname, String yes);

		public Integer countByLoginnameAndIdNotAndDelFlag(String loginname, String id, String yes);

		@Transactional
		@Modifying(clearAutomatically = true)
		@Query(value = "UPDATE ct_sys_user SET `password` = :password where id IN :userIdList", nativeQuery = true)
		void resetPassword(@Param("userIdList")List<String> userIdList, @Param("password")String password);

		@Transactional
		@Modifying(clearAutomatically = true)
		@Query("update User u set u.status=:status where u.id=:userId")
		void updateStatus(@Param("userId")String userId, @Param("status")String status);
		
		/**
		 * 通过ids查询激活状态的有效用户
		 * @author durenniu
		 * @date 2021-11-19 16:07:12
		 * @param idList
		 * @param status
		 * @param delFlag
		 * @return
		 */
		List<User> findByIdInAndStatusAndDelFlag(List<String> idList, String status, String delFlag);

	/**
	 * 获取用户列表信息
	 * @author zhangke
	 * @date 2021/8/11 15:31
	 * @param search 查询关键字
	 * @return List<User>
	 */
	@Query(value = "select * from sys_bs_user where if (:search is not null && :search <> '', user_name like concat('%',:search,'%') " +
			"or phone like concat('%',:search,'%'), 1 = 1) order by CONVERT(user_name USING gbk ) COLLATE gbk_chinese_ci ASC ", nativeQuery = true)
	List<User> findByUserNameOrPhone(@Param("search") String search);
}
