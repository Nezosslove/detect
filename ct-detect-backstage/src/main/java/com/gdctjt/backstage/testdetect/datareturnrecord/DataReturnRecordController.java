package com.gdctjt.backstage.testdetect.datareturnrecord;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.convert.Convert;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.BaseUtils;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.easycvr.channel.IChannelService;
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

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 试验数据回传记录 控制层
 * @author leiyunhong
 */
@Validated
@RestController
@RequestMapping("/testdetect/datareturnrecord")
@AllArgsConstructor
@Api(value = "试验数据回传记录模块",tags = "试验数据回传记录模块")
public class DataReturnRecordController extends BackController<DataReturnRecord>
{
    private final IDataReturnRecordService dataReturnRecordService;
    private final IInstrumentService instrumentService;
    @Autowired
    private IChannelService channelService;

    @GetMapping(value = "/listJson")
    @ApiOperation(value = "列表")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "instrumentCode", value = "设备编号"),
            @ApiImplicitParam(name = "deptName", value = "所属机构"),
            @ApiImplicitParam(name = "startDate", value = "开始日期"),
            @ApiImplicitParam(name = "endDate", value = "结束日期")
    })
    public RestPageResult listJson(String instrumentCode, String deptName, String startDate, String endDate, GridPageInfo gridPageInfo)
    {
        if(Util.blank.isBlank(gridPageInfo.getSort()))
        {
            gridPageInfo.setSort("testDate");
            gridPageInfo.setDirection(Constant.sortDirection.DESC);
        }
        //获取用户可以查看的（下属）机构Id
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        Page<DataReturnRecord> page = dataReturnRecordService.listJson(rangDeptIdOriginList, instrumentCode, deptName, startDate, endDate, buildPageRequest(gridPageInfo));
        return toList(page);
    }

    @PostMapping(value = "/remove")
    @ApiOperation(value = "删除")
    @ApiImplicitParams({@ApiImplicitParam(name = "ids", value = "回传记录ids", required = true)})
    public RestResult remove(@RequestBody @NotNull List<String> ids)
    {
        dataReturnRecordService.removeByIds(ids);
        return toOpSuccess();
    }

    @GetMapping(value = "/playback")
    @ApiOperation(value = "监控回放")
    @ApiImplicitParams({@ApiImplicitParam(name = "id", value = "回传记录id", required = true)})
    public RestResult playback(@NotBlank @RequestParam(value = "id") String id)
    {
        Map<String, Object> map = new HashMap<>();
        Map<String, List<Object>> dictionaryMap = redisDictionaryUtil.getDictionaryMap(Collections.singletonList("DataReturnRecordPlayback"));
        // 默认往前倒3分钟
        Integer jetLag = -180;
        if (dictionaryMap.containsKey("DataReturnRecordPlayback"))
        {
            List<Object> list = dictionaryMap.get("DataReturnRecordPlayback");
            List<DictionaryData> dictionaryDataList = BeanUtil.copyToList(list, DictionaryData.class);
            List<DictionaryData> list1 = dictionaryDataList.stream().filter(d -> "jetLag".equals(d.getDisplayValue())).collect(Collectors.toList());
            if (Util.blank.isNotBlank(list1))
            {
                jetLag = Convert.toInt(list1.get(0).getDisplayName(), -180);
            }
        }
        DataReturnRecord dataReturnRecord = dataReturnRecordService.getOne(id);
        Date testDate = dataReturnRecord.getTestDate();
        DateTime startDate = DateUtil.offsetSecond(testDate, jetLag);
        map.put("startDate", DateUtil.formatDateTime(startDate));
        map.put("endDate", DateUtil.formatDateTime(DateUtil.endOfDay(testDate)));
        // 查询录像机设备树
//        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        Instrument instrument = this.instrumentService.findByCode(dataReturnRecord.getInstrumentCode());
//      List<VideoRecorderManager> channelTree = this.videoRecorderManagerService.getInstrumentChannelTree(rangDeptIdOriginList, instrument.getId(), true);
        List<Channel> resultList = null;
        if (BaseUtils.blank.isNotBlank(instrument))
		{
        	List<Channel> channelList = channelService.findByMonitorObjectIdContainingOrderByNameAsc(instrument.getId());
        	if (BaseUtils.blank.isNotBlank(channelList))
			{
        		resultList = new ArrayList<>(channelList.size());
        		List<Channel> onlineList = channelList.stream().filter(o->Constant.entity.YES.equals(o.getOnline())).collect(Collectors.toList());
        		if (BaseUtils.blank.isNotBlank(onlineList))
    			{        			
        			channelList.removeAll(onlineList);
    			}
        		resultList.addAll(onlineList);
        		resultList.addAll(channelList);
			}
		}
        map.put("videoRecorderManagerList", resultList);
        return toOpExt(dataReturnRecord, map);
    }
}
