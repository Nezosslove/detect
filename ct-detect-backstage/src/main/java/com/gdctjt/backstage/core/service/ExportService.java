/**
 *
 */
package com.gdctjt.backstage.core.service;

import cn.afterturn.easypoi.excel.annotation.ExcelTarget;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.enmus.ExcelType;
import cn.afterturn.easypoi.excel.entity.params.ExcelExportEntity;
import cn.afterturn.easypoi.excel.export.ExcelExportService;
import cn.afterturn.easypoi.exception.excel.ExcelExportException;
import cn.afterturn.easypoi.exception.excel.enums.ExcelExportEnum;
import cn.afterturn.easypoi.util.PoiPublicUtil;
import com.deepoove.poi.data.CellRenderData;
import com.deepoove.poi.data.style.CellStyle;
import com.deepoove.poi.data.style.ParagraphStyle;
import com.deepoove.poi.data.style.Style;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.feign.upload.file.IFileFeign;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xwpf.model.XWPFHeaderFooterPolicy;
import org.apache.poi.xwpf.usermodel.*;
import org.apache.xmlbeans.impl.xb.xmlschema.SpaceAttribute;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.math.BigInteger;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * 适用于导出 多个sheet，自定义表头的excel
 * @author xiaoqiang
 * @date 2021年8月6日
 */
@Service
public class ExportService extends ExcelExportService implements IExportService
{
	@Autowired
	private IFileFeign fileFeign;
	@Autowired
	private IUserService userService;
	/**
	 * 整个表的每行中从左到右设定每个单元格的宽度
	 */
	double [] colWidthsCm = {2.95,12.08};
	/**
	 * 整个表格的宽度
	 */
	double widthCm = 14.63;
	/**
	 * 行高
	 */
	double cm = 1.08;
	
	/**
	 * 单元格字体
	 */
	String cellFont = "宋体";
	
	/**
	 * 单元格字体大小（五号）
	 */
	double cellFontSize = 10.5;
	
	/**
	 * 页脚字体
	 */
	String footFont = "仿宋";
	/**
	 * 页脚字体大小
	 */
	int footFontSize = 10;
	/**
	 * 流程状态：成功结束
	 */
	String bpm_status_success_end = "成功结束";
	
	/**
	 * 流程状态：流程终止
	 */
	String bpm_status_termination = "流程终止";

    @SuppressWarnings("unchecked")
    @Override
    public Workbook exportExcel(List<Map<String, Object>> list)
    {
        Workbook workbook = new HSSFWorkbook();
        for (Map<String, Object> map : list)
        {
            ExportParams entity = (ExportParams) map.get("title");
            Class<?> pojoClass = ExportParams.class;
            List<ExcelExportEntity> entityList = (List<ExcelExportEntity>) map.get("entityList");
            Collection<?> dataSet = (Collection<?>) map.get("data");
            if (LOGGER.isDebugEnabled())
            {
                LOGGER.debug("Excel export start ,class is {}", pojoClass);
                LOGGER.debug("Excel version is {}", entity.getType().equals(ExcelType.HSSF) ? "03" : "07");
            }
            if (workbook == null || entity == null || pojoClass == null || dataSet == null)
            {
                throw new ExcelExportException(ExcelExportEnum.PARAMETER_ERROR);
            }
            try
            {
                List<ExcelExportEntity> excelParams = entityList;
                // 得到所有字段
                Field[] fileds = PoiPublicUtil.getClassFields(pojoClass);
                ExcelTarget etarget = pojoClass.getAnnotation(ExcelTarget.class);
                String targetId = etarget == null ? null : etarget.value();
                getAllExcelField(entity.getExclusions(), targetId, fileds, excelParams, pojoClass, null, null);
                // 获取所有参数后,后面的逻辑判断就一致了
                createSheetForMap(workbook, entity, excelParams, dataSet);
            }
            catch (Exception e)
            {
                LOGGER.error(e.getMessage(), e);
                throw new ExcelExportException(ExcelExportEnum.EXPORT_ERROR, e.getCause());
            }
        }
        return workbook;
    }
    
