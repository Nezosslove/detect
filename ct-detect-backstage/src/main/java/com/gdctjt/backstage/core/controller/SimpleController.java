package com.gdctjt.backstage.core.controller;


import com.gdctjt.backstage.sys.bs.userdept.IUserDeptService;
import com.gdctjt.backstage.sys.bs.userdept.UserDept;
import com.gdctjt.core.annotation.Dict;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.controller.BaseController;
import com.gdctjt.core.model.GridPageInfo;
import com.gdctjt.core.model.RestPageResult;
import com.gdctjt.core.service.IService;
import com.gdctjt.core.utils.Util;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


/**
 * sta统计用基础控制器
 * @author leiyunhong
 * @date 2022-07-28 15:23:18
 */
@Slf4j
public class SimpleController
{

    @Autowired
    private IUserDeptService userDeptService;
    /**
     * 返回分页数据.
     * @author liyuci
     * @date 2022-03-03 15:27:32
     * @param page
     * @param fieldNameAndDictValueMap		（可选）字段名称与数据字典编码Map.
     * @return
     */
    public RestPageResult toList(Page<?> page, Map<String, String> fieldNameAndDictValueMap)
    {
        // 获取相关的数据字典和扩展数据信息
        Map<String, Object> fieldNameAndListDictVoMap = getFieldNameListAndListDictVoMap(page, null, false, fieldNameAndDictValueMap, null);
        if(Util.blank.isNotBlank(fieldNameAndListDictVoMap))
        {
            return RestPageResult.ok(page, fieldNameAndListDictVoMap);
        }
        return RestPageResult.ok(page);
    }

    /**
     * 获取相关的扩展数据信息.
     *
     * @author liyuci
     * @date 2022-03-02 16:33:29
     * @param page
     * @param entityClass
     * @param isTargetClass
     * @param fieldNameAndDictValueMap
     * @return key：字段名称+List，value：数据字典列表，需要转换成Object（还包括了相关的扩展信息）
     */
    private Map<String, Object> getFieldNameListAndListDictVoMap(Page<?> page, Class<?> entityClass,
                                                                 boolean isTargetClass, Map<String, String> fieldNameAndDictValueMap, Map<String, Object> extMap)
    {
        Map<String, Object> map = new HashMap<>();
        // 1、获取对象类型信息
        Class<?> entityClazz = getEntityClass(page, entityClass, isTargetClass);
        // 2、获取对象类型中的数据字典注解信息
        Map<String, String> fieldNameAndDictValueMapForClazz = getFieldNameAndDictValueMap(entityClazz);
        if (Util.blank.isNotBlank(fieldNameAndDictValueMap))
        {
            fieldNameAndDictValueMapForClazz.putAll(fieldNameAndDictValueMap);
        }
        // 3、获取相关的数据字典信息
//        map = getFieldNameListAndListDictVoMap(fieldNameAndDictValueMapForClazz);
        if (Util.blank.isNotBlank(extMap))
        {
            map.putAll(extMap);
        }
        return map;
    }

    /**
     * 获取数据对应的泛型信息.
     *
     * @author liyuci
     * @date 2022-03-02 14:26:29
     * @param page
     * @param entityClass
     * @param isTargetClass
     * @return
     */
    private Class<?> getEntityClass(Page<?> page, Class<?> entityClass, boolean isTargetClass)
    {
        Class<?> result = null;
        // 1、当前是否有传入类型信息（展示的对象不一定是当前Controll的泛型类型信息，有可能是VO或者其它不存在数据库的实体对象）
        if (Util.blank.isNotBlank(entityClass) && isTargetClass)
        {
            result = entityClass;
        }
        // 2、不存在时，获取page对象中的包含的列表泛型信息是否存在
        else if (Util.blank.isNotBlank(page) && Util.blank.isNotBlank(page.getContent()))
        {
            Object obj = page.getContent().get(0);
            result = obj.getClass();
        }
        // 3、不存在时，获取当前的Controll泛型类型
        else
        {
            ParameterizedType parametclass = (ParameterizedType) this.getClass().getGenericSuperclass();
            Type[] actualTypeArguments = parametclass.getActualTypeArguments();
            result = (Class<?>) actualTypeArguments[0];
        }
        return result;
    }

    /**
     * 获取相关的数据字典信息.
     *
     * @author liyuci
     * @date 2022-03-02 14:40:58
     * @param entityClass
     * @return key：字段名称，value：数据字典的value值
     */
    private Map<String, String> getFieldNameAndDictValueMap(Class<?> entityClass)
    {
        Map<String, String> map = new HashMap<>();
        if (Util.blank.isNotBlank(entityClass))
        {
            // 获取所有字段信息
            Field[] arrField = entityClass.getDeclaredFields();
            for (Field field : arrField)
            {
                // 判断是否包含有数据字典注解
                if (field.getAnnotation(Dict.class) != null)
                {
                    map.put(field.getName(), field.getAnnotation(Dict.class).value());
                }
            }
        }
        return map;
    }

    /**
     * 获取当前请求的用户Id
     *
     * @author chenguang
     *         </p>
     * @date 2019-10-23 13:51:51
     *       </p>
     * @return
     *         </p>
     */
    public String getUserId()
    {
        return (String) Util.request.getRequest().getHeader("userId");
    }

    /**
     * 获取单位ids
     * @author zhangke
     * @date 2022/5/6 16:07
     */
    public List<String> getDeptIds()
    {
        String userId = getUserId();
        return userDeptService.findByUserId(userId).stream().map(UserDept::getDeptId).collect(Collectors.toList());
    }

}
