package com.gdctjt.backstage.testdetect.boardset;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.config.ExcelExportStylerColor;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.instrument.InstrumentExcelForm;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/28 16:00
 */
@Validated
@RestController
@RequestMapping("/testdetect/boardset")
@AllArgsConstructor
@Api(value = "看板设置模块",tags = "看板设置模块")
public class BoardSetController extends BackController<BoardSet>
{
    private final IBoardSetService boardSetService;
    private final IDeptService deptService;
    private final IDeptAuthorityService deptAuthorityService;

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        BoardSet boardSet = new BoardSet();
        return toAddEdit(boardSet);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody BoardSet boardSet)
    {
        boardSetService.saveOrUpdate(boardSet);
        return toOpSuccess();
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({})
    public RestResult edit()
    {
        BoardSet boardSet = boardSetService.findByDelFlag();
        return toAddEdit(boardSet);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({})
    public RestResult show()
    {
        BoardSet boardSet = boardSetService.findByDelFlag();
        return toShow(boardSet);
    }

    /**
     * 天气数据
     * @param
     * @return
     */
    @RequestMapping(value = "weather", method = RequestMethod.GET)
    public WeatherDTO loadApi(){
        String id = "101280101";
        return boardSetService.getById(id);
    }
}
