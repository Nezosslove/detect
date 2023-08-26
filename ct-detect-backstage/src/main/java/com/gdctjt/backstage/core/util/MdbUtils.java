package com.gdctjt.backstage.core.util;

import java.sql.*;
import java.util.*;

public class MdbUtils
{

    /**
     * 读取.mdb文件
     * @param mdbPath  mdb文件地址
     * @param username 用户名
     * @param password 密码
     */
    public static List<Map<String, Object>> resolverMdb(String mdbPath, String username, String password) throws Exception
    {
        List<Map<String, Object>> list = new ArrayList<>();
        Properties prop = new Properties();
        // 设置编码
        prop.put("charSet", "UTF-8");
        prop.put("user", username);
        prop.put("password", password);
        // 数据地址
        String dbUrl = "jdbc:ucanaccess://" + mdbPath;
        // 引入驱动
        Class.forName("net.ucanaccess.jdbc.UcanaccessDriver").newInstance();
        Connection conn = null;
        ResultSet tables = null;
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try
        {
            // 连接数据库资源
            conn = DriverManager.getConnection(dbUrl, prop);
            tables = conn.getMetaData().getTables(mdbPath, null, null, new String[]{"TABLE"});
            // 遍历获取多张表数据
            while (tables.next())
            {
                Map<String, Object> tableMap = new HashMap<>(16);
                Set<String> columnList = new HashSet<>();
                List<Map<String, String>> dataList = new ArrayList<>();
                String tableName = tables.getString(3);
                preparedStatement = conn.prepareStatement("select * from " + tableName);
                rs = preparedStatement.executeQuery();
                ResultSetMetaData data = rs.getMetaData();
                while (rs.next())
                {
                    Map<String, String> map = new HashMap<>();
                    for (int i = 1; i <= data.getColumnCount(); i++)
                    {
                        // 列名
                        String columnName = data.getColumnName(i);
                        map.put(columnName, rs.getString(i));
                        columnList.add(columnName);
                    }
                    dataList.add(map);
                }
                tableMap.put("name", tableName);
                tableMap.put("column", columnList);
                tableMap.put("data", dataList);
                list.add(tableMap);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        } finally
        {
            closeA1l(conn, preparedStatement, tables, rs);
        }
        return list;
    }

    /**
     * 连接mdb数据库
     * @author leiyunhong
     * @date 2023-05-19 09:39:41
     * @param mdbPath 数据库文件路径
     * @param username 用户名
     * @param password 密码
     */
    public static Connection getConnection(String mdbPath, String username, String password)
    {
        Properties prop = new Properties();
        // 设置编码
        prop.put("charSet", "UTF-8");
        prop.put("user", username);
        prop.put("password", password);
        // 数据地址，添加;immediatelyReleaseResources=true
        String dbUrl = "jdbc:ucanaccess://" + mdbPath + ";immediatelyReleaseResources=true";
        Connection conn = null;
        try
        {
            // 引入驱动
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            // 连接数据库资源
            conn = DriverManager.getConnection(dbUrl, prop);
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * 取得sql的数据集
     * @author leiyunhong
     * @date 2023-05-19 09:50:02
     * @param conn 数据库连接
     * @param tableName 表名
     */
    public static ResultSet getResultSet(Connection conn, String tableName)
    {
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        try
        {
            String sql = "select * from `" + tableName + "`";
            preparedStatement = conn.prepareStatement(sql);
            rs = preparedStatement.executeQuery();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            try
            {
                if (null != preparedStatement)
                {
                    preparedStatement.close();
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        return rs;
    }

    /**
     * 判断是否存在指定表
     * @author leiyunhong
     * @date 2023-05-19 09:50:02
     * @param conn 数据库连接
     * @param tableName 表名
     */
    public static Boolean existTable(Connection conn, String tableName)
    {
        PreparedStatement preparedStatement = null;
        ResultSet rs = null;
        boolean isExist = false;
        try
        {
            String sql = "select table_name from information_schema.TABLES where upper(table_name) = upper('" + tableName + "')";
            preparedStatement = conn.prepareStatement(sql);
            rs = preparedStatement.executeQuery();
            if (rs.next())
            {
                isExist = true;
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        finally
        {
            try
            {
                if (null != preparedStatement)
                {
                    preparedStatement.close();
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
            try
            {
                if (null != rs)
                {
                    rs.close();
                }
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        return isExist;
    }

    /**
     * 关闭所有的资源链接
     * @param conn              连接
     * @param preparedStatement 初始化 执行语句
     * @param tables            结果集
     * @param rs                结果集
     */
    public static void closeA1l(Connection conn, PreparedStatement preparedStatement, ResultSet tables, ResultSet rs)
    {
        try
        {
            if (null != rs)
            {
                rs.close();
            }
            if (null != tables)
            {
                tables.close();
            }
            if (null != preparedStatement)
            {
                preparedStatement.close();
            }
            if (null != conn)
            {
                conn.close();
            }
        } catch (Exception ignore)
        {
        }
    }


    public static void main(String[] args) throws Exception
    {
        String mdbPath = "E:\\工作文档\\试验检测\\元下田力学试验设备及其数据文件20230301\\1\\1.mdb";
        Connection connection = getConnection(mdbPath, "", "");
        ResultSet resultSet = getResultSet(connection, "ReportParam");
        while (resultSet.next())
        {
            System.out.println(resultSet);
        }

    }
}