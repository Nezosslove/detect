package com.gdctjt.report.core.util;

import com.lowagie2.text.Document;
import com.lowagie2.text.DocumentException;
import com.lowagie2.text.Element;
import com.lowagie2.text.pdf.*;

import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Pdf工具类
 * @author yeguanhong
 * @date 2020-07-29 10:52:22
 */
public class PdfUtil
{

	/**
	 * 评标报告附件增加页脚的处理方法
	 * @author yeguanhong
	 * @date 2020-07-29 10:42:29
	 * @param inputFileFullPath 传入的pdf文件全路径
	 * @param outputFileFullPath 添加页脚后的pdf文件全路径
	 */
	public void tenderReportFooter(String inputFileFullPath, String outputFileFullPath) throws Exception
	{
		PdfReader reader = new PdfReader(inputFileFullPath);
		PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(outputFileFullPath));
		BaseFont base = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.EMBEDDED);
		int total = reader.getNumberOfPages() + 1;
		PdfContentByte under;
		for (int i = 1; i < total; i++)
		{
			under = stamper.getOverContent(i);
			under.beginText();
			Color cyan = new Color(0, 0, 0);

			under.setColorFill(cyan);
			under.setFontAndSize(base, 13);

			under.showTextAligned(Element.ALIGN_LEFT,"评标委员会主任委员:", 40, 57, 0);
			under.showTextAligned(Element.ALIGN_LEFT,"评标委员会委员:", 40, 27, 0);

			// 字体设置结束
			under.endText();
		}
		reader.close();
		stamper.close();
	}

	/**
	 *
	 * @author yeguanhong
	 * @date 2020-07-29 14:25:48
	 * @param savePath 文件保存的路径，不包括文件名，以系统文件分隔符结尾
	 * @param fileName 合并后生成的文件名称，不需要文件扩展名
	 * @param fileFullPaths 需要合并的文件的完整路径
	 * @return 合成的文件的完整路径
	 */
	public String mergePDF(String savePath, String fileName, List<String> fileFullPaths)
	{
		List<String> listFile = new ArrayList<String>();
		for(String fileFullPath : fileFullPaths)
		{
			if((new File(fileFullPath)).exists())
			{
				listFile.add(fileFullPath);
			}
		}
		savePath = savePath + fileName + ".pdf";
		// 如果是多个PDF文件进行合并
		if (listFile.size() > 1)
		{
			// 多个PDF文件合并
			mergePdfFiles(listFile, savePath);
			savePath.subSequence(savePath.lastIndexOf("/"), savePath.length()).toString();
		}
		else
		{
			reNameFile(listFile, savePath);
		}
		return savePath;
	}

	/**
	 * 文件重命名
	 * @author yeguanhong
	 * @date 2020-07-29 10:50:30
	 * @param fileFullPaths 需要重命名的文件
	 * @param newFileFullPath 新文件的完整路径
	 * @return boolean
	 */
	private boolean reNameFile(List<String> fileFullPaths, String newFileFullPath)
	{
		File oldFile = null;
		if (fileFullPaths != null)
		{
			for(String fileFullPath : fileFullPaths)
			{
				oldFile = new File(fileFullPath);
			}
			if (oldFile == null)
			{
				return false;
			}
			File newFile = new File(newFileFullPath);
			if(oldFile.renameTo(newFile))
			{
				return true;
			}
		}
		return false;
	}

	/**
	 * 多个Pdf文件合并
	 * @author yeguanhong
	 * @date 2020-07-29 14:29:00
	 * @param fileFullPaths 需要合并额pdf文件完整路径
	 * @param savePath 合成的文件的完成路径
	 * @return boolean
	 */
	private boolean mergePdfFiles(List<String> fileFullPaths, String savePath)
	{
		try
		{
			Document document = new Document(new PdfReader(fileFullPaths.get(0)).getPageSize(1));
			PdfCopy copy = new PdfCopy(document, new FileOutputStream(savePath));
			document.open();
			for(String fileFullPath : fileFullPaths)
			{
				PdfReader reader = new PdfReader(fileFullPath);
				int n = reader.getNumberOfPages();
				for(int j = 1; j <= n; j++)
				{
					document.newPage();
					PdfImportedPage page = copy.getImportedPage(reader, j);
					copy.addPage(page);
				}
			}
			document.close();
			return true;
		}
		catch (DocumentException |IOException e)
		{
			e.printStackTrace();
			return false;
		}
	}



	public static void main(String[] args) throws Exception
	{
		// 测试添加页脚
		String inputFile = "F:/近年财务状况表.pdf";
		String outputFile = "F:/近年财务状况表1.pdf";
		ExpertUtil.pdfUtil.tenderReportFooter(inputFile,outputFile);

		// 测试合并
		String savePath = "F:/";
		String reportName = "合成的文件";
		Date startDate = new Date();
		List<String> files = new ArrayList<>();
		files.add("F:/近年财务状况表.pdf");
		files.add("F:/近年财务状况表1.pdf");
		ExpertUtil.pdfUtil.mergePDF(savePath, reportName, files);
		System.out.println((new Date()).getTime() - startDate.getTime());

	}
}
