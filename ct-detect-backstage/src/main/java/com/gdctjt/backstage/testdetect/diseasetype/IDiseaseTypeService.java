package com.gdctjt.backstage.testdetect.diseasetype;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 病害类型接口
 * @author yeguanhong
 * @date 2022-09-09 10:55:36
 */
public interface IDiseaseTypeService extends IBackService<DiseaseType>
{
    /**
     * 获取病害类型树
     * @author yeguanhong
     * @date 2022-09-09 11:16:30
     * @param checkId 需要被勾选的节点id
     */
    List getTree(String checkId);

    /**
     * 导入
     * @author yeguanhong
     * @date 2022-09-09 11:16:46
     * @param file 导入的文件
     */
    ImportResultVO importFile(MultipartFile file);
}
