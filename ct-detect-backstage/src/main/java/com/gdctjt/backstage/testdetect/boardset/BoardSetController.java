package com.gdctjt.backstage.testdetect.boardset;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdata.detectmdbdata.IDetectMdbDataService;
import com.gdctjt.backstage.testdetect.datareturnrecord.IDataReturnRecordService;
import com.gdctjt.backstage.testdetect.easycvr.channel.Channel;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.backstage.testdetect.videorecordermanager.IVideoRecorderManagerService;
import com.gdctjt.backstage.testdetect.videorecordermanager.channelmanager.ChannelManager;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.AllArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.util.*;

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
    private final ITaskRegisterService taskRegisterService;
    private final IProjectRegisterService projectRegisterService;
    private final IUserService userService;
    private final IInstrumentService instrumentService;
    private final IDataReturnRecordService dataReturnRecordService;
    private final IDetectMdbDataService detectMdbDataService;
    private final ILaboratoryManagerService laboratoryManagerService;
    private final IVideoRecorderManagerService videoRecorderManagerService;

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
    @ApiOperation(value = "天气数据")
    @ApiImplicitParams({})
    public RestResult weather(){
        String id = "101280101";
        WeatherDTO weatherDTO = boardSetService.getById(id);
        return toShow(weatherDTO);
    }

    /**
     * 母体信息总览
     * @param
     * @return
     */
    @RequestMapping(value = "maternal", method = RequestMethod.GET)
    @ApiOperation(value = "母体信息总览")
    @ApiImplicitParams({})
    public RestResult maternal(){
        Map<String,Integer> map = new HashMap<>();
        SimpleDateFormat format = new SimpleDateFormat("yyyy");
        Date date = new Date();
        String year = format.format(date);
        List<TaskRegister> taskRegisterList = this.taskRegisterService.findByYear(year);
        List<ProjectRegister> projectRegisterList = this.projectRegisterService.findByYear(year);
        List<User> userList = this.userService.findAll();
        List<Instrument> instrumentList = this.instrumentService.listByDelFlag(Constant.operate.YES);
        map.put("taskRegisterSize",taskRegisterList.size());
        map.put("projectRegisterSize",projectRegisterList.size());
        map.put("userSize",userList.size());
        map.put("instrumentSize",instrumentList.size());
        return toShow(map);
    }

    @GetMapping(value = "/getLaboratoryManager")
    @ApiOperation(value = "获取场所信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "type", value = "场所类型")
    })
    public RestResult getLaboratoryManager(String type)
    {
        List<String> rangDeptIdOriginList = getCurUserDeptAuthorityDeptId();
        List<LaboratoryManager> laboratoryManagerList = this.laboratoryManagerService.getLaboratoryManager(type, rangDeptIdOriginList);
        return toShow(laboratoryManagerList);
    }

    @GetMapping(value = "/getVideoRecorderManager")
    @ApiOperation(value = "获取录像机通道信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "laboratoryManagerId", value = "场所id")
    })
    public RestResult getVideoRecorderManager(String laboratoryManagerId)
    {
//        List<ChannelManager> channelManagerList = this.videoRecorderManagerService.getVideoRecorderManager(laboratoryManagerId);
        List<Channel> channelList = this.videoRecorderManagerService.getVideoRecorderManager2(laboratoryManagerId);
        return toShow(channelList);
    }

    @GetMapping(value = "/getDataReturnRecord")
    @ApiOperation(value = "实验任务统计")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "deptId", value = "实验室机构id")
    })
    public RestResult getDataReturnRecord(String deptId)
    {
        Map<String, Object> map = new HashMap<>();
        this.dataReturnRecordService.getDataReturnRecord(map, deptId);
        return toShow(map);
    }

    @GetMapping(value = "/getDetectMdbData")
    @ApiOperation(value = "实验数据展示")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "dataReturnRecordId", value = "实验任务id")
    })
    public RestResult getDetectMdbData(String dataReturnRecordId)
    {
        Map<String, Object> map = new HashMap<>();
        this.detectMdbDataService.getDetectMdbData(map, dataReturnRecordId);
        return toShow(map);
    }
}
