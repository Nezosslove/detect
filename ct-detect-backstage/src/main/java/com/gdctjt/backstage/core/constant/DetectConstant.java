package com.gdctjt.backstage.core.constant;

/**
 * @author zhangke
 * @date 2022/4/7 10:56
 */
public interface DetectConstant
{
	/**
	 * 记录与复核状态：未完成检测
	 */
	String RECORD_REVIEW_STATUS_NOT_DETECT = "未完成检测";
	/**
	 * 记录与复核状态：未完成复核
	 */
	String RECORD_REVIEW_STATUS_NOT_REVIEW = "未完成复核";
	/**
	 * 记录与复核状态：已完成
	 */
	String RECORD_REVIEW_STATUS_COMPLETE = "已完成";
	/**
	 * 记录与复核状态：已作废
	 */
	String RECORD_REVIEW_STATUS_CANCEL = "已作废";
	/**
	 * 记录与复核状态：本周已完成
	 */
	String RECORD_REVIEW_STATUS_WEEK_COMPLETE = "本周已完成";
	/**
	 * 记录与复核状态：本月已完成
	 */
	String RECORD_REVIEW_STATUS_MONTH_COMPLETE = "本月已完成";
	/**
	 * 记录与复核状态：未完成工作
	 */
	String RECORD_REVIEW_STATUS_NOT_WORK = "未完成工作";
	/**
	 * 记录与复核状态：未完成工作
	 */
	String RECORD_REVIEW_TYPE_RECORD = "记录";
	/**
	 * 记录与复核状态：未完成工作
	 */
	String RECORD_REVIEW_TYPE_REVIEW = "复核";
	/**
	 * 记录与复核状态：未完成工作
	 */
	String RECORD_REVIEW_TYPE_DETECT = "检测";
	/**
	 * 教程默认封面
	 */
	String DOCUMENT_MODULAR_JCMRFM = "教程默认封面";

	/**
	 * 实验检测记录表类-父路径
	 */
	String BUSINESS_TABLE_PATH = "com.gdctjt.backstage.testdetect.businesstable";

	/**
	 * 任务状态：未完成
	 */
	String TASK_REGISTER_STATUS_NOTCOMPLETE = "0";
	/**
	 * 任务状态：已完成
	 */
	String TASK_REGISTER_STATUS_COMPLETED = "1";
	
	
	/**
	 * 场所类型：实验室
	 */
	String LABORATORYMANAGER_LAB = "实验室";
	
	/**
	 * 场所类型：监测项目
	 */
	String LABORATORYMANAGER_MONITORING_PROJECT = "监测项目";
	
	/**
	 * 项目完成状态：未完成
	 */
	String PROJECT_STATUS_UNCOMPLETE = "未完成";
	
	/**
	 * 项目完成状态：已完成
	 */
	String PROJECT_STATUS_COMPLETE = "已完成";

	/**
	 * 实验数据库类型：mdb
	 */
	String TEST_DATABASE_TYPE_MDB = "mdb";
	/**
	 * 实验数据库类型：dat
	 */
	String TEST_DATABASE_TYPE_DAT = "dat";
	/**
	 * 实验数据库类型：txt
	 */
	String TEST_DATABASE_TYPE_TXT = "txt";
}
