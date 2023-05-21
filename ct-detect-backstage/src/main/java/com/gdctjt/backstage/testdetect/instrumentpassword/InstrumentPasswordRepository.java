package com.gdctjt.backstage.testdetect.instrumentpassword;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 设备密码 Repository
 * @author leiyunhong
 * @date 2023-05-19 11:56:35
 */
@Repository
public interface InstrumentPasswordRepository extends IBaseRepository<InstrumentPassword, String>
{
    /**
     * 根据设备编号查询密码信息
     * @author leiyunhong
     * @date 2023-05-19 11:48:28
     * @param instrumentCode 设备编号
     * @param delFlag 删除标识
     */
    List<InstrumentPassword> findByInstrumentCodeAndDelFlagOrderBySortDesc(String instrumentCode, String delFlag);

    /**
     * 查询已记录的设备编码
     * @author leiyunhong
     * @date 2023-05-19 13:56:58
     * @param delFlag 删除标识
     */
    @Query("select instrumentCode,count(*) from InstrumentPassword where delFlag=?1 group by instrumentCode")
    List<Object[]> findCodeNumberByDelFlag(String delFlag);
    
    /**
     * 批量根据设备编号查询密码信息
     * @author leiyunhong
     * @date 2023-05-19 14:54:17
     * @param instrumentCodes 设备编号s
     * @param delFlag 删除标识
     */
    List<InstrumentPassword> findByInstrumentCodeInAndDelFlagOrderBySort(List<String> instrumentCodes, String delFlag);
}
