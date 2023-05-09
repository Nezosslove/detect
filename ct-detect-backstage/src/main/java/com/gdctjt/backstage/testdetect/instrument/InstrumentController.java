package com.gdctjt.backstage.testdetect.instrument;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.config.ExcelExportStylerColor;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dept.IDeptService;
import com.gdctjt.backstage.sys.bs.deptauthority.IDeptAuthorityService;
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
@RequestMapping("/testdetect/instrument")
@AllArgsConstructor
@Api(value = "仪器设备模块",tags = "仪器设备模块")
public class InstrumentController extends BackController<Instrument>
{
    private final IInstrumentService instrumentService;
    private final IDeptService deptService;
    private final IDeptAuthorityService deptAuthorityService;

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
        instrument.setDeptName(this.deptService.getNameById(instrument.getDeptId()));
        return toAddEdit(instrument);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        Instrument instrument = instrumentService.getOne(id);
        instrument.setDeptName(this.deptService.getNameById(instrument.getDeptId()));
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
        Map<String, Object> map = instrumentService.importFile(files, getDeptIds());
        if(Integer.valueOf(map.getOrDefault("code", "400").toString()) != 200)
        {
            return toOpFailure(map.getOrDefault("msg", "导入格式有误，请按【导出】的表格格式进行导入。").toString());
        }
        return toOp(map.get("data"));
    }

    @PostMapping("/export")
    @ApiOperation(value = "导出")
    public ResponseEntity<byte[]> export(String name, String code, String brandModel, String deptName, String sort, String direction) throws IOException
    {
        // 导出仪器设备数据
        Workbook workbook;
        String title = "仪器设备管理";
        ExportParams exportParams = new ExportParams(null, null, title);
        exportParams.setStyle(ExcelExportStylerColor.class);
        List<InstrumentExcelForm> list = instrumentService.exposeExcelForm(getDeptIds(),name,code,brandModel,deptName,sort,direction);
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
            @ApiImplicitParam(name = "name", value = "名称"),
            @ApiImplicitParam(name = "code", value = "编码"),
            @ApiImplicitParam(name = "brandModel", value = "品牌型号"),
            @ApiImplicitParam(name = "deptName", value = "所属机构")
    })
    public RestPageResult listJson(String name, String code, String brandModel, String deptName, GridPageInfo gridPageInfo)
    {
        Page<Instrument> page = instrumentService.listJson(getDeptIds(), name, code, brandModel, deptName, gridPageInfo.getSort(), gridPageInfo.getDirection(), buildPageRequest(gridPageInfo));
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

    @Ignore
    @GetMapping(value = "/getInstrumentList")
    @ApiOperation(value = "获取编号名称列表")
    public RestResult getInstrumentList()
    {
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = deptAuthorityService.findByParentDeptIdIn(this.getDeptIds());
        //形式：名称+编号
        List<String> list = instrumentService.getInstrumentList(rangDeptIdOriginList);
        return toOp(list);
    }

    @GetMapping(value = "/getTree")
    @ApiOperation(value = "获取树")
    @ApiImplicitParams({@ApiImplicitParam(name = "choiceDeptIds", value = "默认勾选的节点id，逗号拼接，可不传", paramType = "query")})
    public RestResult getTree(String choiceDeptIds)
    {
        return toList(deptAuthorityService.getDeptAuthorityTree(getDeptIds(), choiceDeptIds));
    }

    @GetMapping(value = "/statistics")
    @ApiOperation(value = "统计仪器设备数量")
    @ApiImplicitParams({@ApiImplicitParam(name = "deptId", value = "部门id", paramType = "query")})
    public RestResult statistics(String deptId)
    {

        List<Instrument> instrumentList = instrumentService.findByDeptld(deptId);
        return RestResult.ok(instrumentList.size());
    }
}
