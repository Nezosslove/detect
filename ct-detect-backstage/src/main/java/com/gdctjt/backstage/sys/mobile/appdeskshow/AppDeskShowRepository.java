package com.gdctjt.backstage.sys.mobile.appdeskshow;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * app工作台默认展示功能
 * @author yefengfan
 * @date 2020年9月10日
 */

@Repository
public interface AppDeskShowRepository extends IBaseRepository<AppDeskShow,String> {

    /**
     * 通过isShow和userIds和sortOrder顺序查询数据
     * @date 2020-10-15 08:18:14
     * @param isShow
     * @param userIds
     * @return
     */
    List<AppDeskShow> findByIsShowAndUserIdsOrderBySortOrderAsc(String isShow,String userIds);

    /**
     * 根据ChildrenMenuId和userIds查询数据
     * @date 2020-10-15 08:18:15
     * @param childId
     * @param userIds
     * @return
     */
    AppDeskShow findByChildrenMenuIdAndUserIds(String childId,String userIds);

    /**
     * 根据userIds,delFlag查询数据
     * @date 2020-10-15 08:18:16
     * @param userId
     * @param delFlag
     * @return
     */
    List<AppDeskShow> findByDelFlagAndUserIds(String delFlag,String userId);

    /**
     * 根据childerId批量删除数据
     * @date 2020-10-15 08:18:17
     * @param childerId
     * @return
     */
    @Modifying
    @Query(value = "UPDATE sys_bs_app_desk_show SET del_flag = '1' WHERE children_menu_id IN :childerId ", nativeQuery = true)
    void deleteBatch(@Param("childerId") List<String> childerId);







}
