package com.gdctjt.report.core.entity;

import com.raqsoft.report.dataset.CustomDataSetFactory;
import com.raqsoft.report.dataset.DataSet;
import com.raqsoft.report.dataset.Row;
import com.raqsoft.report.usermodel.Context;

import java.util.List;
import java.util.Map;

/**
 * 润乾报表基础dataset.
 * @author yekuncai
 * @date 2020-01-15 17:00:43
 */
public abstract class BaseDataSet extends CustomDataSetFactory
{
	/**
	 * 获取url参数值.
	 * @author liyuci
	 * @date 2019-10-11 11:04:00
	 * @param ctx
	 * @param paramName		参数名称
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public String getParamValue(Context ctx, String paramName)
	{
		String value = "";
		Map<String, Object> map = ctx.getParamMap(false);
		if(map != null && map.containsKey(paramName) && map.get(paramName) != null)
		{
			value = map.get(paramName).toString();
		}
		return value;
	}

	/**
	 * 设置数据源的标题.
	 * @author liyuci
	 * @date 2019-10-11 11:27:52
	 * @param ds
	 * @param arrTitle
	 */
	public void setTitle(DataSet ds, String[] arrTitle)
	{
		for(String title : arrTitle)
		{
			ds.addCol(title);
		}
	}

	/**
	 * 设置数据源的数据信息.
	 * @author liyuci
	 * @date 2019-10-11 11:35:53
	 * @param ds
	 * @param listData
	 */
	public void setListData(DataSet ds, List<List<Object>> listData)
	{
		for(List<Object> data : listData)
		{
			Row row = ds.addRow();
			for(int i = 0; i < data.size(); i++)
			{
				row.setData(i + 1, data.get(i));
			}
		}
	}

}
