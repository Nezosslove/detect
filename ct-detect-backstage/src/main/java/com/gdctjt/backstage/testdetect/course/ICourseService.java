package com.gdctjt.backstage.testdetect.course;

import com.gdctjt.core.service.IService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:14
 */
public interface ICourseService extends IService<Course>
{
    /**
     * 列表
     * @author houxiaohui
     * @date 2022/6/29 14:23
     * @param search	搜索词
     * @param pageable	分页信息
     * @return org.springframework.data.domain.Page<com.gdctjt.backstage.testdetect.course.Course>
     */
    Page<Course> listJson(String search, String recordChartConfigId, Pageable pageable);
}
