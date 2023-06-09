package com.gdctjt.backstage.testdetect.instrumentpassword;

import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * 设备密码 接口
 * @author leiyunhong
 */
public interface IInstrumentPasswordService extends IService<InstrumentPassword>
{
    /**
     * 设备密码查询
     * @author leiyunhong
     * @date 2023-05-19 11:46:47
     * @param instrumentCode 设备编号
     */
    List<InstrumentPassword> findByInstrumentCode(String instrumentCode);

    /**
     * 列表查询
     * @author leiyunhong
     * @date 2023-05-19 13:47:58
     * @param rangDeptIdOriginList 部门ids
     * @param code 编码
     * @param deptName 所属机构
     * @param instrumentType 型号字典
     * @param pageable 分页信息
     */
    Page<InstrumentVO> listJson(List<String> rangDeptIdOriginList, String code, String deptName, String instrumentType, Pageable pageable);

    /**
     * 批量保存
     * @author leiyunhong
     * @date 2023-05-19 14:43:15
     * @param instrumentPasswordList
     */
    List<InstrumentPassword> saveAll(List<InstrumentPassword> instrumentPasswordList);


    /**
     * 设备密码查询
     * @author leiyunhong
     * @date 2023-05-19 11:46:47
     * @param instrumentCodeList 设备编号s
     */
    List<InstrumentPassword> findByInstrumentCodeIn(List<String> instrumentCodeList);
}
