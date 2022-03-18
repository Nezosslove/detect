package com.gdctjt.core.hibernate.naming;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;
import org.springframework.boot.orm.jpa.hibernate.SpringPhysicalNamingStrategy;

/**
 * 生成数据库表格的名称和字段名称策略
 * @author liyuci
 * @date 2018-03-24 11:15:40
 */
public class NamingStrategy extends SpringPhysicalNamingStrategy {

	/**
	 * 生成数据库表名称的策略（全小写）
	 */
	@Override
	public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment jdbcEnvironment)
	{
		//return super.toPhysicalTableName(name, jdbcEnvironment);
		if (name == null) {
			return null;
		}
		StringBuilder builder = new StringBuilder(name.getText().toLowerCase().replace('.', '_'));
		return getIdentifier(builder.toString(), name.isQuoted(), jdbcEnvironment);
	}
}
