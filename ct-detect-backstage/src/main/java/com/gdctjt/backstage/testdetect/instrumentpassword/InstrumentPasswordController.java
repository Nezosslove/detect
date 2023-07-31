package com.gdctjt.backstage.testdetect.instrumentpassword;

import cn.hutool.core.bean.BeanUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.dictionary.Dictionary;
import com.gdctjt.backstage.sys.bs.dictionary.IDictionaryService;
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
import java.util.*;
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
    private final IDictionaryService dictionaryService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "code", value = "设备编码"),
            @ApiImplicitParam(name = "deptName", value = "所属机构"),
            @ApiImplicitParam(name = "instrumentType", value = "型号字典")
    })
    public RestPageResult listJson(String code, String deptName, String instrumentType, GridPageInfo gridPageInfo)
    {
        Map<String, Object> map = new HashMap<>();
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("createDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        Page<InstrumentVO> page = instrumentPasswordService.listJson(rangDeptIdOriginList, code, deptName, instrumentType, buildPageRequest(gridPageInfo));
        // 型号字典
        List<Dictionary> instrumentTypeList = this.dictionaryService.findAllByValueOrderByDisplayNameAsc("instrumentType");
        map.put("instrumentTypeList", instrumentTypeList);
        return toListExt(page, map);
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
        // 型号字典
        List<Dictionary> instrumentTypeList = this.dictionaryService.findAllByValueOrderByDisplayNameAsc("instrumentType");
        map.put("instrumentTypeList", instrumentTypeList);
        InstrumentVO instrumentVO = new InstrumentVO();
        instrumentVO.setInstrumentPasswordList(new ArrayList<>());
        return toAddEditExt(instrumentVO, map);
    }

    @PostMapping(value = "/save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody InstrumentVO instrumentVO)
    {
        // 保存设备密码
        List<InstrumentPassword> instrumentPasswordList = instrumentVO.getInstrumentPasswordList();
        if (Util.blank.isNotBlank(instrumentPasswordList))
        {
            int index = 1;
            for (InstrumentPassword instrumentPassword : instrumentPasswordList)
            {
                instrumentPassword.setInstrumentCode(instrumentVO.getCode());
                instrumentPassword.setSort(index++);
            }
            instrumentPasswordService.saveAll(instrumentPasswordList);
        }
        // 删除设备密码
        if (Util.blank.isNotBlank(instrumentVO.getRemoveIds()))
        {
            this.instrumentPasswordService.removeByIds(instrumentVO.getRemoveIds());
        }
        // 设置型号字典
        Instrument instrument = this.instrumentService.findByCode(instrumentVO.getCode());
        instrument.setInstrumentType(instrumentVO.getInstrumentType());
        this.instrumentService.saveOrUpdate(instrument);
        return toOpSuccess();
    }

    @GetMapping(value = "/edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        Map<String, Object> map = new HashMap<>();
        Instrument instrument = instrumentService.getOne(id);
        InstrumentVO instrumentVO = new InstrumentVO();
        BeanUtil.copyProperties(instrument, instrumentVO);
        // 补充设备密码信息
        List<InstrumentPassword> instrumentPasswordList = this.instrumentPasswordService.findByInstrumentCode(instrument.getCode());
        instrumentVO.setInstrumentPasswordList(instrumentPasswordList);
        // 型号字典
        List<Dictionary> instrumentTypeList = this.dictionaryService.findAllByValueOrderByDisplayNameAsc("instrumentType");
        map.put("instrumentTypeList", instrumentTypeList);
        return toAddEditExt(instrumentVO, map);
    }

    @GetMapping(value = "/show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "仪器设备id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        Map<String, Object> map = new HashMap<>();
        Instrument instrument = instrumentService.getOne(id);
        InstrumentVO instrumentVO = new InstrumentVO();
        BeanUtil.copyProperties(instrument, instrumentVO);
        // 补充设备密码信息
        List<InstrumentPassword> instrumentPasswordList = this.instrumentPasswordService.findByInstrumentCode(instrument.getCode());
        instrumentVO.setInstrumentPasswordList(instrumentPasswordList);
        // 型号字典
        List<Dictionary> instrumentTypeList = this.dictionaryService.findAllByValueOrderByDisplayNameAsc("instrumentType");
        map.put("instrumentTypeList", instrumentTypeList);
        return toShowExt(instrumentVO, map);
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
        // 删除型号字典信息
        for (Instrument instrument : instrumentList)
        {
            instrument.setInstrumentType(null);
        }
        this.instrumentService.saveAll(instrumentList);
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
