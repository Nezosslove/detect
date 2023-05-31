package com.gdctjt.backstage.testdetect.instrument;

import com.gdctjt.core.model.DictionaryData;
import com.gdctjt.core.service.IService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:02
 */
public interface IInstrumentService extends IService<Instrument>
{
    /**
     * 验证编码是否唯一
     * @author houxiaohui
     * @date 2022/6/29 15:18
     * @param id	id
     * @param code	编码
     * @return java.lang.Boolean
     */
    Boolean validateCode(String id, String code);

    /**
     * 导入
     * @author houxiaohui
     * @date 2022/6/30 9:51
     * @param files	文件
     * @return com.gdctjt.backstage.testdetect.instrument.ImportResultVo
     */
    Map<String, Object> importFile(MultipartFile[] files, List<String> deptIds);

    /**
     * 列表
     * @author houxiaohui
     * @date 2022/6/30 9:51
     * @param deptIds	部门ids
     * @param name	名称
     * @param code	编码
     * @param deptName	管理部门名称
     * @param sort	排序字段
     * @param direction	排序方向
     * @param pageable	分页信息
     * @return org.springframework.data.domain.Page<com.gdctjt.backstage.testdetect.instrument.Instrument>
     */
    Page<Instrument> listJson(List<String> deptIds, String name, String code, String brandModel, String deptName, String sort, String direction, Pageable pageable);

    /**
     * 导出
     * @author houxiaohui
     * @date 2022/6/30 9:52
     * @param deptIds 权限部门ids
     * @param name	名称
     * @param code	编码
     * @param deptName	管理部门
     * @param sort	排序字段
     * @param direction	排序方向
     * @return java.util.List<com.gdctjt.backstage.testdetect.instrument.InstrumentExcelForm>
     */
    List<InstrumentExcelForm> exposeExcelForm(List<String> deptIds, String name, String code,  String brandModel, String deptName, String sort, String direction);

    /**
     * 模糊搜索名称
     * @author houxiaohui
     * @date 2022/6/30 9:53
     * @param name	名称
     * @return java.util.List<java.lang.String>
     */
    List<String> searchName(String name);

    /**
     * 获取“名称+编号”按编号顺序列表
     * @author houxiaohui
     * @date 2022/6/30 11:51
     * @param
     * @return java.util.List<java.lang.String>
     */
    List<String> getInstrumentList();

    /**
     * 获取用户有权限的“名称+编号”按编号顺序列表
     * @author leiyunhong
     * @date 2023-02-23 16:14:35
     * @param deptIdList 机构ids
     */
    List<String> getInstrumentList(List<String> deptIdList);

    /**
     * 根据deptId查询数量
     * @author qianxinghui
     * @date 2023/3/3 11:51
     * @param
     * @return
     */
    List<Instrument> findByDeptld(String deptId);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param deptIdList
	 * @return List<Instrument>
	 */
	List<Instrument> findByDeptIdInOrderByCodeAsc(List<String> deptIdList);

	/**
	 *
	 * @author xiaoqiang
	 * @date 2023年5月12日
	 * @param idList
	 * @return List<Instrument>
	 */
	List<Instrument> findByIdIn(List<String> idList);

    /**
     * 获取全部设备编号-名称的Map
     * @author leiyunhong
     * @date 2023-05-18 15:42:17
     * @param instrumentCodeList 设备编号ids
     */
    Map<String, Instrument> getCodeAndNameMap(List<String> instrumentCodeList);

    /**
     * 通过code查询设备信息
     * @author leiyunhong
     * @date 2023-05-19 08:29:13
     * @param code 编码
     */
    Instrument findByCode(String code);

    /**
     * 设备编码数据字典
     * @author leiyunhong
     * @date 2023-05-19 14:34:24
     * @param deptIdList 部门id
     */
    List<DictionaryData> codeListByDeptIdIn(List<String> deptIdList);

    /**
     * 批量保存
     * @author leiyunhong
     * @date 2023-05-31 11:44:53
     * @param instrumentList
     */
    List<Instrument> saveAll(List<Instrument> instrumentList);
}
