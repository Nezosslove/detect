package com.gdctjt.backstage.testdetect.businesstable.tunnel.tunneltechnicalstatusimg;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.testdetect.businesstable.recordreviewtable.IRecordReviewTableService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.IRecordUserService;
import com.gdctjt.backstage.testdetect.businesstable.recorduser.RecordUserVO;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.IReviewUserService;
import com.gdctjt.backstage.testdetect.businesstable.reviewUser.ReviewUserVO;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import java.util.HashMap;
import java.util.Map;

/**
 * @author houxiaohui
 * @date 2022/6/20 10:07
 */
@Validated
@RestController
@RequestMapping("/businesstable/tunneltechnicalstatusimg")
@AllArgsConstructor
@Api(value = "业务-隧道技术状况试验检测记录表（附图）", tags = "业务-隧道技术状况试验检测记录表（附图）")
public class TunnelTechnicalStatusImgController extends BackController<TunnelTechnicalStatusImg>
{
    private final IRecordUserService recordService;
    private final IReviewUserService reviewService;
    private final IRecordReviewTableService recordReviewTableService;
    private final ITunnelTechnicalStatusImgService tunnelTechnicalStatusImgService;

    @GetMapping(value = "add")
    @ApiOperation(value = "新增")
    public RestResult add()
    {
        // 处理默认值信息
        TunnelTechnicalStatusImg tunnelTechnicalStatusImg = getDefaultValueEntity();
        Map<String, Object> extMap = new HashMap<>();
        RecordUserVO recordUserVO = recordService.getDefaultData();
        ReviewUserVO reviewUserVO = reviewService.getDefaultData();
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        return toAddEditExt(tunnelTechnicalStatusImg, extMap);
    }

    @PostMapping(value = "save")
    @ApiOperation(value = "保存")
    public RestResult save(@Validated @RequestBody TunnelTechnicalStatusImg tunnelTechnicalStatusImg)
    {
        revise(tunnelTechnicalStatusImg);
        //保存中间表数据
        recordReviewTableService.save(tunnelTechnicalStatusImg.getRecordReviewId(), tunnelTechnicalStatusImg.getId(), TunnelTechnicalStatusImg.class.getSimpleName());
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(tunnelTechnicalStatusImg.getId());
        RecordUserVO recordUserVO = recordService.getByBusKey(tunnelTechnicalStatusImg.getId());
        ReviewUserVO reviewUserVO = reviewService.getByBusKey(tunnelTechnicalStatusImg.getId());
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        return toAddEditExt(tunnelTechnicalStatusImg, extMap);
    }

    @GetMapping(value = "show")
    @ApiOperation(value = "查看")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult show(@NotBlank @RequestParam(value = "id") String id)
    {
        return edit(id);
    }

    @GetMapping(value = "edit")
    @ApiOperation(value = "编辑")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "id", required = true)})
    public RestResult edit(@NotBlank @RequestParam(value = "id") String id)
    {
        TunnelTechnicalStatusImg tunnelTechnicalStatusImg = tunnelTechnicalStatusImgService.getOne(id);
        // 获取修订信息
        Map<String, Object> extMap = getEditShowReviseMap(id);
        RecordUserVO recordUserVO = recordService.getByBusKey(id);
        ReviewUserVO reviewUserVO = reviewService.getByBusKey(id);
        extMap.put("recordUserVO", recordUserVO);
        extMap.put("reviewUserVO", reviewUserVO);
        return toAddEditExt(tunnelTechnicalStatusImg, extMap);
    }
}
