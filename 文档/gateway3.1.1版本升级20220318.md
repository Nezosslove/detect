# gateway版本升级

## springboot和springcloud版本升级到最新版

模板系统gitLab地址

http://192.1.80.37:8989/template/ct-template-cloud

资料参考：

https://spring.io/projects/spring-cloud#learn

https://docs.spring.io/spring-cloud-openfeign/docs/3.1.1/reference/html/#configuration-properties

https://docs.spring.io/spring-cloud-gateway/docs/current/reference/html/

springboot升级2.6.3问题参考

http://doc.jeecg.com/2653460

SpringCloud GateWay 在全局过滤器中注入OpenFeign网关后无法启动?

https://www.zhihu.com/question/474582720

关于springcloud的openFeign报错的问题

https://bearjun.com/java/565.html

Java spring cloud gateway GlobalFilter通过feign调用其他服务

https://www.cnblogs.com/zou-zou/p/15419772.html

**关键jar版本对比：**

| jar                            | 原版本        | 新版本   |
| ------------------------------ | ------------- | -------- |
| springboot                     | 2.2.6.RELEASE | 2.6.3    |
| springcloud                    | Hoxton.SR4    | 2021.0.1 |
| spring-cloud-starter-openfeign | 2.2.2.RELEASE | 3.3.1    |
| spring-cloud-starter-gateway   | 2.2.2.RELEASE | 3.1.1    |

- 注册中心：nacos，替代方案eureka、consul、zookeeper
- 配置中心: nacos ，替代方案spring cloud config、consul config
- 调用:feign，替代方案：resttempate
- 熔断：sentinel、，替代方案：Resilience4j
- 熔断监控：sentinel dashboard
- 负载均衡:spring cloud loadbalancer
- 网关：spring cloud gateway
- 链路：spring cloud sleuth+zipkin，替代方案：skywalking等

## 升级过程问题总结

### 1. pom文件说明

maven依赖引入（以OA gateway服务为例）：

springcloud、springboot版本、nacos版本更改：

备注：nacos版本需要2.2.1.RELEASE版本，模板系统版本较低，根据需求自行更改

```
<properties>
		<spring-boot.version>2.6.3</spring-boot.version>
		<spring-cloud.version>2021.0.1</spring-cloud.version>
		<spring-platform.version>Cairo-SR8</spring-platform.version>
		<spring-nacos.version>2.2.1.RELEASE</spring-nacos.version>
</properties>
<dependencyManagement>
	  <dependencies>
	  	 <!--nacos版本管理 -->
	  	<dependency>
            <groupId>com.alibaba.cloud</groupId>
            <artifactId>spring-cloud-alibaba-dependencies</artifactId>
            <version>${spring-nacos.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
	  <!--springBoot版本管理 -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-dependencies</artifactId>
			<version>${spring-boot.version}</version>
			<type>pom</type>
			<scope>import</scope>
		</dependency>
		<!--springCloud版本管理 -->
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-dependencies</artifactId>
			<version>${spring-cloud.version}</version>
			<type>pom</type>
			<scope>import</scope>
		</dependency>
		<!-- Spring IO Platform解决依赖版本的冲突问题-->
            <dependency>
                <groupId>io.spring.platform</groupId>
                <artifactId>platform-bom</artifactId>
                <version>${spring-platform.version}</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
	  </dependencies>
	</dependencyManagement>
```

添加如下依赖：

```
<!--解决bootstrap.yml配置文件加载问题-->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-bootstrap</artifactId>
</dependency>
<!--使用openfeign需要引入，负载均衡：新版本废弃ribbon-->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-openfeign</artifactId>
    <exclusions>
        <exclusion>
            <artifactId>spring-boot-starter-web</artifactId>
            <groupId>org.springframework.boot</groupId>
        </exclusion>
    </exclusions>
</dependency>	
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-loadbalancer</artifactId>
</dependency>
<!--openfeign相关依赖-->
<dependency>
    <groupId>io.github.openfeign.form</groupId>
    <artifactId>feign-form</artifactId>
    <version>3.8.0</version>
</dependency>
<dependency>
    <groupId>io.github.openfeign.form</groupId>
    <artifactId>feign-form-spring</artifactId>
</dependency>
<dependency>
    <groupId>io.github.openfeign</groupId>
    <artifactId>feign-httpclient</artifactId>
</dependency>
<dependency>
    <groupId>io.github.openfeign</groupId>
    <artifactId>feign-okhttp</artifactId>
</dependency>
<!--注册中心客户端 -->
<dependency>
    <groupId>com.alibaba.cloud</groupId>
    <artifactId>spring-cloud-starter-alibaba-nacos-discovery</artifactId>
	<exclusions>
		<!--此以来会覆盖sc loadbalancer 负载均衡 -->
        <exclusion>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-netflix-ribbon</artifactId>
        </exclusion>
        <exclusion>
            <groupId>com.google.guava</groupId>
            <artifactId>guava</artifactId>
        </exclusion>
        <exclusion>
            <groupId>com.alibaba</groupId>
            <artifactId>fastjson</artifactId>
        </exclusion>
        <exclusion>
            <groupId>org.apache.logging.log4j</groupId>
            <artifactId>log4j-to-slf4j</artifactId>
        </exclusion>
    </exclusions>
</dependency>
<!--配置中心客户端 -->
<dependency>
    <groupId>com.alibaba.cloud</groupId>
    <artifactId>spring-cloud-starter-alibaba-nacos-config</artifactId>
</dependency>
```

删除一下依赖：

gateway单独引入feign包下的feign接口和依赖

```
<dependency>
    <groupId>cn.com.chengtech</groupId>
    <artifactId>ct-oa-feign</artifactId>
    <version>${ct-feign.version}</version>
</dependency>
```

### 2.maven聚合工程pom文件说明

详情见附录：pom聚合工程gateway文件

1、需要将spring-cloud-starter-netflix-hystrix依赖包移动至core包的pom文件中

```
<!--断路器 -->
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-hystrix</artifactId>
</dependency>
```

2、需要将gateway服务中pom文件在引入core包时将spring-cloud-starter-netflix-hystrix移除

```
<exclusion>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-hystrix</artifactId>
</exclusion>
```

3、gateway服务需要单独引入需要升级的依赖版本

```
<properties>
		<spring-boot.version>2.6.3</spring-boot.version>
		<spring-cloud.version>2021.0.1</spring-cloud.version>
		<spring-platform.version>Cairo-SR8</spring-platform.version>
		<spring-nacos.version>2.2.1.RELEASE</spring-nacos.version>
	</properties>
	<dependencyManagement>
	  <dependencies>
  		<dependency>
            <groupId>com.alibaba.cloud</groupId>
            <artifactId>spring-cloud-alibaba-dependencies</artifactId>
            <version>${spring-nacos.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
	  <!--springBoot版本管理 -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-dependencies</artifactId>
			<version>${spring-boot.version}</version>
			<type>pom</type>
			<scope>import</scope>
		</dependency>
		<!--springCloud版本管理 -->
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-dependencies</artifactId>
			<version>${spring-cloud.version}</version>
			<type>pom</type>
			<scope>import</scope>
		</dependency>
		<!-- Spring IO Platform解决依赖版本的冲突问题-->
            <dependency>
                <groupId>io.spring.platform</groupId>
                <artifactId>platform-bom</artifactId>
                <version>${spring-platform.version}</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
	  </dependencies>
	</dependencyManagement>
```



