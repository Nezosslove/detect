package com.gdctjt.backstage.core.util;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;

import java.nio.charset.Charset;
import java.util.List;

public class TxtUtils
{

    public static void main(String[] args)
    {
        String filePath = "E:\\工作文档\\试验检测\\元下田力学试验设备及其数据文件20230301\\17\\17.txt";
        List<String> rowList = FileUtil.readLines(filePath, Charset.forName("GBK"));
        boolean flag = false;
        int index = 0;
        for (String str : rowList)
        {
            if (flag)
            {
                if (index > 0)
                {
                    List<String> list = StrUtil.split(str, StrUtil.TAB);
                    System.out.println(list);
                }
                else
                {
                    System.out.println(str);
                }
                index++;
            }
            if (str.contains("曲线采样值"))
            {
                flag = true;
            }
        }
    }
}