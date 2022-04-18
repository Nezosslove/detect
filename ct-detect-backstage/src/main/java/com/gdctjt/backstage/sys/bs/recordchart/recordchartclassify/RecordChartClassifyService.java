package com.gdctjt.backstage.sys.bs.recordchart.recordchartclassify;

import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.core.model.ZtreeEntity;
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
        List<RecordChartClassify> firstLevelList = recordChartClassifyRepository.findByLevel(1);
        List<RecordChartClassify> secondLevelList = recordChartClassifyRepository.findByLevel(2);
        firstLevelList = firstLevelList.stream().sorted(Comparator.comparing(RecordChartClassify::getCode)).collect(Collectors.toList());
        secondLevelList = secondLevelList.stream().sorted(Comparator.comparing(RecordChartClassify::getCode)).collect(Collectors.toList());
        Map<String, List<ZtreeEntity>> map = new HashMap<>();
        for(RecordChartClassify recordChartClassify : secondLevelList)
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
        for(RecordChartClassify recordChartClassify : firstLevelList)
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
}
