package com.gdctjt.backstage.testdetect.boardset;

import com.gdctjt.backstage.core.controller.BackController;
import com.gdctjt.backstage.core.util.mdbUtils;
import com.gdctjt.backstage.sys.bs.user.IUserService;
import com.gdctjt.backstage.sys.bs.user.User;
import com.gdctjt.backstage.testdetect.instrument.IInstrumentService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.mechanicalequipment.MechanicalVO;
import com.gdctjt.backstage.testdetect.projectregister.IProjectRegisterService;
import com.gdctjt.backstage.testdetect.projectregister.ProjectRegister;
import com.gdctjt.backstage.testdetect.taskregister.ITaskRegisterService;
import com.gdctjt.backstage.testdetect.taskregister.TaskRegister;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.RestResult;
import io.swagger.annotations.Api;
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

    /**
     * 力学设备文件
     * @param
     * @return
     */
    @RequestMapping(value = "mechanical", method = RequestMethod.GET)
    @ApiOperation(value = "力学设备文件")
    @ApiImplicitParams({})
    public RestResult mechanical()  throws Exception{
        String mdbPath = "C:\\Users\\Administrator\\Downloads\\元下田力学试验设备及其数据文件20230301\\2\\YP202207819(28).mdb";
        List<Map<String, Object>> list = mdbUtils.resolverMdb(mdbPath, "", "");
        return toShow(list);
    }
}
