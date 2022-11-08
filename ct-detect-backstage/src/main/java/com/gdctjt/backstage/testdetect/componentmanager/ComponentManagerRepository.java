package com.gdctjt.backstage.testdetect.componentmanager;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 构件管理Repository
 * @author leiyunhong
 * @date 2022-09-07 09:20:34
 */
@Repository
public interface ComponentManagerRepository extends IBaseRepository<ComponentManager, String>
{
    /**
     * 查询所有构件管理
     * @author leiyunhong
     * @date 2022-09-07 09:34:14
     * @param delFlag
     */
    List<ComponentManager> findByDelFlagOrderBySortOrderAsc(String delFlag);
}
