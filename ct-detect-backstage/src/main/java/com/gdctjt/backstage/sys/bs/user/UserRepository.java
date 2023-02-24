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
 *
 * @author chenguang
 * @date 2019-07-08 18:57:17
 */
@Repository
public interface UserRepository extends IBaseRepository<User, String>
{

    @Modifying
    @Transactional(readOnly = false)
    @Query("delete from User where id in (:ids)")
    public void delBatch(@Param("ids") String[] ids);

    /**
     * 根据登录名查询用户信息
     *
     * @param userAccount
     * @return </p>
     * @author chenguang </p>
     * @date 2019-07-10 12:31:01 </p>
     */
    User findByLoginname(String userAccount);

    /**
     * 根据手机号码查询用户
     *
     * @param phone
     * @return </p>
     * @author chenguang </p>
     * @date 2019-07-10 17:17:59 </p>
     */
    User findByPhone(String phone);

    /**
     * 查询用户列表信息
     *
     * @param ids
     * @param delFlag
     * @param buildPageRequest
     * @return
     * @author chenguang
     * @date 2021年7月12日上午11:04:05
     */
    Page<User> findByIdInAndDelFlag(List<String> ids, String delFlag, Pageable buildPageRequest);

    /**
     * 根据用户id列表查询用户
     *
     * @param listUserId
     * @param delFlag
     * @return </p>
     * @author chenguang </p>
     * @date 2019-09-22 22:32:16 </p>
     */
    List<User> findByIdInAndDelFlag(List<String> listUserId, String delFlag);

    /**
     * 根据状态查询用户
     *
     * @param delFlag
     * @param string
     * @return </p>
     * @author chenguang </p>
     * @date 2020-06-01 10:19:14 </p>
     */
    List<User> findByDelFlagAndStatus(String delFlag, String string);

    /**
     * 软删除用户
     *
     * @param userIdList </p>
     * @author chenguang </p>
     * @date 2020-06-01 16:21:51 </p>
     */
    @Modifying
    @Query(value = "UPDATE ct_sys_user SET del_flag = '0' where id IN :userIdList", nativeQuery = true)
    void removeByIdIn(@Param("userIdList") List<String> userIdList);

    /**
     * 保存用户头像信息
     *
     * @param userId
     * @param avatar
     * @author chenguang </p>
     * @date 2020年12月27日上午10:29:53</p>
     */
    @Modifying
    @Transactional(readOnly = false)
    @Query("update User u set u.avatar=:avatar where id =:id")
    void updateAvatar(@Param("id") String userId, @Param("avatar") String avatar);

    /**
     * 验证邮箱唯一性
     *
     * @param email
     * @param yes
     * @author chenguang </p>
     * @date 2020年10月1日下午8:52:00</p>
     * @return</p>
     */
    Integer countByEmailAndDelFlag(String email, String yes);

    /**
     * 验证邮箱唯一性
     *
     * @param email
     * @param id
     * @param yes
     * @author chenguang </p>
     * @date 2020年10月1日下午8:52:18</p>
     * @return</p>
     */
    Integer countByEmailAndIdNotAndDelFlag(String email, String id, String yes);

    /**
     * 验证手机号码唯一性
     *
     * @param phone
     * @param yes
     * @author chenguang </p>
     * @date 2020年10月1日下午8:53:07</p>
     * @return</p>
     */
    Integer countByPhoneAndDelFlag(String phone, String yes);

    /**
     * 验证手机号码唯一性
     *
     * @param phone
     * @param id
     * @param yes
     * @author chenguang </p>
     * @date 2020年10月1日下午8:53:23</p>
     * @return</p>
     */
    Integer countByPhoneAndIdNotAndDelFlag(String phone, String id, String yes);

    List<User> findByDelFlag(String delFlag);

    public Integer countByLoginnameAndDelFlag(String loginname, String yes);

    public Integer countByLoginnameAndIdNotAndDelFlag(String loginname, String id, String yes);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE ct_sys_user SET `password` = :password where id IN :userIdList", nativeQuery = true)
    void resetPassword(@Param("userIdList") List<String> userIdList, @Param("password") String password);

    @Modifying(clearAutomatically = true)
    @Query(value = "UPDATE ct_sys_user SET `password` = :password where id = :userIdList", nativeQuery = true)
    void changePassword(@Param("userIdList") String userId, @Param("password") String password);

    @Transactional
    @Modifying(clearAutomatically = true)
    @Query("update User u set u.status=:status where u.id=:userId")
    void updateStatus(@Param("userId") String userId, @Param("status") String status);

    /**
     * 通过ids查询激活状态的有效用户
     *
     * @param idList
     * @param status
     * @param delFlag
     * @return
     * @author durenniu
     * @date 2021-11-19 16:07:12
     */
    List<User> findByIdInAndStatusAndDelFlag(List<String> idList, String status, String delFlag);

    /**
     * 获取用户列表信息
     *
     * @param search 查询关键字
     * @return List<User>
     * @author zhangke
     * @date 2021/8/11 15:31
     */
    @Query(value = "select * from ct_sys_user where if (:search is not null && :search <> '', username like concat('%',:search,'%') " +
            "or phone like concat('%',:search,'%'), 1 = 1) and del_flag = '1' order by CONVERT(username USING gbk ) COLLATE gbk_chinese_ci ASC ", nativeQuery = true)
    List<User> findByUserNameOrPhone(@Param("search") String search);

    /**
     * 更新用户电子签名
     * @author houxiaohui
     * @date 2022/7/1 14:10
     * @param userId	用户Id
     * @param signSessionId	电子签名附件Id
     * @return void
     */
    @Query(value = "UPDATE ct_sys_user SET sign_session_id = :signSessionId WHERE id = :userId AND del_flag = '1' ", nativeQuery = true)
    @Modifying
    void updateSignatureSessionId(@Param("userId")String userId, @Param("signSessionId")String signSessionId);

    /**
     * 获取用户ids
     * @author zhangke
     * @date 2021/8/2 14:32
     * @param userName 用户名
     * @return List<String>
     */
    @Query("select id from User where username like %:userName%")
    List<String> findIdsByUserNameLike(@Param("userName") String userName);

    /**
     * 根据用户姓名获取用户list
     * @author: yekuncai
     * @date: 2023/2/24 11:22
     * @param usernameList
     * @param delFlag
     * @return:
     */
    List<User> findByUsernameInAndDelFlag(List<String> usernameList, String delFlag);
}
