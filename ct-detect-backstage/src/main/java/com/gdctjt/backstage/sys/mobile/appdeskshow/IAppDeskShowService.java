package com.gdctjt.backstage.sys.mobile.appdeskshow;

import com.gdctjt.backstage.sys.mobile.appdesk.AppDesk;
import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * app工作台
 * @author yefengfan
 * @date 2020年9月10日
 */
public interface IAppDeskShowService extends IService<AppDeskShow> {

    /**
     * 根据isShow和UserIds查询
     * @date 2020-10-15 08:18:14
     * @param userIds
     * @param pageable
     * @param roleUserList
     * @return
     */
    List<AppDesk> findByIsShowAndUserIds(String userIds, List<String> roleUserList, Pageable pageable);


    /**
     * 根据childId、userIds查询数据
     * @date 2020-10-15 08:18:15
     * @param childId
     * @param userIds
     * @return
     */
    AppDeskShow findByChildrenMenuIdAndUserIds(String childId,String userIds);

    /**
     * 根据childId,userId删除数据
     * @date 2020-10-15 08:18:16
     * @param childId
     * @param userId
     * @return
     */
    void delete(String childId,String userId);

    /**
     * 根据appDeskShow删除数据
     * @date 2020-10-15 08:18:14
     * @param appDeskShow
     * @return
     */
    void delete(AppDeskShow appDeskShow);

    /**
     * 根据userId删除数据
     * @date 2020-10-15 08:18:16
     * @param userId
     * @return
     */

    void delete(String userId);

    /**
     * 根据ChildrenMenuId批量删除数据
     * @date 2020-10-15 08:18:17
     * @param childerId
     * @return
     */
    void deleteByChildrenMenuIdIn(List<String> childerId);

    /**
     * 保存app工作台展示功能
     * @author houxiaohui
     * @date 2022/4/22 10:05
     * @param userIdList
     * @param appDesk
     * @return void
     */
    void saveAll(List<String> userIdList, AppDesk appDesk);

}