###3. feign文件抽离

将feign核心包下的配置文件和相关feign接口文件抽离

以OA为例：

1. 将feign包一下三个文件复制一份到gateway单独引入配置，注意不要引入RequestAttributeHystrixConcurrencyStrategy.java文件

![image-20220310151738929](http://192.1.80.37:9100/markdownimage/file-2cb64f98779744eb8101215e5acf7c60.png)

2. 将gateway需要使用的feign接口抽离到gateway单独引入

   ![image-20220310152006605](http://192.1.80.37:9100/markdownimage/file-d80e7e111b174e22aad6be7063a25e6d.png)

   备注：将feign接口单独抽离到gateway后接口feign.hystrix.FallbackFactory<T> classpath路径发生变化：org.springframework.cloud.openfeign.FallbackFactory<T>

   ![image-20220310152352734](http://192.1.80.37:9100/markdownimage/file-b072c91fbcbb4cbeb1acaece3d47ee82.png)

3. 删除@RequestMapping注解，如下

   ![image-20220314155537825](http://192.1.80.37:9100/markdownimage/file-0d2aad24804441a2b82c9f8c09f1c5b2.png)

### 4.开启openFeign

在启动类修改需要扫描的包路径

![image-20220310153649207](http://192.1.80.37:9100/markdownimage/file-61dc3cb4b5684384a51762b1fa4435ea.png)

###5. 关于springcloud的openFeign报错的问题

错误分析1：

```
Caused by: org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'com.bearjun.gulimail.member.feign.CouponFeign': Unexpected exception during bean creation; nested exception is java.lang.IllegalStateException: No Feign Client for loadBalancing defined. Did you forget to include spring-cloud-starter-loadbalancer?
    at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.createBean(AbstractAutowireCapableBeanFactory.java:537) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.support.AbstractBeanFactory.lambda$doGetBean$0(AbstractBeanFactory.java:335) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.support.DefaultSingletonBeanRegistry.getSingleton(DefaultSingletonBeanRegistry.java:234) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.support.AbstractBeanFactory.doGetBean(AbstractBeanFactory.java:333) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.support.AbstractBeanFactory.getBean(AbstractBeanFactory.java:208) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.config.DependencyDescriptor.resolveCandidate(DependencyDescriptor.java:276) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.support.DefaultListableBeanFactory.doResolveDependency(DefaultListableBeanFactory.java:1380) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.support.DefaultListableBeanFactory.resolveDependency(DefaultListableBeanFactory.java:1300) ~[spring-beans-5.3.6.jar:5.3.6]
    at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.resolveFieldValue(AutowiredAnnotationBeanPostProcessor.java:657) ~[spring-beans-5.3.6.jar:5.3.6]
    ... 21 common frames omitted
Caused by: java.lang.IllegalStateException: No Feign Client for loadBalancing defined. Did you forget to include spring-cloud-starter-loadbalancer?
```

**问题分析**

由于SpringCloud Feign在Hoxton.M2 RELEASED版本之后不再使用Ribbon而是使用spring-cloud-loadbalancer，所以不引入spring-cloud-loadbalancer会报错。
链接：https://blog.csdn.net/weixin_43556636/article/details/110653989

**解决方法**

加入spring-cloud-loadbalancer依赖 并且在nacos中排除ribbon依赖，不然loadbalancer无效

```
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-loadbalancer</artifactId>
</dependency>
```

**依赖冲突**

```
java.lang.AbstractMethodError: org.springframework.cloud.netflix.ribbon.RibbonLoadBalancerClient.choose(Ljava/lang/String;Lorg/springframework/cloud/client/loadbalancer/Request;)Lorg/springframework/cloud/client/ServiceInstance;
    at org.springframework.cloud.openfeign.loadbalancer.FeignBlockingLoadBalancerClient.execute(FeignBlockingLoadBalancerClient.java:88) ~[spring-cloud-openfeign-core-3.0.2.jar:3.0.2]
    at feign.SynchronousMethodHandler.executeAndDecode(SynchronousMethodHandler.java:119) ~[feign-core-10.10.1.jar:na]
    at feign.SynchronousMethodHandler.invoke(SynchronousMethodHandler.java:89) ~[feign-core-10.10.1.jar:na]
    at feign.ReflectiveFeign$FeignInvocationHandler.invoke(ReflectiveFeign.java:100) ~[feign-core-10.10.1.jar:na]
    at com.sun.proxy.$Proxy91.list(Unknown Source) ~[na:na]
    at com.bearjun.gulimail.member.controller.MemberController.list(MemberController.java:44) ~[classes/:na]
    at sun.reflect.NativeMethodAccessorImpl.invoke0(Native Method) ~[na:1.8.0_261]
    at sun.reflect.NativeMethodAccessorImpl.invoke(NativeMethodAccessorImpl.java:62) ~[na:1.8.0_261]
    at sun.reflect.DelegatingMethodAccessorImpl.invoke(DelegatingMethodAccessorImpl.java:43) ~[na:1.8.0_261]
    at java.lang.reflect.Method.invoke(Method.java:498) ~[na:1.8.0_261]
    at org.springframework.web.method.support.InvocableHandlerMethod.doInvoke(InvocableHandlerMethod.java:197) ~[spring-web-5.3.6.jar:5.3.6]
    at org.springframework.web.method.support.InvocableHandlerMethod.invokeForRequest(InvocableHandlerMethod.java:141) ~[spring-web-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.mvc.method.annotation.ServletInvocableHandlerMethod.invokeAndHandle(ServletInvocableHandlerMethod.java:106) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.invokeHandlerMethod(RequestMappingHandlerAdapter.java:894) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.handleInternal(RequestMappingHandlerAdapter.java:808) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.mvc.method.AbstractHandlerMethodAdapter.handle(AbstractHandlerMethodAdapter.java:87) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:1060) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:962) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1006) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:898) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at javax.servlet.http.HttpServlet.service(HttpServlet.java:626) ~[tomcat-embed-core-9.0.45.jar:4.0.FR]
    at org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:883) ~[spring-webmvc-5.3.6.jar:5.3.6]
    at javax.servlet.http.HttpServlet.service(HttpServlet.java:733) ~[tomcat-embed-core-9.0.45.jar:4.0.FR]
    at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:227) ~[tomcat-embed-core-9.0.45.jar:9.0.45]...........
```

nacos中 pring-cloud-starter-netflix-ribbon会与它冲突，造成loadbalanc包失效

**解决方法**

我们只需要再nacos的服务注册与发现的依赖中去掉ribbon

```
<dependency>
    <groupId>com.alibaba.cloud</groupId>
    <artifactId>spring-cloud-starter-alibaba-nacos-discovery</artifactId>
    <!-- 排除ribbon的依赖 -->
    <exclusions>
        <exclusion>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-netflix-ribbon</artifactId>
        </exclusion>
    </exclusions>
</dependency>
```

### 6. spring cloud gateway filter通过feign消费调用其它服务报错问题

**需求说明**：在gateway服务里面需要调用其他服务的接口

**问题分析**：1.在GlobalFilter过滤类中获取feign服务类时，用@Autowired注解获取会报错，这和servlet, filter的加载顺序有关，所以使用AutowiredBean类，原理是从spring上下文中获取feign的自定义Bean，然后在正常调用接口

2.在过滤类中正常调用feign服务接口时，会抛出一个java.lang.IllegalStateException: block()/blockFirst()/blockLast() are blocking, which is not supported in thread reactor-http-nio-2，意思是线程堵塞，使用CompletableFuture.supplyAsync异步调用解决

![img](https://img2020.cnblogs.com/blog/920235/202110/920235-20211018110254393-1633456573.png)

```
import java.util.Map;
import java.util.concurrent.CompletableFuture;

import org.springframework.stereotype.Component;

import cn.com.chengtech.core.constant.Constant;
import cn.com.chengtech.core.constant.RestCode;
import cn.com.chengtech.core.entity.AuthenticationEntity;
import cn.com.chengtech.core.entity.RestResult;
import cn.com.chengtech.gateway.feign.user.IUserFeign;
import cn.com.chengtech.gateway.util.BaseUtil;

/**
 * 自定义认证管理器
 * 
 * @author chenguang
 * @date 2018-06-27 09:08:14
 */
@Component
public class AuthenticationManager
{

	@SuppressWarnings("unchecked")
	public AuthenticationEntity authenticate(AuthenticationEntity authentication) throws Exception
	{
		if (authentication == null)
		{
			throw new Exception(RestCode.NOT_LOGIN.getMessage());
		}
		String token = (String) authentication.getPrincipal();
		// 问题1，用@Autowired注解获取会报错，使用spring上下文获取
		IUserFeign userFeign = BaseUtil.appContext.getBean(IUserFeign.class);
		// 问题2：线程堵塞，异步调用feign服务接口（使用CompletableFuture.supplyAsync异步调用解决）
		CompletableFuture<RestResult> rest = CompletableFuture.supplyAsync(() ->
		{
			return userFeign.user(token);
		});
		RestResult restResult = rest.get();
		if (restResult.getCode() == RestCode.INVALID_TOKEN.getCode())
		{
			throw new Exception(RestCode.INVALID_TOKEN.getMessage());
		}
		Object principal = ((Map<String, Object>) restResult.getData()).get(Constant.security.PRINCIPAL);
		AuthenticationEntity auth = new AuthenticationEntity(principal, "");
		auth.setAuthenticated(true);
		return auth;

	}

}

```

第二处修改（新框架使用redis请求的不需要操作此步骤）：

![image-20220310154458034](http://192.1.80.37:9100/markdownimage/file-82ccce1c2571465d88c97a096611e89f.png)

### 7. 升级springboot2.6.3问题汇总

参考：http://doc.jeecg.com/2653460#7__314

**循环依赖问题**

在 Spring Boot 2.6 版本中，循环引用默认情况下已经被禁止了。如果你的项目存在循环引用问题，那你在启动项目的时候就会报错。

```
解决方案：
application.yml中加入如下配置

main:
  allow-circular-references: true
```

**跨域问题**

![img](https://img.kancloud.cn/d8/41/d84133d74cc291e1ed5e9bd68f0a78d2_1923x225.png)

解决方案:
将原来WebMvcConfiguration类中corsFilter方法设置跨域的addAllowedOrigin改为addAllowedOriginPattern

```
	@Bean
	public CorsWebFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
		config.setAllowCredentials(true); // 允许cookies跨域
//		config.addAllowedOrigin("*");      // #允许向该服务器提交请求的URI，*表示全部允许，在SpringMVC中，如果设成*，会自动转成当前请求头中的Origin
		config.addAllowedOriginPattern("*");
		config.addAllowedHeader("*");      // #允许访问的头信息,*表示全部
		config.setMaxAge(18000L);          // 预检请求的缓存时间（秒），即在这个时间段里，对于相同的跨域请求不会再预检了
		config.addAllowedMethod("*");
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource(new PathPatternParser());
        source.registerCorsConfiguration("/**", config);

        return new CorsWebFilter(source);
    }
```

微服务配置问下如有配置：

allowedOrigins: "*"  需要注释掉该项，不然会报错；

添加该项即可：allowedOriginPattern: "*"

```
gateway:
      globalcors:
        corsConfigurations:
          '[/ **]':
            # allowedOrigins: "*" 
            allowedOriginPattern: "*"
            allowedMethods:
              - "*"
            allowed-headers:
              - "*"
            allow-credentials: true
```

### 8、修改文件HystrixHandler.java如下

```
package com.gdctjt.gateway.globalfallback;

import java.util.Map;
import java.util.Optional;

import org.springframework.cloud.gateway.route.Route;
import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.HandlerFunction;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.utils.Util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@AllArgsConstructor
public class HystrixHandler implements HandlerFunction<ServerResponse>
{

	private final ObjectMapper objectMapper;

	@SuppressWarnings("deprecation")
	@Override
	public Mono<ServerResponse> handle(ServerRequest serverRequest)
	{
		try
		{
			Optional<Object> originalUrls = serverRequest
					.attribute(ServerWebExchangeUtils.GATEWAY_ORIGINAL_REQUEST_URL_ATTR);
			Optional<Object> HYSTRIXAttribute = serverRequest
					.attribute(ServerWebExchangeUtils.CIRCUITBREAKER_EXECUTION_EXCEPTION_ATTR);
			Optional<Object> GATEWAY_ROUTE_ATTR = serverRequest.attribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
			Map<String, Object> attributes = serverRequest.attributes();
			log.error("***************************开始*************************");
			Route route = (Route) GATEWAY_ROUTE_ATTR.get();
			log.error("网关请求失败，服务降级处理GATEWAY_ROUTE_ATTR:{}", route.getId());
			log.error("网关请求失败，服务降级处理URL:{}", originalUrls);
			log.error("网关请求失败，服务降级处理HystrixHandlerException：{}", HYSTRIXAttribute);
			attributes.forEach((key, value) ->
			{
				log.error("网关请求失败，状态码：{}，原因：{}", key, value);
			});
			log.error("****************************结束************************");
			return ServerResponse.status(HttpStatus.SERVICE_UNAVAILABLE).contentType(MediaType.APPLICATION_JSON_UTF8)
					.body(BodyInserters.fromObject(
							objectMapper.writeValueAsString(new RestResult<Object>(500, route.getId() + "服务异常"))));
		}
		catch (JsonProcessingException e)
		{
			log.error(Util.exceptionUtil.stackTraceToString(e));
		}
		return null;
	}

	@Data
	@JsonInclude(value = JsonInclude.Include.NON_NULL)
	@AllArgsConstructor
	static class Result
	{
		private int code;
		private String msg;
	}
}

```

### 9.模板系统gateway升级部署问题

模板系统升级gateway升级导致docker镜像打包失败，由于skywalking打包依赖版本不对导致：

做如下更改:

1. 修改dockerfile

```
FROM server_ip:5000/common/openjdk8-tini:v1
ADD ct-template-gateway.jar ct-template-gateway.jar
COPY agent /usr/local/agent
RUN cp /usr/local/agent/optional-plugins/apm-spring-cloud-gateway-3.x-plugin-8.7.0.jar /usr/local/agent/plugins && cp /usr/local/agent/optional-plugins/apm-spring-webflux-5.x-plugin-8.5.0.jar /usr/local/agent/plugins
CMD java $JAVA_OPTS skywalking-expr -Dfile.encoding=UTF8 -Duser.timezone=GMT+8 -Djava.security.egd=file:/dev/./urandom -jar ct-template-gateway.jar

```

 	2. 添加apm-spring-cloud-gateway-3.x-plugin-8.7.0.jar到如下位置：

![image-20220318111529297](http://192.1.80.37:9100/markdownimage/file-6ece1b19e2964dc9ace72f80b5d6be4b.png)

##需要验证其它的问题：

解决metrics端点不显示jvm信息的问题

## bootstrap.yml 配置文件

```
server:
  port: 8001 #服务端口
spring:
  application:  
    name: ct-oa-gateway #指定服务名
  main:
    allow-bean-definition-overriding: true
    allow-circular-references: true
  cloud:
    nacos:
      discovery:
        server-addr: nacos-headless.nacos.svc.cluster.local:8848
      config:
        server-addr: nacos-headless.nacos.svc.cluster.local:8848
        file-extension: yml
        shared-configs: 
          - data-id: application-${spring.profiles.active}.${spring.cloud.nacos.config.file-extension}
  profiles:
    active: dev
  
```

##nacos配置文件

```
#服务
server:
  port: 8001 #服务端口
#spring配置  
spring: 
  application:  
    name: ct-oa-gateway #指定服务名
  redis:
    host: 192.1.80.36
    port: 31009
  cloud:
  	loadbalancer:
      retry:
        enabled: true # 内部已经默认开启这里列出来说明比较重要
    gateway:
      discovery:
        locator:
          # #表明gateway开启服务注册和发现的功能，并且spring cloud gateway自动根据服务发现为每一个服务创建了一个router，这个             #router将以服务名开头的请求路径转发到对应的服务
          enabled: true
      routes:
        # 后台管理系统
        - id: ct-oa-backstage
          uri: lb://ct-oa-backstage
          predicates:
            - Path=/backstage/**
          filters:
            - RewritePath=/backstage/(?<segment>.*), /$\{segment}
        # websocket 服务
        - id: ct-oa-websocketservice
          uri: lb://ct-oa-websocketservice
          predicates:
            - Path=/websocketservice/**
          filters:
            - RewritePath=/websocketservice/(?<segment>.*), /$\{segment}'
        - id: websocket_sockjs_route
          uri: lb://ct-oa-websocketservice
          predicates:
            - Path=/websocketservice/info/**
          filters:
            - RewritePath=/websocketservice/(?<segment>.*), /$\{segment}
        # Normwal Websocket route
        - id: websocket_route
          uri: lb:ws://ct-oa-websocketservice
          predicates:
            - Path=/websocketservice/**
          filters:
            - RewritePath=/websocketservice/(?<segment>.*), /$\{segment}
            # - StripPrefix=1
        # 文件关联服务
        - id: ct-oa-upload
          uri: lb://ct-oa-upload
          predicates:
            - Path=/upload/**
          filters:
            - RewritePath=/upload/(?<segment>.*), /$\{segment}
        # 权限认证服务                       
        - id: ct-oa-authority
          uri: lb://ct-oa-authority
          predicates:
            - Path=/authority/**
          filters:
            - RewritePath=/authority/(?<segment>.*), /$\{segment}
        # 工作流服务  
        - id: ct-oa-activiti
          uri: lb://ct-oa-activiti
          predicates:
            - Path=/activiti/**
          filters:
            - RewritePath=/activiti/(?<segment>.*), /$\{segment}
        
        # 定时任务服务
        - id: ct-oa-task
          uri: lb://ct-oa-task
          predicates:
            - Path=/task/**
          filters:
            - RewritePath=/task/(?<segment>.*), /$\{segment}
        
        # 电子签章服务
        - id: ct-e-signature
          uri: lb://ct-e-signature
          predicates:
            - Path=/signature/**
          filters:
            - RewritePath=/signature/(?<segment>.*), /$\{segment}
        # 资产管理服务
        - id: ct-oa-warehouse
          uri: lb://ct-oa-warehouse
          predicates:
            - Path=/warehouse/**
          filters:
            - RewritePath=/warehouse/(?<segment>.*), /$\{segment}
        # 安全模块子服务
        - id: ct-oa-safety
          uri: lb://ct-oa-safety
          predicates:
            - Path=/safety/**
          filters:
            - RewritePath=/safety/(?<segment>.*), /$\{segment}
        # 人资子服务
        - id: ct-oa-humanresource
          uri: lb://ct-oa-humanresource
          predicates:
            - Path=/humanresource/**
          filters:
            - RewritePath=/humanresource/(?<segment>.*), /$\{segment}
        # 食堂管理服务
        - id: ct-oa-canteen
          uri: lb://ct-oa-canteen
          predicates:
            - Path=/canteen/**
          filters:
            - RewritePath=/canteen/(?<segment>.*), /$\{segment}
        
        # 综合办公服务
        - id: ct-oa-comprehensiveoffice
          uri: lb://ct-oa-comprehensiveoffice
          predicates:
            - Path=/comprehensiveoffice/**
          filters:
            - RewritePath=/comprehensiveoffice/(?<segment>.*), /$\{segment}
        # 用车申请子服务
        - id: ct-oa-car
          uri: lb://ct-oa-car
          predicates:
            - Path=/car/**
          filters:
            - RewritePath=/car/(?<segment>.*), /$\{segment}
        
        - id: ct-oa-notice
          uri: lb://ct-oa-notice
          predicates:
            - Path=/noticees/**
          filters:
            - RewritePath=/notice/(?<segment>.*), /$\{segment}
        # 项目管理子服务
        - id: ct-oa-project
          uri: lb://ct-oa-project
          predicates:
            - Path=/project/**
          filters:
            - RewritePath=/project/(?<segment>.*), /$\{segment}
        # 报表子服务
        - id: ct-oa-report
          uri: lb://ct-oa-report
          predicates:
            - Path=/report/**
          filters:
            - RewritePath=/report/(?<segment>.*), /$\{segment}
        # Gps子服务
        - id: ct-oa-gps
          uri: lb://ct-oa-gps
          predicates:
            - Path=/gps/**
          filters:
            - RewritePath=/gps/(?<segment>.*), /$\{segment}
management:
  endpoints:
    web:
      exposure:
        include: '*'
  security:
    enabled: false
  endpoint:
    health:
      show-details: always   
# feign的超时时间
feign:
  client:
    config:
      default:
        #连接超时时间
        connectTimeout: 10000
        #读取超时时间
        readTimeout: 10000
  # Feign Spring Cloud 断路器支持
  circuitbreaker:
    enabled: true
  # 替换掉JDK默认HttpURLConnection实现的 Http Client
  httpclient:
    enabled: false
    # 设置整个连接池最大连接数（该值默认为200）
    max-connections: 1000
    # 设置路由的默认最大连接（该值默认为50）
    max-connections-per-route: 200
  okhttp:
    enabled: true 
logging:
  level: 
    root: info
    com:
      alibaba:
        nacos:
          client:
            naming: error
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss.SSS} = ${spring.application.name} = %level = [%thread] = %logger{36} = %message%n"
swagger:
  server:
    - backstage
    - websocketservice
    - upload
    - authority
    - activiti
    - task
    - signature
    - warehouse
    - safety
    - humanresource
    - canteen
    - comprehensiveoffice
    - car
    - noticees
    - chengtechtm
```



## 附录：OA gateway服务pom文件

```
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<groupId>cn.com.chengtech</groupId>
	<artifactId>ct-oa-gateway</artifactId>
	<version>0.0.1.SNAPSHOT</version>
	<packaging>jar</packaging>
	<name>ct-oa-gateway</name>

	<properties>
		<maven.compiler.source>1.8</maven.compiler.source>
		<maven.compiler.target>1.8</maven.compiler.target>
		<spring-boot.version>2.6.3</spring-boot.version>
		<spring-cloud.version>2021.0.1</spring-cloud.version>
		<spring-platform.version>Cairo-SR8</spring-platform.version>
		<spring-nacos.version>2.2.1.RELEASE</spring-nacos.version>
		<swagger.version>2.9.2</swagger.version>
        <swagger-ui.version>1.9.6</swagger-ui.version>
		<project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
		<project.reporting.outputEncoding>UTF-8</project.reporting.outputEncoding>
		<java.version>1.8</java.version>
		<ct-core.version>1.0.12.RELEASE</ct-core.version>
		<ct-feign.version>1.0.7.RELEASE</ct-feign.version>
		<ct-redis.version>1.0.0</ct-redis.version>
	</properties>
	<dependencyManagement>
		<dependencies>
			<dependency>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-dependencies</artifactId>
				<version>${spring-boot.version}</version>
				<type>pom</type>
				<scope>import</scope>
			</dependency>
			<!--springCloud版本管理 -->
			<dependency>
				<groupId>org.springframework.cloud</groupId>
				<artifactId>spring-cloud-dependencies</artifactId>
				<version>${spring-cloud.version}</version>
				<type>pom</type>
				<scope>import</scope>
			</dependency>
			<dependency>
                <groupId>com.alibaba.cloud</groupId>
                <artifactId>spring-cloud-alibaba-dependencies</artifactId>
                <version>${spring-nacos.version}</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
			<!-- Spring IO Platform解决依赖版本的冲突问题 -->
			<dependency>
				<groupId>io.spring.platform</groupId>
				<artifactId>platform-bom</artifactId>
				<version>${spring-platform.version}</version>
				<type>pom</type>
				<scope>import</scope>
			</dependency>
		</dependencies>
	</dependencyManagement>
	
	<dependencies>
		<dependency>
			<groupId>cn.com.chengtech</groupId>
			<artifactId>ct-oa-core</artifactId>
			<version>${ct-core.version}</version>
			<exclusions>
				<exclusion>
					<groupId>org.springframework.boot</groupId>
					<artifactId>spring-boot-starter-web</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.apache.tomcat.embed</groupId>
					<artifactId>tomcat-embed-jasper</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.springframework.boot</groupId>
					<artifactId>spring-boot-starter-data-jpa</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.json</groupId>
					<artifactId>json</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>raqsoftReport</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>dm</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>itext2_rq</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.htmlparser</groupId>
					<artifactId>htmlparser</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-datalogic</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-anim</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-awt-util</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-bridge</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-codec</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-css</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-dom</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-ext</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-extension</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-gui-util</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-gvt</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-parser</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-script</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-svg-dom</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-svggen</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-swing</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-transcoder</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-util</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-batik-xml</artifactId>
				</exclusion>
				<!-- jdom -->
				<exclusion>
					<groupId>org.jdom</groupId>
					<artifactId>jdom</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.hsqldb</groupId>
					<artifactId>hsqldb</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-htmlparser</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.raqsoft</groupId>
					<artifactId>report-mail</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.baidu.unbiz</groupId>
					<artifactId>fluent-validator</artifactId>
				</exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-aop</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-bloomFilter</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-core</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-cron</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-crypto</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-extra</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-http</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-json</artifactId>
		        </exclusion>
			</exclusions>
		</dependency>
		<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-databind</artifactId>
		</dependency>
		<dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-bootstrap</artifactId>
        </dependency>
		<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-core</artifactId>
		</dependency>

		<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-annotations</artifactId>
		</dependency>
		<dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-starter-openfeign</artifactId>
            <exclusions>
                <exclusion>
                    <artifactId>spring-boot-starter-web</artifactId>
                    <groupId>org.springframework.boot</groupId>
                </exclusion>
            </exclusions>
        </dependency>
        <dependency>
			<groupId>io.github.openfeign.form</groupId>
			<artifactId>feign-form</artifactId>
			<version>3.8.0</version>
		</dependency>
		<dependency>
			<groupId>io.github.openfeign.form</groupId>
			<artifactId>feign-form-spring</artifactId>
		</dependency>
		<dependency>
			<groupId>io.github.openfeign</groupId>
			<artifactId>feign-httpclient</artifactId>
		</dependency>
		<dependency>
			<groupId>io.github.openfeign</groupId>
			<artifactId>feign-okhttp</artifactId>
		</dependency>
		<dependency>
            <groupId>org.springframework.cloud</groupId>
            <artifactId>spring-cloud-loadbalancer</artifactId>
        </dependency>
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-starter-gateway</artifactId>
			<exclusions>
				<exclusion>
					<groupId>org.apache.logging.log4j</groupId>
					<artifactId>log4j-to-slf4j</artifactId>
				</exclusion>
			</exclusions>
		</dependency>
		<!--注册中心客户端 -->
		<dependency>
			<groupId>com.alibaba.cloud</groupId>
			<artifactId>spring-cloud-starter-alibaba-nacos-discovery</artifactId>
			<exclusions>
				<exclusion>
		            <groupId>org.springframework.cloud</groupId>
		            <artifactId>spring-cloud-starter-netflix-ribbon</artifactId>
		        </exclusion>
                <exclusion>
                    <groupId>com.google.guava</groupId>
                    <artifactId>guava</artifactId>
                </exclusion>
                <exclusion>
                    <groupId>com.alibaba</groupId>
                    <artifactId>fastjson</artifactId>
                </exclusion>
				<exclusion>
					<groupId>org.apache.logging.log4j</groupId>
					<artifactId>log4j-to-slf4j</artifactId>
				</exclusion>
            </exclusions>
		</dependency>
		<!--配置中心客户端 -->
		<dependency>
			<groupId>com.alibaba.cloud</groupId>
			<artifactId>spring-cloud-starter-alibaba-nacos-config</artifactId>
		</dependency>
		<dependency>
			<groupId>cn.com.chengtech</groupId>
			<artifactId>ct-oa-redis</artifactId>
			<version>${ct-redis.version}</version>
			<exclusions>
				<exclusion>
					<groupId>org.springframework.boot</groupId>
					<artifactId>spring-boot-starter-data-jpa</artifactId>
				</exclusion>
			</exclusions>
		</dependency>

		<dependency>
			<groupId>net.sf.json-lib</groupId>
			<artifactId>json-lib</artifactId>
			<version>2.4</version>
			<classifier>jdk15</classifier>
		</dependency>
		
		<dependency>
			<groupId>io.springfox</groupId>
			<artifactId>springfox-swagger2</artifactId>
			<version>${swagger.version}</version>
		</dependency>
		<dependency>
			<groupId>io.springfox</groupId>
			<artifactId>springfox-swagger-ui</artifactId>
			<version>${swagger.version}</version>
		</dependency>
		<dependency>
			<groupId>com.github.xiaoymin</groupId>
			<artifactId>swagger-bootstrap-ui</artifactId>
			<version>${swagger-ui.version}</version>
		</dependency>
	</dependencies>
	<build>
		<plugins>
			<plugin>
				<groupId>org.springframework.boot</groupId>
				<artifactId>spring-boot-maven-plugin</artifactId>
				<configuration>
					<includeSystemScope>true</includeSystemScope>
					<mainClass>cn.com.chengtech.gateway.GatewayApplication</mainClass>
				</configuration>
				<executions>
					<execution>
						<goals>
							<goal>repackage</goal>
						</goals>
					</execution>
				</executions>
			</plugin>
		</plugins>
	</build>
</project>

```

## 附录：旧OA gateway nacos配置

```
#服务
server:
  port: 8001 #服务端口
  tomcat:
    max-threads: 1000
    min-spare-threads: 500
    max-connections: 2000
#spring配置  
spring: 
  application:  
    name: ct-oa-gateway #指定服务名
  redis:
    host: 192.1.80.36
    port: 31009
    database: 0
  cloud:
    gateway:
      httpclient:
        pool:
          max-idle-time: 10000
      discovery:
        locator:
          enabled: true
      routes:
        # 后台管理系统
        - id: ct-oa-backstage
          uri: lb://ct-oa-backstage
          predicates:
            - Path=/backstage/**
          filters:
            - RewritePath=/backstage/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # websocket 服务
        - id: ct-oa-websocketservice
          uri: lb://ct-oa-websocketservice
          predicates:
            - Path=/websocketservice/**
          filters:
            - RewritePath=/websocketservice/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        - id: websocket_sockjs_route
          uri: lb://ct-oa-websocketservice
          predicates:
            - Path=/websocketservice/info/**
          filters:
            - RewritePath=/websocketservice/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # Normwal Websocket route
        - id: websocket_route
          uri: lb:ws://ct-oa-websocketservice
          predicates:
            - Path=/websocketservice/**
          filters:
            - RewritePath=/websocketservice/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
            # - StripPrefix=1
        # 文件关联服务
        - id: ct-oa-upload
          uri: lb://ct-oa-upload
          predicates:
            - Path=/upload/**
          filters:
            - RewritePath=/upload/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'  
        # 权限认证服务                       
        - id: ct-oa-authority
          uri: lb://ct-oa-authority
          predicates:
            - Path=/authority/**
          filters:
            - RewritePath=/authority/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # 工作流服务  
        - id: ct-oa-activiti
          uri: lb://ct-oa-activiti
          predicates:
            - Path=/activiti/**
          filters:
            - RewritePath=/activiti/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'    
        
        # 定时任务服务
        - id: ct-oa-task
          uri: lb://ct-oa-task
          predicates:
            - Path=/task/**
          filters:
            - RewritePath=/task/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'  
        
        # 电子签章服务
        - id: ct-e-signature
          uri: lb://ct-e-signature
          predicates:
            - Path=/signature/**
          filters:
            - RewritePath=/signature/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # 资产管理服务
        - id: ct-oa-warehouse
          uri: lb://ct-oa-warehouse
          predicates:
            - Path=/warehouse/**
          filters:
            - RewritePath=/warehouse/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'   
        # 安全模块子服务
        - id: ct-oa-safety
          uri: lb://ct-oa-safety
          predicates:
            - Path=/safety/**
          filters:
            - RewritePath=/safety/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback' 

        # 质量管理模块子服务（代码在安全系统模块）
        - id: ct-oa-quality
          uri: lb://ct-oa-safety
          predicates:
            - Path=/quality/**
          filters:
            - RewritePath=/quality/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback' 

        # 人资子服务
        - id: ct-oa-humanresource
          uri: lb://ct-oa-humanresource
          predicates:
            - Path=/humanresource/**
          filters:
            - RewritePath=/humanresource/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # 食堂管理服务
        - id: ct-oa-canteen
          uri: lb://ct-oa-canteen
          predicates:
            - Path=/canteen/**
          filters:
            - RewritePath=/canteen/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback' 
        
        # 综合办公服务
        - id: ct-oa-comprehensiveoffice
          uri: lb://ct-oa-comprehensiveoffice
          predicates:
            - Path=/comprehensiveoffice/**
          filters:
            - RewritePath=/comprehensiveoffice/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # 用车申请子服务
        - id: ct-oa-car
          uri: lb://ct-oa-car
          predicates:
            - Path=/car/**
          filters:
            - RewritePath=/car/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        
        - id: ct-oa-notice
          uri: lb://ct-oa-notice
          predicates:
            - Path=/noticees/**
          filters:
            - RewritePath=/notice/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # 项目管理子服务
        - id: ct-oa-project
          uri: lb://ct-oa-project
          predicates:
            - Path=/project/**
          filters:
            - RewritePath=/project/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # 报表子服务
        - id: ct-oa-report
          uri: lb://ct-oa-report
          predicates:
            - Path=/report/**
          filters:
            - RewritePath=/report/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # Gps子服务
        - id: ct-oa-gps
          uri: lb://ct-oa-gps
          predicates:
            - Path=/gps/**
          filters:
            - RewritePath=/gps/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
        # gpsreceiver子服务
        - id: ct-oa-gpsreceiver
          uri: lb://ct-oa-gpsreceiver
          predicates:
            - Path=/gpsreceiver/**
          filters:
            - RewritePath=/gpsreceiver/(?<segment>.*), /$\{segment}
            - name: Hystrix
              args:
                name: default
                fallbackUri: 'forward:/fallback'
# hystrix调用方法的超时时间，默认是1000毫秒
# Hystrix的超时时间=Ribbon的重试次数(包含首次) * (ribbon.ReadTimeout + ribbon.ConnectTimeout)
hystrix: #超时时间如果设置太大好像会有问题
  command: 
    # 全局默认配置
    default: 
      # 线程隔离相关
      execution: 
        timeout:
          # 是否给方法执行设置超时时间，默认为true。一般我们不要改。
          enabled: true
        isolation: 
          # 配置请求隔离的方式，这里是默认的线程池方式。还有一种信号量的方式semaphore，使用比较少。 
          strategy: THREAD
          thread: 
            # 调用方配置，被该调用方的所有方法的超时时间  
            # Ribbon的重试次数(包含首次) * (ribbon.ReadTimeout + ribbon.ConnectTimeout) 
            # 4 * （30000 + 30000）
            timeoutInMilliseconds: 80000  
            # 发生超时时是否中断方法的执行，默认值为true。不要改
            interruptOnTimeout: true
            # 是否在方法执行被取消时中断方法，默认值为false
            interruptOnCancel: false
      #  是否开启回退方法
      fallback:
        enabled: true
      circuitBreaker:
        # 是否启动熔断器，默认为true，false表示不要引入Hystrix。
        enabled: true   
        # 设置熔断器失败的个数，默认为20个
        requestVolumeThreshold: 100
        # 所以此配置的作用是指定熔断器打开后多长时间内允许一次请求尝试执行，官方默认配置为5秒。
        sleepWindowInMilliseconds: 5000   
        # 窗口时间内超过50%的请求失败后就会打开熔断器将后续请求快速失败掉,默认配置为50 
        errorThresholdPercentage: 50   
  threadpool:
    default:
      # 线程池核心线程数
      coreSize: 100
      # 最大排队长度
      maxQueueSize: 1500
      # 排队线程数量阈值，默认为5，达到时拒绝,如果maxQueueSize=-1的话，则该选项不起作用
      queueSizeRejectionThreshold: 1000
# Ribbon重试次数(包含首次)= 1 + ribbon.MaxAutoRetries  +  ribbon.MaxAutoRetriesNextServer  +  (ribbon.MaxAutoRetries * ribbon.MaxAutoRetriesNextServer)
ribbon:
  # Ribbon的饥饿加载
  eager-load:
    enabled: true
    # 配置客户端
    #clients: 
  # 连接超时时间，单位为毫秒
  ReadTimeout: 10000
  # 读取的超时时间，单位为毫秒
  ConnectTimeout: 10000
  # 同一台实例的最大自动重试次数，默认为1次，不包括首次
  MaxAutoRetries: 1
  #说明：要重试的下一个实例的最大数量，默认为1，不包括第一次被调用的实例
  MaxAutoRetriesNextServer: 1
  #说明：是否所有的操作都重试，默认为true
  OkToRetryOnAllOperations: true
  #说明：从注册中心刷新服务器列表信息的时间间隔，默认为2000毫秒，即2秒
  ServerListRefreshInterval: 2000
# 如果同时配置ribbon和feign的超时时间，以feign的为准
feign:
  client:
    config:
      default:
        #连接超时时间
        connectTimeout: 10000
        #读取超时时间
        readTimeout: 10000
  hystrix:
    enabled: true
  # 替换掉JDK默认HttpURLConnection实现的 Http Client
  httpclient:
    enabled: false
    # max-connections 设置整个连接池最大连接数（该值默认为200）
    max-connections: 1000
    # 设置路由的默认最大连接（该值默认为50）
    max-connections-per-route: 200
  okhttp:
    enabled: true 

nacos:
  server-addr: 127.0.0.1:8848
logging:
  level: 
    root: WARN
    com:
      alibaba:
        nacos:
          client:
            naming: error
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss.SSS} = ${spring.application.name} = %level = [%thread] = %logger{36} = %message%n"
swagger:
  server:
    - backstage
    - websocketservice
    - upload
    - authority
    - activiti
    - task
    - signature
    - warehouse
    - safety
    - humanresource
    - canteen
    - comprehensiveoffice
    - car
    - noticees
    - chengtechtm
```

## 附录：pom聚合工程gateway文件

```
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
	xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
	<modelVersion>4.0.0</modelVersion>
	<parent>
        <groupId>com.gdctjt</groupId>
		<artifactId>ct-tunnel-cloud</artifactId>
		<version>0.0.1-SNAPSHOT</version>
    </parent>
	<artifactId>ct-tunnel-gateway</artifactId>
	<version>0.0.1.SNAPSHOT</version>
	<packaging>jar</packaging>
	<name>ct-tunnel-gateway</name>
	<properties>
		<spring-boot.version>2.6.3</spring-boot.version>
		<spring-cloud.version>2021.0.1</spring-cloud.version>
		<spring-platform.version>Cairo-SR8</spring-platform.version>
		<spring-nacos.version>2.2.1.RELEASE</spring-nacos.version>
	</properties>
	<dependencyManagement>
	  <dependencies>
  		<dependency>
            <groupId>com.alibaba.cloud</groupId>
            <artifactId>spring-cloud-alibaba-dependencies</artifactId>
            <version>${spring-nacos.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
	  <!--springBoot版本管理 -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-dependencies</artifactId>
			<version>${spring-boot.version}</version>
			<type>pom</type>
			<scope>import</scope>
		</dependency>
		<!--springCloud版本管理 -->
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-dependencies</artifactId>
			<version>${spring-cloud.version}</version>
			<type>pom</type>
			<scope>import</scope>
		</dependency>
		<!-- Spring IO Platform解决依赖版本的冲突问题-->
            <dependency>
                <groupId>io.spring.platform</groupId>
                <artifactId>platform-bom</artifactId>
                <version>${spring-platform.version}</version>
                <type>pom</type>
                <scope>import</scope>
            </dependency>
	  </dependencies>
	</dependencyManagement>
	<dependencies>
		<dependency>
			<groupId>com.gdctjt</groupId>
			<artifactId>ct-tunnel-core</artifactId>
			<version>${ct-tunnel-core.version}</version>
			<exclusions>
				<exclusion>
					<groupId>org.springframework.boot</groupId>
					<artifactId>spring-boot-starter-web</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.apache.tomcat.embed</groupId>
					<artifactId>tomcat-embed-jasper</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.springframework.boot</groupId>
					<artifactId>spring-boot-starter-data-jpa</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.json</groupId>
					<artifactId>json</artifactId>
				</exclusion>
				<!-- jdom -->
				<exclusion>
					<groupId>org.jdom</groupId>
					<artifactId>jdom</artifactId>
				</exclusion>
				<exclusion>
					<groupId>org.hsqldb</groupId>
					<artifactId>hsqldb</artifactId>
				</exclusion>
				<exclusion>
					<groupId>com.baidu.unbiz</groupId>
					<artifactId>fluent-validator</artifactId>
				</exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-aop</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-bloomFilter</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-core</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-cron</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-crypto</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-extra</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-http</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>cn.hutool</groupId>
		            <artifactId>hutool-json</artifactId>
		        </exclusion>
				<exclusion>
		            <groupId>org.springframework.cloud</groupId>
					<artifactId>spring-cloud-starter-netflix-hystrix</artifactId>
		        </exclusion>
			</exclusions>
		</dependency>
		<!--Endpoints监控 -->
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-starter-actuator</artifactId>
		</dependency>
		<!-- 导入lombok 依赖 -->
		<dependency>
			<groupId>org.projectlombok</groupId>
			<artifactId>lombok</artifactId>
			<scope>compile</scope>
		</dependency>
		<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-databind</artifactId>
		</dependency>

		<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-core</artifactId>
		</dependency>

		<dependency>
			<groupId>com.fasterxml.jackson.core</groupId>
			<artifactId>jackson-annotations</artifactId>
		</dependency>
		<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-starter-gateway</artifactId>
			<exclusions>
				<exclusion>
					<groupId>org.apache.logging.log4j</groupId>
					<artifactId>log4j-to-slf4j</artifactId>
				</exclusion>
			</exclusions>
		</dependency>
		<dependency>
			<groupId>com.google.code.gson</groupId>
			<artifactId>gson</artifactId>
		</dependency>
		<!--解决bootstrap.yml配置文件加载问题-->
		<dependency>
		    <groupId>org.springframework.cloud</groupId>
		    <artifactId>spring-cloud-starter-bootstrap</artifactId>
		</dependency>
		<!--使用openfeign需要引入，负载均衡：新版本废弃ribbon-->
		<dependency>
		    <groupId>org.springframework.cloud</groupId>
		    <artifactId>spring-cloud-starter-openfeign</artifactId>
		    <exclusions>
		        <exclusion>
		            <artifactId>spring-boot-starter-web</artifactId>
		            <groupId>org.springframework.boot</groupId>
		        </exclusion>
		    </exclusions>
		</dependency>	
		<dependency>
		    <groupId>org.springframework.cloud</groupId>
		    <artifactId>spring-cloud-loadbalancer</artifactId>
		</dependency>
		<!--openfeign相关依赖-->
		<dependency>
		    <groupId>io.github.openfeign.form</groupId>
		    <artifactId>feign-form</artifactId>
		    <version>3.8.0</version>
		</dependency>
		<dependency>
		    <groupId>io.github.openfeign.form</groupId>
		    <artifactId>feign-form-spring</artifactId>
		</dependency>
		<dependency>
		    <groupId>io.github.openfeign</groupId>
		    <artifactId>feign-httpclient</artifactId>
		</dependency>
		<dependency>
		    <groupId>io.github.openfeign</groupId>
		    <artifactId>feign-okhttp</artifactId>
		</dependency>
		<!--注册中心客户端 -->
		<dependency>
			<groupId>com.alibaba.cloud</groupId>
			<artifactId>spring-cloud-starter-alibaba-nacos-discovery</artifactId>
			<exclusions>
				<!--此以来会覆盖sc loadbalancer 负载均衡 -->
		        <exclusion>
		            <groupId>org.springframework.cloud</groupId>
		            <artifactId>spring-cloud-starter-netflix-ribbon</artifactId>
		        </exclusion>
		        <exclusion>
		            <groupId>com.google.guava</groupId>
		            <artifactId>guava</artifactId>
		        </exclusion>
		        <exclusion>
		            <groupId>com.alibaba</groupId>
		            <artifactId>fastjson</artifactId>
		        </exclusion>
		        <exclusion>
		            <groupId>org.apache.logging.log4j</groupId>
		            <artifactId>log4j-to-slf4j</artifactId>
		        </exclusion>
		    </exclusions>
		</dependency>
		<!--配置中心客户端 -->
		<dependency>
			<groupId>com.alibaba.cloud</groupId>
			<artifactId>spring-cloud-starter-alibaba-nacos-config</artifactId>
		</dependency>
		<!-- 导入zipkin依赖 <dependency> <groupId>org.springframework.cloud</groupId> 
			<artifactId>spring-cloud-starter-zipkin</artifactId> </dependency> -->

		<dependency>
			<groupId>com.gdctjt</groupId>
			<artifactId>ct-tunnel-redis</artifactId>
			<version>${ct-tunnel-redis.version}</version>
			<exclusions>
				<exclusion>
					<groupId>org.springframework.boot</groupId>
					<artifactId>spring-boot-starter-data-jpa</artifactId>
				</exclusion>
			</exclusions>
		</dependency>

		<dependency>
			<groupId>net.sf.json-lib</groupId>
			<artifactId>json-lib</artifactId>
			<version>2.4</version>
			<classifier>jdk15</classifier>
		</dependency>
		
		<dependency>
			<groupId>io.springfox</groupId>
			<artifactId>springfox-swagger2</artifactId>
			<version>${swagger.version}</version>
		</dependency>
		<dependency>
			<groupId>io.springfox</groupId>
			<artifactId>springfox-swagger-ui</artifactId>
			<version>${swagger.version}</version>
		</dependency>
		<dependency>
			<groupId>com.github.xiaoymin</groupId>
			<artifactId>swagger-bootstrap-ui</artifactId>
			<version>${swagger-ui.version}</version>
		</dependency>
		<dependency>
			<groupId>org.springframework.boot</groupId>
			<artifactId>spring-boot-configuration-processor</artifactId>
			<optional>true</optional>
		</dependency>
	</dependencies>
	<build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

```

## 附录：模板系统gateway服务nacos配置

```
spring:
  cloud:
    loadbalancer:
      retry:
        enabled: true # 内部已经默认开启这里列出来说明比较重要
    gateway:
      globalcors:
        corsConfigurations:
          '[/**]':
            # allowedOrigins: "*"
            allowedOriginPattern: "*"
            allowedMethods:
              - "*"
            allowed-headers:
              - "*"
            allow-credentials: true
      locator:
        enabled: true
      routes:
        # 认证中心
        - id: ct-template-authority
          uri: lb://ct-template-authority
          predicates:
            - Path=/authority/**
          filters:
            - RewritePath=/authority/(?<segment>.*), /$\{segment}         
        #后台
        - id: ct-template-backstage
          uri: lb://ct-template-backstage
          predicates:
            - Path=/back/**
          filters:
            - RewritePath=/back/(?<segment>.*), /$\{segment}
        - id: ct-template-upload
          uri: lb://ct-template-upload
          predicates:
            - Path=/upload/**
          filters:
            - RewritePath=/upload/(?<segment>.*), /$\{segment}
        # websocket服务
        - id: ct-template-websocket
          uri: lb:ws://ct-template-websocket
          predicates:
            - Path=/websocket/**
          filters:
            - RewritePath=/websocket/(?<segment>.*), /$\{segment}
        # 报表服务
        - id: ct-template-report
          uri: lb://ct-template-report
          predicates:
            - Path=/report/**
          filters:
            - RewritePath=/report/(?<segment>.*), /$\{segment}
            - name: Retry
              args:
                retries: 3
                statuses: BAD_GATEWAY,BAD_REQUEST
        # 工作流服务                      
        - id: ct-template-activiti
          uri: lb://ct-template-activiti
          predicates:
            - Path=/activiti/**
          filters:
            - RewritePath=/activiti/(?<segment>.*), /$\{segment}
  redis:
    host: 127.0.0.1
    port: 6379
    password: root
# feign的超时时间
feign:
  client:
    config:
      default:
        #连接超时时间
        connectTimeout: 10000
        #读取超时时间
        readTimeout: 10000
  # Feign Spring Cloud 断路器支持
  circuitbreaker:
    enabled: true
  # 替换掉JDK默认HttpURLConnection实现的 Http Client
  httpclient:
    enabled: false
    # 设置整个连接池最大连接数（该值默认为200）
    max-connections: 1000
    # 设置路由的默认最大连接（该值默认为50）
    max-connections-per-route: 200
  okhttp:
    enabled: true
```

