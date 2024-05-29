/**
 *
 */
package com.gdctjt.backstage.core.service;

import com.deepoove.poi.data.CellRenderData;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

import java.util.List;
import java.util.Map;

/**
 *
 * @author xiaoqiang
 * @date 2021年8月10日
 */
public interface IExportService
{
    /**
     * 适用于导出 多个sheet，可自定义表头的excel
     * @author xiaoqiang
     * @date 2021年8月6日
     */
    Workbook exportExcel(List<Map<String, Object>> list);
    
    /**
     * 生成页脚
     * @author xiaoqiang
     * @date 2021年8月29日
     * @param document
     * @throws Exception
     * @return void
     */
    void createFooter(XWPFDocument document)throws Exception;
    
    /**
     * 设置CellRenderData格式
     * @author xiaoqiang
     * @date 2021年8月31日
     * @param cellRenderData
     * @return void
     */
    void setCellRenderDataCellStyle(CellRenderData cellRenderData);

}
