package com.gdctjt.backstage.testdetect.datareturnrecord;

import com.gdctjt.core.repository.IBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * 试验数据回传记录 Repository
 * @author leiyunhong
 */
@Repository
public interface DataReturnRecordRepository extends IBaseRepository<DataReturnRecord, String>
{
    /**
     * 试验数据回传记录查询
     * @author leiyunhong
     * @date 2023-05-22 13:43:25
     * @param instrumentCode 设备编号
     * @param fileName 文件名称
     * @param testDate 实验时间
     * @param delFlag 删除标识
     */
    DataReturnRecord findByInstrumentCodeAndFileNameAndTestDateAndDelFlag(String instrumentCode, String fileName, Date testDate, String delFlag);

    /**
     * 查询最近7天有数据的实验日期
     * @author leiyunhong
     * @date 2023-06-01 09:08:32
     * @param deptId 实验室机构id
     * @param delFlag 删除标识
     */
    @Query(value = "select distinct DATE_FORMAT(test_date,'%Y-%m-%d') from td_data_return_record where dept_id=?1 and del_flag=?2 order by DATE_FORMAT(test_date,'%Y-%m-%d') desc limit 7 ", nativeQuery = true)
    List<String> findTestDateByDeptIdAndDelFlagOrderByTestDateDesc(String deptId, String delFlag);

    /**
     * 统计指定日期段的实验数量信息
     * @author leiyunhong
     * @date 2023-06-01 09:25:06
     * @param deptId 实验室机构id
     * @param testDateList 实验时间
     * @param delFlag 删除标识
     */
    @Query(value = "select DATE_FORMAT(test_date,'%Y-%m-%d'), count(*) from td_data_return_record where " +
            "dept_id=?1 and DATE_FORMAT(test_date,'%Y-%m-%d') in (?2) and del_flag=?3 " +
            "group by DATE_FORMAT(test_date,'%Y-%m-%d') order by DATE_FORMAT(test_date,'%Y-%m-%d') asc", nativeQuery = true)
    List<Object[]> findNumByDeptIdAndTestDateInAndDelFlagOrderByTestDateDesc(String deptId, List<String> testDateList, String delFlag);

    @Query(value = "select * from td_data_return_record where " +
            "dept_id=?1 and del_flag=?2 order by test_date desc limit 50", nativeQuery = true)
    List<DataReturnRecord> findByDeptIdAndDelFlagOrderByTestDateDesc(String deptId, String delFlag);
}
