package com.gdctjt.authority.security.datasource;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.redis.util.RedisUtil;

/**
 * 权限元数据源(判断当前请求需要哪些权限)才可以访问
 * @author chenguang
 * @date 2019-10-21 08:50:05
 */
@Component("customMetadataSource")
public class CustomMetadataSource implements FilterInvocationSecurityMetadataSource {

	@Autowired
    private RedisUtil redisUtil;

	private List<String> permitAll_URI; // 无需登录即可访问的资源
	/**
	 * 判断哪些权限(角色)才能访问这个请求
	 * @author chenguang </p>
	 * @date 2019-07-10 17:30:45 </p>
	 * @param object
	 * @return
	 * @throws IllegalArgumentException </p>
	 */
	@Override
	public Collection<ConfigAttribute> getAttributes(Object object) throws IllegalArgumentException {
		 Collection<ConfigAttribute> co=new ArrayList<>();
		 HttpServletRequest request = ((FilterInvocation)object).getHttpRequest();
		 String url = request.getRequestURI();
		 if(permitAll_URI.contains(url))
		 {
			 co.add(new SecurityConfig(Constant.authority.PERMIT_ALL_RESOURCES));
			 return co;
		 }
		 if(isPublicURI(url))//公共资源
		 {
			 co.add(new SecurityConfig(Constant.authority.PUBLIC_RESOURCES));
			 return co;
		 }
		 if(ignorePermission(url))//不用鉴权
		 {
			 co.add(new SecurityConfig(Constant.authority.PUBLIC_RESOURCES));
			 return co;
		 }
		 Map<Object, Object> map = redisUtil.hmget(Constant.authority.REDIS_PERMISSION_ROLE+url);
		 if(map.isEmpty())
		 {
			 co.add(new SecurityConfig(Constant.authority.INVALID_URL));
			 return co;
		 }
		 else
		 {
			 for (Map.Entry<Object, Object> entry : map.entrySet())
			 {
				 co.add(new SecurityConfig((String) entry.getKey()));
			 }
		 }
		 return co;
	}

	@Override
	public Collection<ConfigAttribute> getAllConfigAttributes() {
		return null;
	}

	@Override
	public boolean supports(Class<?> clazz) {
		return false;
	}

	/**
	 * 验证是否为公共链接
	 * @author chenguang </p>
	 * @date 2019-10-25 10:38:26 </p>
	 * @param url
	 * @return </p>
	 */
	private boolean isPublicURI(String url)
	{
		List<Object> list = redisUtil.lGet("publicResources", 0, -1); // start 0 end -1 表示取所有值
		AntPathMatcher matcher = new AntPathMatcher();//使用ant进行路径匹配
		for(Object object : list)
		{
			String commonurl = (String) object;
			if(matcher.match(commonurl, url))
			{
				return true;
			}
		}
		return false;
	}
	/**
	 * 验证是否为不需要权限的
	 * @author chenguang </p>
	 * @date 2019-10-25 10:38:26 </p>
	 * @param url
	 * @return </p>
	 */
	private boolean ignorePermission(String url)
	{
		List<Object> list = redisUtil.lGet(Constant.authority.PUBLIC_IGNORE_PERMISSION, 0, -1); // start 0 end -1 表示取所有值
		AntPathMatcher matcher = new AntPathMatcher();//使用ant进行路径匹配
		for(Object object : list)
		{
			String commonurl = (String) object;
			if(matcher.match(commonurl, url))
			{
				return true;
			}
		}
		return false;
	}

	public void setPermitAll_URI(List<String> permitAll_URI) {
		this.permitAll_URI = permitAll_URI;
	}

}
