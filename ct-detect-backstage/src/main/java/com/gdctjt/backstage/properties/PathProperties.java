package com.gdctjt.backstage.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 文件路径配置类
 * @author yeguanhong
 * @date 2020-04-02 20:28:14
 */
@Data
@Component
@ConfigurationProperties(prefix = "path")
public class PathProperties {

    /**
     * 各种文件模版路径，通过dockerfile将src/main/resources/template下的文件放入容器的/data/template路径
     */
    private String templatePath = "/data/template";
//    private String templatePath = "D:\\Users\\1\\IdeaProjects\\ct-detect-cloud\\ct-detect-backstage\\src\\main\\resources\\template";

}
