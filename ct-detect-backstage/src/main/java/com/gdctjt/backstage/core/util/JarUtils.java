package com.gdctjt.backstage.core.util;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.FileCopyUtils;
 
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
 
@Slf4j
public class JarUtils {
 
    public static void extractFilesFromJar(String targetFolderInJar, String destDir) {
        String jarFile = System.getProperty("java.class.path");
 
        if (StringUtils.isBlank(jarFile) || !jarFile.endsWith(".jar")) {
            log.error("定位jar失败");
            return;
        }
        try (JarFile jar = new JarFile(jarFile)) {
            Enumeration enumeration = jar.entries();
            while (enumeration.hasMoreElements()) {
                JarEntry jarEntry = (JarEntry) enumeration.nextElement();
                // BOOT-INF/classes/linux_so/libssl.so
                // BOOT-INF/classes/windows_dll/HCNetSDKCom/AudioRender.dll
                String name = jarEntry.getName();
                // 根据路径定位目标文件
                if (!name.startsWith( targetFolderInJar )) {
                    continue;
                }
                // 优化路径名称，这里也可以直接用jarEntry.getName()来看下效果
                // "/HCNetSDKCom/AudioRender.dll"
                String fixedName = jarEntry.getName().replace(targetFolderInJar, "");
                // "E:/git/gw_iPark/dll/windows_test1/HCNetSDKCom/AudioRender.dll"
                // String destPath = destDir + File.separator + fixedName;
                String destPath = destDir + fixedName;
                System.out.println( "destPath = " + destPath );
                File file = new File( destPath );
                if( jarEntry.isDirectory() ) {
                    // 是目录
                    file.mkdirs();
                }else {
                    // 是文件
                    // try (InputStream is = jar.getInputStream(jarEntry);
                    try (InputStream is = jar.getInputStream( jar.getEntry(name) );
                         FileOutputStream fos = new FileOutputStream(file)) {
                        FileCopyUtils.copy( is,fos );
                    }
                }
            }
        } catch (IOException e) {
            log.error("提取文件异常", e);
        }
    }
}