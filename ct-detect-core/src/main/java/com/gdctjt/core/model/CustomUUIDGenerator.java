package com.gdctjt.core.model;

import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.gdctjt.core.utils.Util;
import lombok.Getter;
import lombok.SneakyThrows;
import lombok.ToString;
import org.hibernate.HibernateException;
import org.hibernate.MappingException;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.AbstractUUIDGenerator;
import org.hibernate.id.Configurable;
import org.hibernate.service.ServiceRegistry;
import org.hibernate.type.Type;

import java.io.Serializable;
import java.util.Properties;

/**
 * 自定义id生成器
 * @author yeguanhong
 * @date 2020-09-25 19:28:31
 */
@Getter
@ToString
public class CustomUUIDGenerator extends AbstractUUIDGenerator implements Configurable {
    public static final String PREFIX_NAME = "prefix";
    private String prefix;


    /**
     * 生成规则
     * @author yeguanhong
     * @date 2020-09-25 19:28:58
     * @param sharedSessionContractImplementor sharedSessionContractImplementor
     * @param object 实体对象
     * @return java.io.Serializable
     */
    @SneakyThrows
    @Override
    public Serializable generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object object) throws HibernateException {
        String id = (String) ReflectUtil.getFieldValue(object, "id");
        if (StrUtil.isNotBlank(id)) {
            return id;
        }
        return IdUtil.simpleUUID();
    }

    @Override
    public void configure(Type type, Properties properties, ServiceRegistry serviceRegistry) throws MappingException {
        this.prefix = properties.getProperty(PREFIX_NAME);
    }
}
