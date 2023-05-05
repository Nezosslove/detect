package com.gdctjt.backstage.testdetect.detectjudgebasis;

import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.config.ExcelExportStylerColor;
import com.gdctjt.backstage.core.controller.BackController;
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
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 检测与判断依据的管理与应用（不使用，变更为数据字典，不做独立模块管理）
 * @author liuxuxin
 * @date 2023-02-16 15:15:06
 */
@Validated
@RestController
@RequestMapping("/detectjudgebasis")
@AllArgsConstructor
@Api(value = "检测与判断依据的管理与应用",tags = "检测与判断依据的管理与应用")
public class DetectJudgeBasisController extends BackController<DetectJudgeBasis>
{
    private final IDetectJudgeBasisService detectJudgeBasisService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({@ApiImplicitParam(name = "search", value = "模糊查询"),
            @ApiImplicitParam(name = "name", value = "高级搜索-名称"),
            @ApiImplicitParam(name = "documentNo", value = "高级搜索-文号")})
    public RestPageResult listJson(String search, String name, String documentNo, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        Page<DetectJudgeBasis> page = detectJudgeBasisService.listJson(search, name, documentNo, buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/listDetectJudgeBasis")
    @ApiOperation(value = "查询检测与判断依据列表")
    public RestResult listTaskRegister(String search)
    {
        return toList(detectJudgeBasisService.findByNameLikeOrDocumentNoLike(search));
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        return toAddEdit(new DetectJudgeBasis());
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@RequestBody DetectJudgeBasis detectJudgeBasis)
    {
        detectJudgeBasisService.saveOrUpdate(detectJudgeBasis);
        return toOpSuccess();
    }

    @PostMapping(value = "/validate/documentNo")
    @ApiOperation(value = "验证文号唯一性.")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "documentNo", value = "文号", required = true, paramType = "query"),
            @ApiImplicitParam(name = "id", value = "id", required = true, paramType = "query")
    })
    public RestResult<Boolean> validateDocumentNo(String documentNo, String id)
    {
        return RestResult.ok(detectJudgeBasisService.validateDocumentNo(documentNo, id));
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult show(@NotBlank String id)
    {
        return edit(id);
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "任务登记id", required = true, paramType = "query")})
    public RestResult edit(@NotBlank String id)
    {
        DetectJudgeBasis detectJudgeBasis = detectJudgeBasisService.findById(id);
        return toAddEdit(detectJudgeBasis);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "任务登记ids", required = true, paramType = "query")})
    public RestResult remove(@NotBlank String ids)
    {
        detectJudgeBasisService.removeByIds(ids);
        return toOpSuccess();
    }

    @PostMapping(value = "/import")
    @ApiOperation(value = "导入")
    public RestResult importFile(MultipartFile[] files)
    {
        ImportResultVo importResultVo = detectJudgeBasisService.importFile(files);
        if(Util.blank.isBlank(importResultVo))
        {
            return toOpFailure("模板错误");
        }
        return toOp(importResultVo);
    }

    @PostMapping("/export")
    @ApiOperation(value = "导出")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "search", value = "模糊搜索值", required = true, paramType = "query"),
            @ApiImplicitParam(name = "name", value = "名称", required = true, paramType = "query"),
            @ApiImplicitParam(name = "documentNo", value = "文号", required = true, paramType = "query"),
            @ApiImplicitParam(name = "sort", value = "排序字段", required = true, paramType = "query"),
            @ApiImplicitParam(name = "direction", value = "方向 倒序DESC 正序ASC", required = true, paramType = "query")
    })
    public ResponseEntity<byte[]> export(String search, String name, String documentNo, String sort, String direction) throws IOException
    {
        // 导出仪器设备数据
        Workbook workbook;
        String title = "检测与判定依据";
        ExportParams exportParams = new ExportParams(null, null, title);
        exportParams.setStyle(ExcelExportStylerColor.class);
        List<DetectJudgeBasisExcelForm> list = detectJudgeBasisService.getExcelForm(search, name, documentNo, sort, direction);
        workbook = ExcelExportUtil.exportExcel(exportParams, DetectJudgeBasisExcelForm.class, list);
        ByteArrayOutputStream os = new ByteArrayOutputStream();
        workbook.write(os);
        byte[] b = os.toByteArray();
        String fileName = URLEncoder.encode(title + DateUtil.format(LocalDateTime.now(), "yyyyMMdd-HHmmss") + ".xls", "UTF-8");
        HttpHeaders headers = new HttpHeaders();
        headers.add("filename", fileName);
        List<String> exposeHeaders = new ArrayList<>();
        exposeHeaders.add("filename");
        headers.setAccessControlExposeHeaders(exposeHeaders);
        HttpStatus httpStatus = HttpStatus.OK;
        return new ResponseEntity<>(b, headers, httpStatus);
    }
}
