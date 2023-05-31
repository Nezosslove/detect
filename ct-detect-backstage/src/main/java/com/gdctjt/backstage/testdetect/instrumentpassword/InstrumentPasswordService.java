package com.gdctjt.backstage.testdetect.instrumentpassword;

import cn.hutool.core.bean.BeanUtil;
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
 * 设备密码 Service
 * @author leiyunhong
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class InstrumentPasswordService extends BaseService<InstrumentPassword> implements IInstrumentPasswordService
{
    private final InstrumentPasswordRepository instrumentPasswordRepository;
    private final IInstrumentService instrumentService;
    private final IDeptService deptService;

    @Override
    public List<InstrumentPassword> findByInstrumentCode(String instrumentId)
    {
        return this.instrumentPasswordRepository.findByInstrumentCodeAndDelFlagOrderBySortDesc(instrumentId, Constant.entity.YES);
    }

    @Override
    public Page<InstrumentVO> listJson(List<String> rangDeptIdOriginList, String code, String deptName, String instrumentType, Pageable pageable)
    {
        if (Util.blank.isBlank(rangDeptIdOriginList))
        {
            return new PageImpl<>(new ArrayList<>(0), pageable, 0);
        }
        // 设备密码管理存在的设备：编号-数量
        List<Object[]> instrumentPasswordList = this.instrumentPasswordRepository.findCodeNumberByDelFlag(Constant.entity.YES);
        if (Util.blank.isBlank(instrumentPasswordList))
        {
            return new PageImpl<>(new ArrayList<>(0), pageable, 0);
        }
        Map<String, Long> map = new HashMap<>();
        Set<String> set = new HashSet<>();
        for (Object[] objects : instrumentPasswordList)
        {
            if (objects.length > 1)
            {
                map.put(objects[0].toString(), (Long) objects[1]);
                set.add(objects[0].toString());
            }
        }
        StringBuilder condition = new StringBuilder();
        String codes = set.stream().map(o->"'" + o + "'").distinct().collect(Collectors.joining(","));
        condition.append("code in (").append(codes).append(") and ");
        // 有权查看部门
        String collect = rangDeptIdOriginList.stream().map(o->"'" + o + "'").collect(Collectors.joining(","));
        condition.append("deptId in (").append(collect).append(") and ");
        if (Util.blank.isNotBlank(code))
        {
            condition.append("code like '%").append(code).append("%' and ");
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
        if (Util.blank.isNotBlank(instrumentType))
        {
            condition.append("instrumentType like '%").append(instrumentType).append("%' and ");
        }
        Page<Instrument> instrumentPage = this.instrumentService.fuzzySearch(null, pageable, condition.toString(), null, null);
        if (Util.blank.isNotBlank(instrumentPage.getContent()))
        {
            List<String> deptIds = instrumentPage.getContent().stream().map(Instrument::getDeptId).filter(Util.blank::isNotBlank).collect(Collectors.toList());
            Map<String, String> deptIdAndNameMap = this.deptService.getDeptIdAndNameMap(deptIds);
            List<InstrumentVO> instrumentVOList = new ArrayList<>();
            for (Instrument instrument : instrumentPage.getContent())
            {
                InstrumentVO instrumentVO = new InstrumentVO();
                BeanUtil.copyProperties(instrument, instrumentVO);
                if (Util.blank.isNotBlank(instrument.getDeptId()) && deptIdAndNameMap.containsKey(instrument.getDeptId()))
                {
                    instrumentVO.setDeptName(deptIdAndNameMap.get(instrument.getDeptId()));
                }
                if (map.containsKey(instrument.getCode()))
                {
                    instrumentVO.setPasswordNumber(map.get(instrument.getCode()));
                }
                instrumentVOList.add(instrumentVO);
            }
            return new PageImpl<>(instrumentVOList, pageable, instrumentPage.getTotalElements());
        }
        return new PageImpl<>(new ArrayList<>(0), pageable, 0);
    }

    @Override
    public List<InstrumentPassword> saveAll(List<InstrumentPassword> instrumentPasswordList)
    {
        return this.instrumentPasswordRepository.saveAll(instrumentPasswordList);
    }

    @Override
    public List<InstrumentPassword> findByInstrumentCodeIn(List<String> instrumentCodeList)
    {
        return this.instrumentPasswordRepository.findByInstrumentCodeInAndDelFlagOrderBySort(instrumentCodeList, Constant.entity.YES);
    }
}
