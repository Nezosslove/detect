package com.gdctjt.backstage.testdetect.bridge.bridgeinfo;

import com.gdctjt.backstage.core.service.IBackService;
import com.gdctjt.backstage.testdetect.taskregister.ImportResultVo;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 桥梁基本信息iservice
 * @author yekuncai
 * @date 2023/3/1 15:05
 */
public interface IBridgeInfoService extends IBackService<BridgeInfo>
{

    /**
     * 列表
     * @author yekuncai
     * @date 2023/3/1 15:05
     */
    Page<BridgeInfo> listJson(String search, Pageable pageable);

    /**
      * 保存桥梁基本信息
      * @author: yekuncai
      * @date: 2023/3/1 10:47
      * @param taskRegisterId
      * @param bridgeInfoVO
      * @return:
      */
    void saveBridgeInfo(String taskRegisterId, BridgeInfoVO bridgeInfoVO);

    /**
      * 获取桥梁信息
      * @author: yekuncai
      * @date: 2023/3/7 14:57
      * @param taskRegisterId
      * @return:
      */
    BridgeInfoVO findByTaskRegisterId(String taskRegisterId);

    BridgeInfoVO findById(String id);

    /**
     * 导入桥梁基本信息
     * @author: yekuncai
     * @date: 2023/2/23 16:48
     * @param taskRegisterId
     * @param multipartFile
     * @return:
     */
    BridgeInfoVO importBridgeExcel(String taskRegisterId, MultipartFile multipartFile);

    /**
      * 导出桥梁基本信息
      * @author: yekuncai
      * @date: 2023/3/7 12:00
      * @param bridgeInfoId
      * @param exprotFileName
      * @return:
      */
    Workbook exportBridge(String bridgeInfoId, String exprotFileName);
}
