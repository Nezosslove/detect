package com.gdctjt.backstage.testdetect.datareturnrecord;

import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 试验数据回传记录 接口
 * @author leiyunhong
 */
public interface IDataReturnRecordService extends IService<DataReturnRecord>
{
    /**
     * 列表查询
     * @author leiyunhong
     * @date 2023-05-18 15:15:04
     * @param rangDeptIdOriginList 部门ids
     * @param instrumentCode 设备编号
     * @param deptName 所属机构
     * @param startDate 开始日期
     * @param endDate 结束日期
     * @param pageable 分页信息
     */
    Page<DataReturnRecord> listJson(List<String> rangDeptIdOriginList, String instrumentCode, String deptName, String startDate, String endDate, Pageable pageable);
}
