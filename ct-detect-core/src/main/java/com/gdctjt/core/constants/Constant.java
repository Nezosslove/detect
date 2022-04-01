package com.gdctjt.core.constants;

import com.gdctjt.core.constants.module.*;
import com.gdctjt.core.utils.EntityConstant;

/**
 * 静态常量
 * @author chenguang
 * @date 2019-06-23 14:34:32
 */
public class Constant {

   public final static FieldConstant field = new FieldConstant();

   public final static DictionaryConstant dictionary = new DictionaryConstant();

   public final static AuthorityConstant authority = new AuthorityConstant();

   public final static FileConstant file = new FileConstant();

   public final static OperateConstant operate = new OperateConstant();

   public final static UserConstant user = new UserConstant();

   public final static GatewayConstant gateway = new GatewayConstant();

   public final static SortDirection sortDirection = new SortDirection();

   /**
    * 实体常量.
    */
   public static EntityConstant entity = new EntityConstant();

   /**
    * 特殊，用于gateway请求鉴权中心feign携带token
    */
   public final static String TOKEN_PREFIX = "zltoken";

}
