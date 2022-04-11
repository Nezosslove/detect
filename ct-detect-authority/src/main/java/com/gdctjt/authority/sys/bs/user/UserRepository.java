package com.gdctjt.authority.sys.bs.user;

import java.util.List;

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
public interface UserRepository extends IBaseRepository<User, String>{

	   /**
	    *
	    * @author chenguang </p>
	    * @date 2019-06-25 13:34:14 </p>
	    * @param ids
	    * @return </p>
	    */
	   User findByDelFlag(String id);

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
	   User findByLoginnameAndDelFlag(String userAccount, String delFlag);

	   /**
	    * 根据手机号码查询用户
	    * @author chenguang </p>
	    * @date 2019-07-10 17:17:59 </p>
	    * @param phone
	    * @return </p>
	    */
	   User findByPhoneAndDelFlag(String phone, String delFlag);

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
	    * @param delFlag
	    * @param string
	    * @return </p>
	    */
	   List<User> findByDelFlagAndStatus(String delFlag, String string);

	   /**
	    * 软删除用户
	    * @author chenguang </p>
	    * @date 2020-06-01 16:21:51 </p>
	    * @param userId </p>
	    */
	   @Modifying
	   @Transactional(readOnly=false)
	   @Query("update User u set delFlag=0 where id =:id")
	   void removeById(@Param("id")String userId);
}
