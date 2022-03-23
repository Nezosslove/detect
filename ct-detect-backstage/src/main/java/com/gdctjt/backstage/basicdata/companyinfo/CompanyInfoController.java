package com.gdctjt.backstage.basicdata.companyinfo;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author houxiaohui
 * @date 2022/3/23 10:11
 */
@Api(value = "公司基本信息",tags = "公司基本信息")
@RestController
@RequestMapping("/company/info")
@AllArgsConstructor
@Slf4j
public class CompanyInfoController extends BackController<CompanyInfo>
{
    private final ICompanyInfoService companyInfoService;

    @GetMapping("/edit")
    @ApiOperation(value = "编辑")
    public RestResult edit()
    {
        CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
        return toAddEdit(companyInfo);
    }

    @GetMapping("/show")
    @ApiOperation(value = "查看")
    public RestResult show()
    {
        CompanyInfo companyInfo = companyInfoService.getCompanyInfo();
        return toShow(companyInfo);
    }

    @PostMapping("/save")
    @ApiOperation(value = "保存")
    public RestResult save(@RequestBody @Validated CompanyInfo companyInfo)
    {
        companyInfoService.saveOrUpdate(companyInfo);
        return toOpSuccess();
    }
}
