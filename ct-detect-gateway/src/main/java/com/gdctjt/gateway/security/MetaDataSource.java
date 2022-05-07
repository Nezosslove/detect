package com.gdctjt.gateway.security;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.utils.Util;
import com.gdctjt.redis.util.RedisUtil;

/**
 * url权限资源库</p>
 * 访问一个url时会返回当前url需要执行的权限(即角色)
 * @author chenguang
 * @date 2018-10-30 10:37:14
 */
@Component("metaDataSource")
public class MetaDataSource{

	@Autowired
	private RedisUtil redisUtil;

	
	public List<String> getAttributes(ServerHttpRequest request,String userId) throws IllegalArgumentException
	{
		List<String> collection = new ArrayList<String>();
		String originUrl = request.getURI().getPath();
		String url = originUrl.substring(1);
		url = url.substring(url.indexOf("/"));
		boolean isPublicURI = isPublicURI(Constant.authority.PUBLIC_RESOURCES, url);
		if(isPublicURI)
		{
			//公有链接，无需鉴权
			collection.add("public");
			return collection;
		}
		boolean ignorePermission = isPublicURI(Constant.authority.PUBLIC_IGNORE_PERMISSION, url);
		if(ignorePermission)
		{
			collection.add("public");
			return collection;
		}
		List<String> roles = getRoles(url);
	    if(Util.blank.isNotBlank(roles))
	    {
			collection.addAll(roles);
	    }
	    else
	    {
	    	 collection.add("none");//返回的集合不能为空
	    }
		return collection;
	}

	/**
	 * 查询是否为公共链接
	 * @author chenguang </p>
	 * @date 2018-10-22 14:15:58 </p>
	 * @param url
	 * @return </p>
	 */
	private boolean isPublicURI(String key, String url)
	{
		String commonurl = "";
		List<Object> list = redisUtil.lGet(key,0,-1);
		AntPathMatcher matcher = new AntPathMatcher();//使用ant进行路径匹配
		for(Object object : list)
		{
			commonurl = (String) object;
			if(matcher.match(commonurl, url))
			{
				return true;
			}
		}
		return false;
	}

	/**
	 * 获取当前链接所需要的权限
	 * @author chenguang
	 * @date 2018-07-02 10:43:26
	 * @param url
	 * @return
	 */
	private List<String> getRoles(String url){
		Map<Object, Object> map = new HashMap<Object, Object>();
		map = redisUtil.hmget(Constant.authority.REDIS_PERMISSION_ROLE+url);

		List<String> list = new ArrayList<String>();
		for (Map.Entry<Object, Object> entry : map.entrySet())
		{
			list.add(((String)entry.getKey()).split("_")[1]);
		}
		return list;
	}
}
