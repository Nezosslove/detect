package com.gdctjt.gateway.swaggerconfig;

import lombok.Data;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 刘靖
 * @date 2019-12-12 18:30
 */
@Data
@Configuration
@RefreshScope
@ConditionalOnExpression("!'${swagger.server}'.isEmpty()")
@ConfigurationProperties(prefix = "swagger")
public class SwaggerServers {
    /**
     * 引入了swagger模块的微服务
     */
    private List<String> server = new ArrayList<>();
}
