package com.gdctjt.backstage.testdata.detectmdbdata;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.enums.InstrumentTypeEnum;
import com.gdctjt.backstage.core.util.MdbUtils;
import com.gdctjt.backstage.testdetect.datareturnrecord.DataReturnRecord;
import com.gdctjt.backstage.testdetect.datareturnrecord.IDataReturnRecordService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.instrumentpassword.InstrumentPassword;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.nio.charset.Charset;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 实验检测图表数据 Service
 * @author leiyunhong
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DetectMdbDataService implements IDetectMdbDataService
{
    private final MongoTemplate mongoTemplate;
    private final IDataReturnRecordService dataReturnRecordService;

    @Override
    public void getDetectMdbData(Map<String, Object> map, String dataReturnRecordId)
    {
        DataReturnRecord dataReturnRecord = this.dataReturnRecordService.getOne(dataReturnRecordId);
        // x,y轴数据类型
        map.put("xDataType", dataReturnRecord.getXDataType());
        map.put("yDataType", dataReturnRecord.getYDataType());
        // 查询mongodb数据
        Query query = Query.query(Criteria.where("dataReturnRecordId").is(dataReturnRecordId));
        query.with(Sort.by(Sort.Direction.ASC, "xData"));
        List<DetectMdbData> detectMdbDataList = mongoTemplate.find(query, DetectMdbData.class);
        List<BigDecimal> xDataList = new ArrayList<>();
        Map<String, Map<String, List<BigDecimal>>> detectMdbDataMap = new LinkedHashMap<>();
        if (Util.blank.isNotBlank(detectMdbDataList))
        {
            // 按照曲线编号分类多条线
            Map<String, List<DetectMdbData>> listMap = detectMdbDataList.stream().collect(Collectors.groupingBy(DetectMdbData::getTestNo));
            Set<BigDecimal> xDataAllSet = new HashSet<>();
            Map<String, Map<BigDecimal, BigDecimal>> yDataAllMap = new HashMap<>();
            for (String testNo : listMap.keySet())
            {
                List<DetectMdbData> mdbDataList = listMap.get(testNo);
                Map<BigDecimal, BigDecimal> yDataMap = new HashMap<>();
                for (DetectMdbData detectMdbData : mdbDataList)
                {
                    BigDecimal xData = detectMdbData.getXData().stripTrailingZeros();
                    xDataAllSet.add(xData);
                    yDataMap.put(xData, detectMdbData.getYData().stripTrailingZeros());
                }
                yDataAllMap.put(testNo, yDataMap);
            }
            // x轴坐标汇总
            xDataList = xDataAllSet.stream().distinct().sorted(BigDecimal::compareTo).collect(Collectors.toList());
            // y轴坐标处理
            for (String testNo : listMap.keySet())
            {
                Map<BigDecimal, BigDecimal> yDataMap = yDataAllMap.get(testNo);
                Map<String, List<BigDecimal>> detectMdbDataTestNoMap = new HashMap<>();
                List<BigDecimal> yDataList = new ArrayList<>();
                for (BigDecimal xData : xDataList)
                {
                    yDataList.add(yDataMap.getOrDefault(xData, null));
                }
                detectMdbDataTestNoMap.put("yData", yDataList);
                detectMdbDataMap.put(testNo, detectMdbDataTestNoMap);
            }
        }
        map.put("xData", xDataList);
        map.put("detectMdbData", detectMdbDataMap);
    }

    @Override
    public void readMdbData(Instrument instrument, DataReturnRecord dataReturnRecord, String filePath, String suffix, List<InstrumentPassword> instrumentPasswordList)
    {
        // 删除旧的实验数据
        Query query = Query.query(Criteria.where("dataReturnRecordId").is(dataReturnRecord.getId()));
        mongoTemplate.remove(query, DetectMdbData.class);
        // 实验数据
        List<DetectMdbData> detectMdbDataLit = new ArrayList<>();
        // 设备型号信息
        if (Util.blank.isBlank(instrument.getInstrumentType()))
        {
            log.error("实验设备未设置设备类型，数据无法导入");
            return;
        }
        InstrumentTypeEnum instrumentTypeEnum = InstrumentTypeEnum.getInstrumentType(instrument.getInstrumentType());
        if (Util.blank.isBlank(instrumentTypeEnum))
        {
            log.error("未适配实验设备，数据无法导入");
            return;
        }
        // 设置x，y轴数据类型
        dataReturnRecord.setXDataType(instrumentTypeEnum.getxDataType());
        dataReturnRecord.setYDataType(instrumentTypeEnum.getyDataType());
        // 数据库文件获取数据库连接
        Connection connection = null;
        if (suffix.equals(DetectConstant.TEST_DATABASE_TYPE_MDB) || suffix.equals(DetectConstant.TEST_DATABASE_TYPE_DAT))
        {
            if (Util.blank.isNotBlank(instrumentPasswordList))
            {
                for (InstrumentPassword instrumentPassword : instrumentPasswordList)
                {
                    connection = MdbUtils.getConnection(filePath, "", instrumentPassword.getPassword());
                    if (Util.blank.isNotBlank(connection))
                    {
                        break;
                    }
                }
            }
            else
            {
                connection = MdbUtils.getConnection(filePath, "", "");
            }
            if (Util.blank.isBlank(connection))
            {
                log.error("连接实验数据失败，数据无法导入");
                return;
            }
        }
        // 获取实验数据
        switch (instrumentTypeEnum)
        {
            // 广州广材
            case WD100KE:
                readWD100KE(filePath, detectMdbDataLit, dataReturnRecord);
                break;
            case WD50KE:
                readWD50KE(filePath, detectMdbDataLit, dataReturnRecord);
                break;
            case XLD500E:
                readXLD500E(filePath, detectMdbDataLit, dataReturnRecord);
                break;

            // 吉林金力
            case MGAW5000:
                readMGAW5000(connection, detectMdbDataLit, dataReturnRecord);
                break;

            // 美特斯
            case CBT1305:
                readCBT1305(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case CDT13052:
                readCDT13052(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case CMT4104:
                readCMT4104(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case CMT4304:
                readCMT4304(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case SHT4106:
                readSHT4106(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case SHT4106G:
                readSHT4106G(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case YAW4306:
                readYAW4306(connection, detectMdbDataLit, dataReturnRecord);
                break;

            // 上海华龙
            case WAW600S:
                readWAW600S(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case WDW300:
                readWDW300(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case WSC300:
                readWSC300(connection, detectMdbDataLit, dataReturnRecord);
                break;
            case YJW10000:
                readYJW10000(connection, detectMdbDataLit, dataReturnRecord);
                break;
            default:
                break;
        }
        if (Util.blank.isNotBlank(connection))
        {
            MdbUtils.closeA1l(connection, null, null, null);
        }
        if (Util.blank.isNotBlank(detectMdbDataLit))
        {
            mongoTemplate.insertAll(detectMdbDataLit);
        }
        this.dataReturnRecordService.saveOrUpdate(dataReturnRecord);
    }


    /* 广州广材 */
    /**
     * 广州广材WD-100KE
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param filePath txt文件路径
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readWD100KE(String filePath, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        // todo 未提供数据
        return;
    }
    /**
     * 广州广材WD-50KE
     * @author leiyunhong
     * @date 2023-05-30 14:49:14
     * @param filePath txt文件路径
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readWD50KE(String filePath, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        try
        {
            List<String> rowList = FileUtil.readLines(filePath, Charset.forName("GBK"));
            if (Util.blank.isNotBlank(rowList))
            {
                boolean flag = false;
                int index = 0;
                for (String row : rowList)
                {
                    if (flag)
                    {
                        // 跳过第一行表头
                        if (index > 0)
                        {
                            List<String> colList = StrUtil.split(row, StrUtil.TAB);
                            DetectMdbData detectMdbData = new DetectMdbData();
                            detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                            detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                            // 曲线编号
                            detectMdbData.setTestNo("0");
                            // X轴，对应时间s列
                            detectMdbData.setXData(Convert.toBigDecimal(colList.get(0)));
                            // Y轴，对应变形mm列。
                            detectMdbData.setYData(Convert.toBigDecimal(colList.get(2)));
                            detectMdbDataLit.add(detectMdbData);
                        }
                        index++;
                    }
                    if (row.contains("曲线采样值"))
                    {
                        flag = true;
                    }
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
    }
    /**
     * 广州广材XLD-500E
     * @author leiyunhong
     * @date 2023-05-30 14:49:14
     * @param filePath txt文件路径
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readXLD500E(String filePath, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        try
        {
            List<String> rowList = FileUtil.readLines(filePath, Charset.forName("GBK"));
            if (Util.blank.isNotBlank(rowList))
            {
                boolean flag = false;
                int index = 0;
                for (String row : rowList)
                {
                    if (flag)
                    {
                        // 跳过第一行表头
                        if (index > 0)
                        {
                            List<String> colList = StrUtil.split(row, StrUtil.TAB);
                            DetectMdbData detectMdbData = new DetectMdbData();
                            detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                            detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                            // 曲线编号
                            detectMdbData.setTestNo("0");
                            // X轴，对应时间s列
                            detectMdbData.setXData(Convert.toBigDecimal(colList.get(0)));
                            // Y轴，对应变形mm列。
                            detectMdbData.setYData(Convert.toBigDecimal(colList.get(2)));
                            detectMdbDataLit.add(detectMdbData);
                        }
                        index++;
                    }
                    if (row.contains("曲线采样值"))
                    {
                        flag = true;
                    }
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
    }



    /* 吉林金力 */
    /**
     * 吉林金力MGAW-5000
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readMGAW5000(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            // 查询实验编号
            resultSet = MdbUtils.getResultSet(connection, "SampleData");
            String testCode = null;
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    testCode = resultSet.getString("试样编号");
                }
                resultSet.close();
            }
            resultSet = MdbUtils.getResultSet(connection, "PointArray_" + testCode);
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo("0");
                    // X轴，对应Time列
                    detectMdbData.setXData(resultSet.getBigDecimal("Time"));
                    // Y轴，对应Load列。
                    detectMdbData.setYData(resultSet.getBigDecimal("Load"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }


    /* 美特斯 */
    /**
     * 美特斯CBT1305
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readCBT1305(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PlayTime列
                    detectMdbData.setXData(resultSet.getBigDecimal("PlayTime"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 美特斯CDT1305-2
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readCDT13052(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PlayTime列
                    detectMdbData.setXData(resultSet.getBigDecimal("PlayTime"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 美特斯CMT4104
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readCMT4104(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PositionValue列
                    detectMdbData.setXData(resultSet.getBigDecimal("PositionValue"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 美特斯CMT4304
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readCMT4304(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PositionValue列
                    detectMdbData.setXData(resultSet.getBigDecimal("PositionValue"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 美特斯SHT4106
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readSHT4106(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PlayTime列
                    detectMdbData.setXData(resultSet.getBigDecimal("PlayTime"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 美特斯SHT4106-G
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readSHT4106G(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PositionValue列
                    detectMdbData.setXData(resultSet.getBigDecimal("ExtendValue"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 美特斯YAW4306
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readYAW4306(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "OriginalData");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("TestNo"));
                    // X轴，对应PlayTime列
                    detectMdbData.setXData(resultSet.getBigDecimal("PlayTime"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("LoadValue"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }


    /* 上海华龙 */
    /**
     * 上海华龙WAW-600S
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readWAW600S(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        // todo 未提供数据
        return;
    }
    /**
     * 上海华龙WDW-300
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readWDW300(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "TestDAQ");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo(resultSet.getString("samid"));
                    // X轴，对应PositionValue列
                    detectMdbData.setXData(resultSet.getBigDecimal("st"));
                    // Y轴，对应LoadValue列。
                    detectMdbData.setYData(resultSet.getBigDecimal("ld"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 上海华龙WSC-300
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readWSC300(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            resultSet = MdbUtils.getResultSet(connection, "TestDAQ");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo("0");
                    // X轴，对应PositionValue列
                    detectMdbData.setXData(NumberUtil.div(resultSet.getBigDecimal("st"), 3600));
                    // Y轴，对应disp列。
                    detectMdbData.setYData(resultSet.getBigDecimal("disp"));
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }
    /**
     * 上海华龙YJW-10000
     * @author leiyunhong
     * @date 2023-05-30 14:16:34
     * @param connection 数据库连接
     * @param detectMdbDataLit 保存实验数据list
     * @param dataReturnRecord 实验记录
     */
    public void readYJW10000(Connection connection, List<DetectMdbData> detectMdbDataLit, DataReturnRecord dataReturnRecord)
    {
        ResultSet resultSet = null;
        try
        {
            // 面积需要根据表testinput的参数进行计算。
            // 如果支座形状=1，即是矩形，它的面积=钢板短边*钢板长边=340*440
            // 如果支座形状=2，即是圆形，它的面积=（钢板直径/2）的平方*π
            resultSet = MdbUtils.getResultSet(connection, "testinput");
            String area = null;
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    if (resultSet.getString("Title").contains("钢板面积"))
                    {
                        area = resultSet.getString("DefaultValue");
                    }
                }
                resultSet.close();
            }
            resultSet = MdbUtils.getResultSet(connection, "testdata1");
            if (Util.blank.isNotBlank(resultSet))
            {
                while (resultSet.next())
                {
                    DetectMdbData detectMdbData = new DetectMdbData();
                    detectMdbData.setInstrumentCode(dataReturnRecord.getInstrumentCode());
                    detectMdbData.setDataReturnRecordId(dataReturnRecord.getId());
                    // 曲线编号
                    detectMdbData.setTestNo("0");
                    // X轴，对应表testdata1的"ny1"列
                    detectMdbData.setXData(resultSet.getBigDecimal("ny1"));
                    // Y轴，对应表testdata1的"ld列*1000/面积。
                    BigDecimal yData = NumberUtil.div(NumberUtil.mul(resultSet.getBigDecimal("ld"), 1000), Convert.toBigDecimal(area));
                    detectMdbData.setYData(yData);
                    detectMdbDataLit.add(detectMdbData);
                }
            }
        }
        catch (Exception e)
        {
            log.error("查询实验数据失败，数据无法导入");
            e.printStackTrace();
        }
        finally
        {
            MdbUtils.closeA1l(connection, null, resultSet, null);
        }
    }

}
