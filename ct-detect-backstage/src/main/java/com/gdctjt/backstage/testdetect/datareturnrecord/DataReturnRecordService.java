package com.gdctjt.backstage.testdetect.datareturnrecord;

import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 试验数据回传记录 Service
 * @author leiyunhong
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class DataReturnRecordService extends BaseService<DataReturnRecord> implements IDataReturnRecordService
{
    private final DataReturnRecordRepository dataReturnRecordRepository;
    private final IDeptService deptService;
    private final IInstrumentService instrumentService;

    @Override
    public Page<DataReturnRecord> listJson(List<String> rangDeptIdOriginList, String instrumentCode, String deptName, String startDate, String endDate, Pageable pageable)
    {
        if (Util.blank.isBlank(rangDeptIdOriginList))
        {
            return new PageImpl<>(new ArrayList<>(0), pageable, 0);
        }
        StringBuffer condition = new StringBuffer();
        String collect = rangDeptIdOriginList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
        condition.append("deptId in (").append(collect).append(") and ");
        if (Util.blank.isNotBlank(instrumentCode))
        {
            condition.append("instrumentCode like '%").append(instrumentCode).append("%' and ");
        }
        if (Util.blank.isNotBlank(deptName))
        {
            List<String> deptIdList = deptService.findIdListByNameLike(deptName);
            if (Util.blank.isNotBlank(deptIdList))
            {
                String deptIdStr = deptIdList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
                condition.append("deptId in (").append(deptIdStr).append(") and ");
            }
            else
            {
                return new PageImpl<>(new ArrayList<>(0), pageable, 0);
            }
        }
        if (Util.blank.isNotBlank(startDate))
        {
            condition.append(" DateDiff(testDate,'"+startDate+"')>=0 and ");
        }
        if (Util.blank.isNotBlank(endDate))
        {
            condition.append(" DateDiff(testDate,'"+endDate+"')<=0 and ");
        }
        Page<DataReturnRecord> dataReturnRecordPage = this.fuzzySearch(null, pageable, condition.toString(), null, null);
        if (Util.blank.isNotBlank(dataReturnRecordPage.getContent()))
        {
            // 补充机构名称
            List<String> deptIdList = dataReturnRecordPage.getContent().stream().map(DataReturnRecord::getDeptId).filter(Util.blank::isNotBlank).distinct().collect(Collectors.toList());
            Map<String, String> deptNameMap = this.deptService.getDeptIdAndNameMap(deptIdList);
            // 根据设备编号，展示【仪器设备管理】的最新值
            List<String> instrumentCodeList = dataReturnRecordPage.getContent().stream().map(DataReturnRecord::getInstrumentCode).filter(Util.blank::isNotBlank).distinct().collect(Collectors.toList());
            Map<String, Instrument> instrumentMap = this.instrumentService.getCodeAndNameMap(instrumentCodeList);
            for (DataReturnRecord dataReturnRecord : dataReturnRecordPage.getContent())
            {
                if (Util.blank.isNotBlank(dataReturnRecord.getDeptId()) && deptNameMap.containsKey(dataReturnRecord.getDeptId()))
                {
                    dataReturnRecord.setDeptName(deptNameMap.get(dataReturnRecord.getDeptId()));
                }
                if (Util.blank.isNotBlank(dataReturnRecord.getInstrumentCode()) && instrumentMap.containsKey(dataReturnRecord.getInstrumentCode()))
                {
                    Instrument instrument = instrumentMap.get(dataReturnRecord.getInstrumentCode());
                    dataReturnRecord.setInstrumentName(instrument.getName());
                    dataReturnRecord.setBrandModel(instrument.getBrandModel());
                }
            }
        }
        return dataReturnRecordPage;
    }

    @Override
    public DataReturnRecord findByInstrumentCodeAndFileNameAndTestDate(String instrumentCode, String fileName, Date testDate)
    {
        return this.dataReturnRecordRepository.findByInstrumentCodeAndFileNameAndTestDateAndDelFlag(instrumentCode, fileName, testDate, Constant.entity.YES);
    }

    @Override
    public void getDataReturnRecord(Map<String, Object> map, String deptId)
    {
        // 重点监管试验任务数量：显示最近7天有数据的日期（不要求日期连续）
        Map<String, Integer> dataReturnRecordNum = new LinkedHashMap<>();
        List<String> testDateList = this.dataReturnRecordRepository.findTestDateByDeptIdAndDelFlagOrderByTestDateDesc(deptId, Constant.entity.YES);
        if (Util.blank.isNotBlank(testDateList))
        {
            // 查询结果：日期-实验数量
            List<Object[]> list = this.dataReturnRecordRepository.findNumByDeptIdAndTestDateInAndDelFlagOrderByTestDateDesc(deptId, testDateList, Constant.entity.YES);
            for (Object[] objects : list)
            {
                DateTime dateTime = DateUtil.parse(objects[0].toString(), DatePattern.NORM_DATE_PATTERN);
                dataReturnRecordNum.put(DateUtil.format(dateTime, "MM-dd"), Convert.toInt(objects[1]));
            }
        }
        map.put("dataReturnRecordNum", dataReturnRecordNum);
        // 重点监管试验任务：实验室的最新的50条数据
        List<DataReturnRecord> dataReturnRecordList = this.dataReturnRecordRepository.findByDeptIdAndDelFlagOrderByTestDateDesc(deptId, Constant.entity.YES);
        if (Util.blank.isNotBlank(dataReturnRecordList))
        {
            // 根据设备编号，展示【仪器设备管理】的最新值
            List<String> instrumentCodeList = dataReturnRecordList.stream().map(DataReturnRecord::getInstrumentCode).filter(Util.blank::isNotBlank).distinct().collect(Collectors.toList());
            Map<String, Instrument> instrumentMap = this.instrumentService.getCodeAndNameMap(instrumentCodeList);
            // 补充设备名称
            for (DataReturnRecord dataReturnRecord : dataReturnRecordList)
            {
                Instrument instrument = instrumentMap.get(dataReturnRecord.getInstrumentCode());
                dataReturnRecord.setInstrumentName(instrument.getName());
            }
        }
        else
        {
            dataReturnRecordList = new ArrayList<>();
        }
        map.put("dataReturnRecordList", dataReturnRecordList);
    }
}