    @Override
    public void createFooter(XWPFDocument document)throws Exception
	{
		/**
		 * 生成页脚段落
		 * 给段落设置宽度占满一行
		 */
		// 类处理排序，并为文档提供正确的页眉和页脚。
		XWPFHeaderFooterPolicy policy = document.getHeaderFooterPolicy();
		// 获取页脚
		XWPFFooter footer = policy.createFooter(STHdrFtr.DEFAULT);
		// 创建段落
		XWPFParagraph paragraph = footer.createParagraph();
		// 对齐方式
		paragraph.setAlignment(ParagraphAlignment.CENTER);
		paragraph.setVerticalAlignment(TextAlignment.CENTER);
		// 边框
//		paragraph.setBorderTop(Borders.THICK);
		CTTabStop tabStop = paragraph.getCTP().getPPr().addNewTabs().addNewTab();
		tabStop.setVal(STTabJc.RIGHT);
		int twipsPerInch = 1440;
		tabStop.setPos(BigInteger.valueOf(6 + twipsPerInch));
		
		/**
		 * 给段落创建元素
		 */
		XWPFRun run = paragraph.createRun();

		// 生成页码
		run = paragraph.createRun();
		run.setText("第");
		setWXPFRunStyle(run, footFont, footFontSize);
		
		run = paragraph.createRun();
		CTFldChar fldChar = run.getCTR().addNewFldChar();
		fldChar.setFldCharType(STFldCharType.Enum.forString("begin"));
		
		run = paragraph.createRun();
		CTText ctText = run.getCTR().addNewInstrText();
		ctText.setStringValue("PAGE \\* MERGEFORMAT");
		ctText.setSpace(SpaceAttribute.Space.Enum.forString("preserve"));
		setWXPFRunStyle(run, footFont, footFontSize);
		
		fldChar = run.getCTR().addNewFldChar();
		fldChar.setFldCharType(STFldCharType.Enum.forString("end"));
		
		run = paragraph.createRun();
//		run.setText("页共");
//		setWXPFRunStyle(run, footFont, footFontSize);
//
//		run = paragraph.createRun();
//		fldChar = run.getCTR().addNewFldChar();
//		fldChar.setFldCharType(STFldCharType.Enum.forString("begin"));
//
//		run = paragraph.createRun();
//		ctText = run.getCTR().addNewInstrText();
//		ctText.setStringValue("NUMPAGES \\* MERGEFORMAT");
//		ctText.setSpace(SpaceAttribute.Space.Enum.forString("preserve"));
//		setWXPFRunStyle(run, footFont, footFontSize);
//
//		fldChar = run.getCTR().addNewFldChar();
//		fldChar.setFldCharType(STFldCharType.Enum.forString("end"));
//
//		run = paragraph.createRun();
		run.setText("页");
		setWXPFRunStyle(run, footFont, footFontSize);
	}
	
	/**
	 * 设置页脚字体样式
	 *
	 * @author xiaoqiang
	 * @date 2021年8月29日
	 * @param r1
	 * @param font
	 * @param fontSize
	 * @return void
	 */
	private void setWXPFRunStyle(XWPFRun r1, String font, int fontSize)
	{
		r1.setFontSize(fontSize);
		CTRPr rPr = r1.getCTR().isSetRPr() ? r1.getCTR().getRPr() : r1.getCTR().addNewRPr();
		CTFonts fonts = rPr.isSetRFonts() ? rPr.getRFonts() : rPr.addNewRFonts();
		fonts.setAscii(font);
		fonts.setEastAsia(font);
		fonts.setHAnsi(font);
	}

	@Override
	public void setCellRenderDataCellStyle(CellRenderData cellRenderData)
	{
		Style style = new Style(cellFont, cellFontSize);
		CellStyle cellStyle = cellRenderData.getCellStyle();
		ParagraphStyle defaultParagraphStyle = cellStyle.getDefaultParagraphStyle();
		defaultParagraphStyle.setDefaultTextStyle(style);
		cellStyle.setDefaultParagraphStyle(defaultParagraphStyle);
		cellRenderData.setCellStyle(cellStyle);
	}

}
