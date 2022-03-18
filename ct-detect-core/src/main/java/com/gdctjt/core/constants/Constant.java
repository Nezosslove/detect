package com.gdctjt.core.constants;

import com.gdctjt.core.constants.module.AuthorityConstant;
import com.gdctjt.core.constants.module.DictionaryConstant;
import com.gdctjt.core.constants.module.FieldConstant;
import com.gdctjt.core.constants.module.FileConstant;
import com.gdctjt.core.constants.module.GatewayConstant;
import com.gdctjt.core.constants.module.OperateConstant;
import com.gdctjt.core.constants.module.UserConstant;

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

   /**
    * 特殊，用于gateway请求鉴权中心feign携带token
    */
   public final static String TOKEN_PREFIX = "zltoken";

}
