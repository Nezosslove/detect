package com.gdctjt.report.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author houxiaohui
 * @date 2021/8/12 14:50
 */
@Data
@Component
@ConfigurationProperties(prefix = "path")
public class PathProperties
{

    /**
     * 润乾报表模版路径,通过dockerfile将src/main/webapp/WEB-INF/reportFiles下的文件放入容器的/data/report路径
     */
    private String reportPath = "D:/data1/report";

    /**
     * 临时文件目录，该目录下的所有文件被视为可以被清理
     */
    private String tmpPath = "D:/data1/upload/tmp";

    /**
     * 下载静态文件的访问路径
     */
    private String staticPath = "/static";
}
