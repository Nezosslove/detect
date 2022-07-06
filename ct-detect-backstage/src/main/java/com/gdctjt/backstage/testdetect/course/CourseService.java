package com.gdctjt.backstage.testdetect.course;

import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:14
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CourseService extends BaseService<Course> implements ICourseService
{
    @Override
    public Page<Course> listJson(String search, String recordChartConfigId, Pageable pageable)
    {
        String condition = null;
        if(Util.blank.isNotBlank(recordChartConfigId))
        {
            condition = "recordChartConfigIds LIKE '%" + recordChartConfigId + "%' AND ";
        }
        return fuzzySearch(search, pageable, condition, null, null);
    }
}
