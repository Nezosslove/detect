package com.gdctjt.core.swagger;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Predicate;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import lombok.Data;
import springfox.documentation.RequestHandler;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.ApiKey;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
@ConfigurationProperties(prefix = "swagger")
@Data
public class SwaggerConfig {

	// 定义分隔符,配置Swagger多包
    private static final String splitor = ";";

	private List<String> basePackage;

	private String title;

	private String description;

    private String version;

	private Boolean production;

	@SuppressWarnings("static-access")
	@Bean
    public Docket customDocket() {
		List<ApiKey> arrayList = new ArrayList<ApiKey>();
        arrayList.add(new ApiKey("认证令牌", Constant.authority.TOKEN_PREFIX, "header"));
        Docket docket = new Docket(DocumentationType.SWAGGER_2);
        String scanPackage = "";
        if(Util.blank.isNotBlank(basePackage))
        {
        	scanPackage = new String().join(splitor, basePackage);
        }
        docket.apiInfo(apiInfo()).enable(production).select().apis(basePackage(scanPackage)).paths(PathSelectors.any()).build().securitySchemes(arrayList);
        return docket;

    }

	 private ApiInfo apiInfo() {
		 Contact contact = new Contact("zilie", "http://47.112.141.201:10099/", "995158100@qq.com");
		 return new ApiInfoBuilder()
		 .title("系统接口")//标题
		 .description("API接口的描述")//文档接口的描述
		 .contact(contact)
		 .version("1.1.0")//版本号
		 .build();
      }

	 public static Predicate<RequestHandler> basePackage(final String basePackage) {
	        return input -> declaringClass(input).transform(handlerPackage(basePackage)).or(true);
	    }
	    private static Function<Class<?>, Boolean> handlerPackage(final String basePackage)     {
	        return input -> {
	            // 循环判断匹配
	            for (String strPackage : basePackage.split(splitor)) {
	                boolean isMatch = input.getPackage().getName().startsWith(strPackage);
	                if (isMatch) {
	                    return true;
	                }
	            }
	            return false;
	        };
	    }

	    @SuppressWarnings("deprecation")
		private static Optional<? extends Class<?>> declaringClass(RequestHandler input) {
	        return Optional.fromNullable(input.declaringClass());
	    }
}
