package com.gdctjt.backstage.core.util;

import com.gdctjt.backstage.core.vo.ExcelReplaceDataVO;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.CellType;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

/**
 * excel表替换工具类
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
public class ExcelReplaceUtils {
    /**
     * 替换Excel模板文件内容
     * @param date           文档数据
     * @param sourceFilePath Excel模板文件路径
     */
    public static HSSFWorkbook replaceModel(List<ExcelReplaceDataVO> date, String sourceFilePath) throws IOException
    {
        POIFSFileSystem fs = new POIFSFileSystem(new FileInputStream(sourceFilePath));
        HSSFWorkbook wb = new HSSFWorkbook(fs);
        try
        {
            HSSFSheet sheet = wb.getSheetAt(0);
            for (ExcelReplaceDataVO data : date)
            {
                //获取单元格内容
                HSSFRow row = sheet.getRow(data.getRow());
                HSSFCell cell = row.getCell((short) data.getColumn());
                String str = cell.getStringCellValue();
                //替换单元格内容
                str = str.replace(data.getKey(), data.getValue());
                //写入单元格内容
                cell.setCellType(CellType.STRING);
                cell.setCellValue(str);
            }
        } catch (Exception e)
        {
            e.printStackTrace();
        }
        return wb;
    }
}