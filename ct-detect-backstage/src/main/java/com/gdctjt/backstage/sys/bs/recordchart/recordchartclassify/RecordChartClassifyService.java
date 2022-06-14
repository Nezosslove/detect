package com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.model.ZtreeEntity;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 记录表分类接口
 * @author linjianhui
 * @date 2022/4/14 14:09
 */
@Service
@RequiredArgsConstructor
public class RecordChartClassifyService extends BackService<RecordChartClassify> implements IRecordChartClassifyService
{
    private final RecordChartClassifyRepository recordChartClassifyRepository;

    @Override
    public List<ZtreeEntity> getTree()
    {
        List<ZtreeEntity> ztree = new ArrayList<>();
        List<RecordChartClassify> firstGradeList = recordChartClassifyRepository.findByGrade(1L);
        List<RecordChartClassify> secondGradeList = recordChartClassifyRepository.findByGrade(2L);
        List<RecordChartClassify> tmpList = new ArrayList<>(firstGradeList);
        firstGradeList = tmpList.stream().filter(item -> Util.blank.isNotBlank(item.getCode())).sorted(Comparator.comparing(RecordChartClassify::getCode)).collect(Collectors.toList());
        firstGradeList.addAll(tmpList.stream().filter(item -> Util.blank.isBlank(item.getCode())).collect(Collectors.toList()));
        tmpList = new ArrayList<>(secondGradeList);
        secondGradeList = tmpList.stream().filter(item -> Util.blank.isNotBlank(item.getCode())).sorted(Comparator.comparing(RecordChartClassify::getCode)).collect(Collectors.toList());
        secondGradeList.addAll(tmpList.stream().filter(item -> Util.blank.isBlank(item.getCode())).collect(Collectors.toList()));
        Map<String, List<ZtreeEntity>> map = new HashMap<>();
        for(RecordChartClassify recordChartClassify : secondGradeList)
        {
            if(!map.containsKey(recordChartClassify.getParentId()))
            {
                List<ZtreeEntity> ztreeEntityList = new ArrayList<>();
                ztreeEntityList.add(recordChartClassify.toZtree());
                map.put(recordChartClassify.getParentId(), ztreeEntityList);
            }
            else
            {
                map.get(recordChartClassify.getParentId()).add(recordChartClassify.toZtree());
            }
        }
        for(RecordChartClassify recordChartClassify : firstGradeList)
        {
            ZtreeEntity ztreeEntity = recordChartClassify.toZtree();
            if(map.containsKey(recordChartClassify.getId()))
            {
                ztreeEntity.setChildren(map.get(recordChartClassify.getId()));
            }
            ztree.add(ztreeEntity);
        }
        return ztree;
    }

    @Override
    public List<RecordChartClassify> findAll()
    {
        return recordChartClassifyRepository.findAll();
    }
}
