package com.gdctjt.backstage.testdetect.instrumentpassword;

import cn.hutool.core.bean.BeanUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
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
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设备密码 控制层
 * @author leiyunhong
 */
@Validated
@RestController
@RequestMapping("/testdetect/instrumentpassword")
@AllArgsConstructor
@Api(value = "设备密码模块",tags = "设备密码模块")
public class InstrumentPasswordController extends BackController<InstrumentPassword>
{
    private final IInstrumentPasswordService instrumentPasswordService;
    private final IInstrumentService instrumentService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "code", value = "设备编码"),
            @ApiImplicitParam(name = "deptName", value = "所属机构")
    })
    public RestPageResult listJson(String code, String deptName, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        Page<InstrumentVO> page = instrumentPasswordService.listJson(rangDeptIdOriginList, code, deptName, buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @GetMapping(value = "/add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        // 设备编号下拉框
        List<DictionaryData> dictionaryDataList = this.instrumentService.codeListByDeptIdIn(rangDeptIdOriginList);
        map.put("codeList", dictionaryDataList);
        InstrumentVO instrumentVO = new InstrumentVO();
        InstrumentPassword instrumentPassword = new InstrumentPassword();
        instrumentVO.setInstrumentPasswordList(Collections.singletonList(instrumentPassword));
        return toAddEditExt(instrumentVO, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody InstrumentVO instrumentVO)
    {
        List<InstrumentPassword> instrumentPasswordList = instrumentVO.getInstrumentPasswordList();
        if (Util.blank.isNotBlank(instrumentPasswordList))
        {
            int index = 1;
            for (InstrumentPassword instrumentPassword : instrumentPasswordList)
            {
                instrumentPassword.setInstrumentCode(instrumentVO.getCode());
                instrumentPassword.setSort(index++);
            }
        }
        instrumentPasswordService.saveAll(instrumentPasswordList);
        return toOpSuccess();
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        Map<String, Object> map = new HashMap<>();
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        // 设备编号下拉框
        List<DictionaryData> dictionaryDataList = this.instrumentService.codeListByDeptIdIn(rangDeptIdOriginList);
        map.put("codeList", dictionaryDataList);
        Instrument instrument = instrumentService.getOne(id);
        InstrumentVO instrumentVO = new InstrumentVO();
        BeanUtil.copyProperties(instrument, instrumentVO);
        // 补充设备密码信息
        List<InstrumentPassword> instrumentPasswordList = this.instrumentPasswordService.findByInstrumentCode(instrument.getCode());
        instrumentVO.setInstrumentPasswordList(instrumentPasswordList);
        return toAddEditExt(instrumentVO, map);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        Instrument instrument = instrumentService.getOne(id);
        InstrumentVO instrumentVO = new InstrumentVO();
        BeanUtil.copyProperties(instrument, instrumentVO);
        // 补充设备密码信息
        List<InstrumentPassword> instrumentPasswordList = this.instrumentPasswordService.findByInstrumentCode(instrument.getCode());
        instrumentVO.setInstrumentPasswordList(instrumentPasswordList);
        return toShow(instrument);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除设备")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "仪器设备ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        List<Instrument> instrumentList = this.instrumentService.findByIdIn(ids);
        List<String> instrumentCodeList = instrumentList.stream().map(Instrument::getCode).filter(Util.blank::isNotBlank).distinct().collect(Collectors.toList());
        if (Util.blank.isNotBlank(instrumentCodeList))
        {
            List<InstrumentPassword> instrumentPasswordList = this.instrumentPasswordService.findByInstrumentCodeIn(instrumentCodeList);
            List<String> list = instrumentPasswordList.stream().map(InstrumentPassword::getId).collect(Collectors.toList());
            this.instrumentPasswordService.removeByIds(list);
        }
        return toOpSuccess();
    }

    @PostMapping(value = "/removePassword")
    @ApiOperation(value = "删除设备密码")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "设备密码id", required = true)})
    public RestResult removePassword(@NotBlank String id)
    {
        this.instrumentPasswordService.remove(id);
        return toOpSuccess();
    }
}
