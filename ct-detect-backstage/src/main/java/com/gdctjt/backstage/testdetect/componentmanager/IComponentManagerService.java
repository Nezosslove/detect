package com.gdctjt.backstage.testdetect.componentmanager;

import com.gdctjt.backstage.core.service.IBackService;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * 构件管理接口
 * @author leiyunhong
 * @date 2022-09-07 09:17:58
 */
public interface IComponentManagerService extends IBackService<ComponentManager>
{
    /**
     * 获取构建管理树
     * @author leiyunhong
     * @date 2022-09-07 09:30:44
     * @param
     */
    List getTree(String checkId);

    /**
     * 导入
     * @author leiyunhong
     * @date 2022-09-07 10:32:57
     * @param files
     */
    ImportResultVo importFile(MultipartFile file);
}
