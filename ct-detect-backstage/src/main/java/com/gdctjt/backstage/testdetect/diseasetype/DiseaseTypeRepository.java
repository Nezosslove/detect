package com.gdctjt.backstage.testdetect.diseasetype;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 病害类型Repository
 * @author yeguanhong
 * @date 2022-09-09 15:16:14
 */
@Repository
public interface DiseaseTypeRepository extends IBaseRepository<DiseaseType, String>
{
    /**
     * 查询所有病害类型
     * @author yeguanhong
     * @date 2022-09-09 15:16:41
     * @param delFlag 删除标识
     * @return List<DiseaseType>
     */
    List<DiseaseType> findByDelFlagOrderBySortOrderAsc(String delFlag);
}
