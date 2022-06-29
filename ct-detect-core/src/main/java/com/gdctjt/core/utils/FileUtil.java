package com.gdctjt.core.utils;

import lombok.extern.slf4j.Slf4j;

import java.io.*;

/**
 * 文件操作工具
 * @author zhangke
 */
@Slf4j
public class FileUtil {

    /**
     * 删除文件
     */
    public void delAllFile(File directory){
        if (!directory.isDirectory()){
            directory.delete();
        } else{
            File [] files = directory.listFiles();
            // 空文件夹
            if (files.length == 0){
                directory.delete();
                return;
            }
            // 删除子文件夹和子文件
            for (File file : files){
                if (file.isDirectory()){
                    delAllFile(file);
                } else {
                    file.delete();
                }
            }
            // 删除文件夹本身
            directory.delete();
        }
    }

	/** 
     * 获得指定文件的byte数组 
     */  
	public byte[] getBytes(String filePath){
	    File file = new File(filePath);
        return getBytes(file);
    }

    /**
     * 获得指定文件的byte数组
     */
    public byte[] getBytes(File file){
        byte[] buffer = null;
        try {
            FileInputStream fis = new FileInputStream(file);
            ByteArrayOutputStream bos = new ByteArrayOutputStream(1000);
            byte[] b = new byte[1000];
            int n;
            while ((n = fis.read(b)) != -1) {
                bos.write(b, 0, n);
            }
            fis.close();
            bos.close();
            buffer = bos.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return buffer;
    }
    
    /** 
     * 根据byte数组，生成文件 
     */  
    public void getFile(byte[] bfile, String filePath,String fileName) {  
        BufferedOutputStream bos = null;  
        FileOutputStream fos = null;  
        File file;
        try {  
            File dir = new File(filePath);
            //判断文件目录是否存在
            if(!(dir.exists() && dir.isDirectory())){
                dir.mkdirs();
            }
            if(filePath.endsWith("/") || filePath.endsWith("\\"))
            {
            	file = new File(filePath+fileName);
            }else{
            	file = new File(filePath+"/"+fileName); 
            }
            fos = new FileOutputStream(file);  
            bos = new BufferedOutputStream(fos);
            bos.write(bfile);
        } catch (Exception e) {  
            e.printStackTrace();  
        } finally {  
            if (bos != null) {  
                try {  
                    bos.close();  
                } catch (IOException e1) {  
                    e1.printStackTrace();  
                }  
            }  
            if (fos != null) {  
                try {  
                    fos.close();  
                } catch (IOException e1) {  
                    e1.printStackTrace();  
                }  
            }  
        }  
    }

//    /**
//     * 根据byte数组，将word文件转化成md文件
//     */
//    public void docx2md(byte[] bfile, String filePath,String fileName) {
//        XWPFWordExtractor re = null;
//        OutputStreamWriter fw = null;
//        BufferedWriter bw = null;
//        try {
//            InputStream is = new ByteArrayInputStream(bfile);
//            XWPFDocument doc = new XWPFDocument(is);
//            re = new XWPFWordExtractor(doc);
//            String content = String.valueOf(re.getText());
//
//            File md = new File(filePath + fileName);
//            fw = new OutputStreamWriter(new FileOutputStream(md), StandardCharsets.UTF_8);
//            bw = new BufferedWriter(fw);
//            bw.write(content);
//            bw.flush();
//            bw.close();
//            fw.close();
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (re != null) {
//                try {
//                    re.close();
//                } catch (IOException e1) {
//                    e1.printStackTrace();
//                }
//            }
//            if (fw != null) {
//                try {
//                    fw.close();
//                } catch (IOException e1) {
//                    e1.printStackTrace();
//                }
//            }
//            if (bw != null) {
//                try {
//                    bw.close();
//                } catch (IOException e1) {
//                    e1.printStackTrace();
//                }
//            }
//        }
//    }

    public String getFilePath()
    {
        String saveDirectory = System.getProperty("user.dir");
        File saveDirectoryFile = new File(saveDirectory);
        if (!saveDirectoryFile.exists()) {
            saveDirectoryFile.mkdirs();
        }
        String tmpPath = "";
        log.info("生成文件路径：{}",saveDirectoryFile);
        tmpPath = saveDirectory + File.separator + "temp"+File.separator;
        File tmpFile = new File(tmpPath);
        if (!tmpFile.exists()) {
            tmpFile.mkdirs();
        }
        tmpPath = tmpPath.replaceAll("\\\\", "/");
        // 原始文件
        File  originalFile = new File(tmpPath);
        String sourcePath = originalFile.getAbsolutePath().replaceAll("\\\\", "/");
        return sourcePath;
    }
}
