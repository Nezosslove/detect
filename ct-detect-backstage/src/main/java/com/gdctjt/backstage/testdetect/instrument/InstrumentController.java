package com.gdctjt.backstage.testdetect.instrument;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.config.ExcelExportStylerColor;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.annotation.Ignore;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;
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

/**
 * @author houxiaohui
 * @date 2022/6/28 16:00
 */
@Validated
@RestController
@RequestMapping("/testdetect/instrument")
@AllArgsConstructor
@Api(value = "仪器设备模块",tags = "仪器设备模块")
public class InstrumentController extends BackController<Instrument>
{
    private final IInstrumentService instrumentService;

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        Instrument instrument = new Instrument();
        return toAddEdit(instrument);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody Instrument instrument)
    {
        instrumentService.saveOrUpdate(instrument);
        return toOpSuccess();
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        Instrument instrument = instrumentService.getOne(id);
        return toAddEdit(instrument);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        Instrument instrument = instrumentService.getOne(id);
        return toShow(instrument);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "仪器设备ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        instrumentService.removeByIds(ids);
        return toOpSuccess();
    }

    @GetMapping(value = "/validate/code")
    @ApiOperation(value = "验证编号唯一性.")
    public RestResult<Boolean> validateEmployeeNumber(@RequestParam(value = "id", required = false) String id, @NotBlank @RequestParam(value = "code") String code)
    {
        return RestResult.ok(instrumentService.validateCode(id, code));
    }

    @PostMapping(value = "/import")
    @ApiOperation(value = "导入")
    public RestResult importFile(MultipartFile[] files)
    {
        ImportResultVo importResultVo = instrumentService.importFile(files);
        if(Util.blank.isBlank(importResultVo))
        {
            return toOpFailure("模板错误");
        }
        return toOp(importResultVo);
    }

    @PostMapping("/export")
    @ApiOperation(value = "导出")
    public ResponseEntity<byte[]> export(String search, String name, String code, String createBy, String sort, String direction) throws IOException
    {
        // 导出仪器设备数据
        Workbook workbook;
        String title = "仪器设备";
        ExportParams exportParams = new ExportParams(title, null, title);
        exportParams.setStyle(ExcelExportStylerColor.class);
        List<InstrumentExcelForm> list = instrumentService.exposeExcelForm(search, name, code, createBy, sort, direction);
        workbook = ExcelExportUtil.exportExcel(exportParams, InstrumentExcelForm.class, list);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        workbook.write(os);
        byte[] b = os.toByteArray();
        String fileName = URLEncoder.encode(title + DateUtil.format(DateUtil.date(), "yyyyMMdd-HHmmss") + ".xls", "UTF-8");
        HttpHeaders headers = new HttpHeaders();
        // 任务模版
        headers.add("filename", fileName);
        List<String> exposeHeaders = new ArrayList<>();
        exposeHeaders.add("filename");
        headers.setAccessControlExposeHeaders(exposeHeaders);
        HttpStatus httpStatus = HttpStatus.OK;
        return new ResponseEntity<>(b, headers, httpStatus);
    }

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "search", value = "模糊查询"),
            @ApiImplicitParam(name = "name", value = "名称"),
            @ApiImplicitParam(name = "code", value = "编码"),
            @ApiImplicitParam(name = "createBy", value = "创建人"),
    })
    public RestPageResult list(String search, String name, String code, String createBy, GridPageInfo gridPageInfo)
    {
        Page<Instrument> page = instrumentService.listJson(search, name, code, createBy, gridPageInfo.getSort(), gridPageInfo.getDirection(), buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/searchName")
    @ApiOperation(value = "模糊搜索名称")
    @ApiImplicitParams({@ApiImplicitParam(name = "name", value = "名称", paramType = "query")})
    public RestResult searchName(@RequestParam(value = "name", required = false) String name)
    {
        List<String> nameList = instrumentService.searchName(name);
        return toList(nameList);
    }

    @GetMapping(value = "/getInstrumentList")
    @ApiOperation(value = "获取编号名称列表")
    @Ignore
    public RestResult getInstrumentList()
    {
        //形式：名称+编号
        List<String> list = instrumentService.getInstrumentList();
        return toOp(list);
    }
}
