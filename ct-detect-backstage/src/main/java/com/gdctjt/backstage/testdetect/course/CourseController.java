package com.gdctjt.backstage.testdetect.course;

import com.gdctjt.backstage.core.constant.DetectConstant;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.document.Document;
import com.gdctjt.backstage.testdetect.document.IDocumentService;
import com.gdctjt.backstage.testdetect.recordreview.IRecordReviewService;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:12
 */
@Validated
@RestController
@RequestMapping("/testdetect/course")
@AllArgsConstructor
@Api(value = "试验检测教程模块",tags = "试验检测教程模块")
public class CourseController extends BackController<Course>
{
    private final IRecordReviewService recordReviewService;
    private final ICourseService courseService;
    private final IDocumentService documentService;

    @GetMapping(value = "/getTree")
    @ApiOperation(value = "获取树")
    public RestResult getTree()
    {
        return toList(recordReviewService.getTree(getUserId(), Constant.operate.No));
    }

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
            @ApiImplicitParam(name = "recordChartConfigId", value = "记录表配置id")})
    @Ignore
    public RestPageResult listJson(String search, String recordChartConfigId, GridPageInfo gridPageInfo)
    {

        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        Page<Course> page = courseService.listJson(search, recordChartConfigId, buildPageRequest(gridPageInfo));
        Document document =  documentService.findByModular(DetectConstant.DOCUMENT_MODULAR_JCMRFM);
        for(Course course:page.getContent())
        {
            if(Util.blank.isBlank(course.getCoverSessionId()))
            {
                course.setCoverSessionId(document.getSessionId());
            }
        }
        return toList(page);
    }
    
    
    @GetMapping(value = "/listPage")
    @ApiOperation(value = "模块列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
            @ApiImplicitParam(name = "recordChartConfigId", value = "记录表配置id")})
    @Ignore
    public RestPageResult listPage(String search, String recordChartConfigId, GridPageInfo gridPageInfo)
    {

        return this.listJson(search, recordChartConfigId, gridPageInfo);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        Course course = new Course();
        Map<String, Object> extMap = new HashMap<>();
        extMap.put("tree", recordReviewService.getTree(getUserId(), Constant.operate.No));
        return toAddEditExt(course, extMap);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody Course course)
    {
        courseService.saveOrUpdate(course);
        return toOpSuccess();
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "课程id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        Course course = courseService.getOne(id);
        Map<String, Object> extMap = new HashMap<>();
        extMap.put("tree", recordReviewService.getTree(getUserId(), Constant.operate.No));
        return toAddEditExt(course, extMap);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "课程id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        Course course = courseService.getOne(id);
        Map<String, Object> extMap = new HashMap<>();
        extMap.put("tree", recordReviewService.getTree(getUserId(), Constant.operate.No));
        return toShowExt(course, extMap);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "课程ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        courseService.removeByIds(ids);
        return toOpSuccess();
    }

}
