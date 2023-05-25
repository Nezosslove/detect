package com.gdctjt.feign.config;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.http.HttpMessageConverters;
import org.springframework.cloud.openfeign.support.ResponseEntityDecoder;
import org.springframework.cloud.openfeign.support.SpringDecoder;
import org.springframework.cloud.openfeign.support.SpringEncoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import feign.codec.Decoder;
import feign.codec.Encoder;

/**
 * feign client 配置类
 *
 * @author chenguang
 * @date 2018-05-27 21:27:51
 */
@Configuration
public class FeignMultipartSupportConfig
{

	@Bean
	@Scope("prototype")
	public Encoder multipartFormEncoder()
	{
		return new FeignSpringFormEncoder();
	}

//	@Bean
//    @Scope("prototype")
//    public Feign.Builder feignBuilder() {
//        //改成Feign.Builder禁用Hystrix的支持
//        return Feign.builder();
//    }

	@SuppressWarnings("rawtypes")
	@Bean
	@Primary
	@Scope("prototype")
	public Encoder SpringEncoder()
	{
		HttpMessageConverter jsonConverter = new MappingJackson2HttpMessageConverter(new ObjectMapper());
		ObjectFactory<HttpMessageConverters> converter = () -> new HttpMessageConverters(jsonConverter);
		return new SpringEncoder(converter);
	}

	@Bean
	public Decoder feignDecoder()
	{
		return new ResponseEntityDecoder(new SpringDecoder(feignHttpMessageConverter()));
	}

	public ObjectFactory<HttpMessageConverters> feignHttpMessageConverter()
	{
		final HttpMessageConverters httpMessageConverters = new HttpMessageConverters(
				new GateWayMappingJackson2HttpMessageConverter());
		return new ObjectFactory<HttpMessageConverters>()
		{
			@Override
			public HttpMessageConverters getObject() throws BeansException
			{
				return httpMessageConverters;
			}
		};
	}

	public class GateWayMappingJackson2HttpMessageConverter extends MappingJackson2HttpMessageConverter
	{
		GateWayMappingJackson2HttpMessageConverter()
		{
			List<MediaType> mediaTypes = new ArrayList<>();
			mediaTypes.add(MediaType.valueOf(MediaType.TEXT_HTML_VALUE + ";charset=UTF-8"));
			setSupportedMediaTypes(mediaTypes);
		}
	}

	@Bean
	@ConditionalOnMissingBean
	public HttpMessageConverters messageConverters(ObjectProvider<HttpMessageConverter<?>> converters)
	{
		return new HttpMessageConverters(converters.orderedStream().collect(Collectors.toList()));
	}

	@Bean
	public feign.Logger.Level multipartLoggerLevel()
	{
		return feign.Logger.Level.FULL;
	}

	/**
	 * 配置feign请求头基础信息
	 * 
	 * @author chenguang
	 *         </p>
	 * @date 2018-12-04 14:36:35
	 *       </p>
	 * @return
	 * </p>
	 */
	@Bean
	public RequestInterceptor requestInterceptor()
	{
		return new RequestInterceptor()
		{
			@SuppressWarnings("static-access")
			@Override
			public void apply(RequestTemplate template)
			{
				HttpServletRequest request = Util.request.getRequest();
				if (Util.blank.isNotBlank(request))
				{
					template.header("token", request.getHeader("token"));
					template.header("userId", request.getHeader("userId"));
					template.header("userRole", request.getHeader("userRole"));
					template.header("userName", request.getHeader("userName"));
					template.header("originalName", request.getHeader("originalName"));
					if (Util.blank.isNotBlank(request.getHeader(Constant.authority.TOKEN_PREFIX)))
					{
						template.header(Constant.authority.TOKEN_PREFIX,
								request.getHeader(Constant.authority.TOKEN_PREFIX));
					}
					if (Util.blank.isNotBlank(request.getHeader("outerip")))
					{
						template.header("outerip",
								request.getHeader("outerip"));
					}
				}

				template.header(Constant.authority.FEIGN_FLAG, Constant.authority.FEIGN_FLAG);
			}
		};
	}
}
