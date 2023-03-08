package com.gdctjt.backstage.core.util;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.sql.*;
import java.util.*;

public class txtUtils {

    public static void main(String[] args) throws Exception {
        String filePath = "C:\\Users\\Administrator\\Downloads\\元下田力学试验设备及其数据文件20230301\\6\\YP202010534.txt";
        FileInputStream fin = new FileInputStream(filePath);
        InputStreamReader reader = new InputStreamReader(fin,"GBK");
        BufferedReader buffReader = new BufferedReader(reader);
        String strTmp = "";
        while((strTmp = buffReader.readLine())!=null){
            System.out.println(strTmp);
        }
        buffReader.close();

    }
}