package com.gdctjt.backstage.testdetect.instrument;

import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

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
    ImportResultVo importFile(MultipartFile[] files);

    /**
     * 列表
     * @author houxiaohui
     * @date 2022/6/30 9:51
     * @param search	搜索词
     * @param name	名称
     * @param code	编码
     * @param createBy	创建人
     * @param sort	排序字段
     * @param direction	排序方向
     * @param pageable	分页信息
     * @return org.springframework.data.domain.Page<com.gdctjt.backstage.testdetect.instrument.Instrument>
     */
    Page<Instrument> listJson(String search, String name, String code, String createBy, String sort, String direction, Pageable pageable);

    /**
     * 导出
     * @author houxiaohui
     * @date 2022/6/30 9:52
     * @param search	搜索词
     * @param name	名称
     * @param code	编码
     * @param createBy	创建人
     * @param sort	排序字段
     * @param direction	排序方向
     * @return java.util.List<com.gdctjt.backstage.testdetect.instrument.InstrumentExcelForm>
     */
    List<InstrumentExcelForm> exposeExcelForm(String search, String name, String code, String createBy, String sort, String direction);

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
}
