/**
 * Copyright (c) 2016-2019 人人开源 All rights reserved.
 *
 * https://www.renren.io
 *
 * 版权所有，侵权必究！
 */

package com.gdctjt.task.core.basetask;

import org.springframework.stereotype.Component;

/**
 * 测试定时任务(演示Demo，可删除).
 * @author yekuncai
 * @date 2019-09-07 13:03:41
 */
@Component("testTask")
public class TestTask implements ITask
{

	@Override
	public void run(String params)
	{
		System.out.println("测试。。。");
	}
}
