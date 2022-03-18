package com.gdctjt.gateway.base;

import com.gdctjt.gateway.globalfallback.HystrixHandler;
import com.gdctjt.gateway.swaggerconfig.SwaggerResourceHandler;
import com.gdctjt.gateway.swaggerconfig.SwaggerSecurityHandler;
import com.gdctjt.gateway.swaggerconfig.SwaggerUiHandler;

import lombok.AllArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;


@AllArgsConstructor
@Configuration
public class RouterConfig {

	private final HystrixHandler hystrixHandler;
	private final SwaggerResourceHandler swaggerResourceHandler;
    private final SwaggerSecurityHandler swaggerSecurityHandler;
    private final SwaggerUiHandler swaggerUiHandler;

    @SuppressWarnings("rawtypes")
	@Bean
    public RouterFunction routerFunction(){
    	return RouterFunctions.route(RequestPredicates.path("/fallback")
                .and(RequestPredicates.accept(MediaType.APPLICATION_JSON)),hystrixHandler)
                .andRoute(RequestPredicates.GET("/swagger-resources")
                .and(RequestPredicates.accept(MediaType.ALL)),swaggerResourceHandler)
                .andRoute(RequestPredicates.GET("/swagger-resources/configuration/ui")
                .and(RequestPredicates.accept(MediaType.ALL)),swaggerUiHandler)
                .andRoute(RequestPredicates.GET("/swagger-resources/configuration/security")
                .and(RequestPredicates.accept(MediaType.ALL)),swaggerSecurityHandler);
    }

}

