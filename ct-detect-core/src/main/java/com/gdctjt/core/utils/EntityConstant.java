package com.gdctjt.core.utils;

import java.util.Arrays;
import java.util.List;

/**
 * 实体常量.
 * @author liyuci
 * @date 2018-03-29 14:12:10
 */
public class EntityConstant
{
	

	/**
	 * 审批中(权限申请)
	 */
	public final String ACCESS_APPROVAL = "1";
	
	
	/**
	 * copy h=忽略属性
	 */
	public final List<String> IGNORE_PROPERTY = Arrays.asList(new String[]{"id","delFlag","createDate","updateDate"});
	/**
	 * 已驳回(权限申请)
	 */
	public final String ACCESS_REJECT = "2";
	/**
	 * 已批准(权限申请)
	 */
	public final String ACCESS_AGREE = "3";
	/**
	 * 定义浮点数的位数.
	 */
	public final int BIGDECIMAL_PRECISION = 19;
	/**
	 * 定义浮点数的小数点后保留位数.
	 */
	public final int BIGDECIMAL_SCALE = 4;

	/**
	 * 是.
	 */
	public final String YES = "1";
	/**
	 * 否.
	 */
	public final String NO = "0";
	
	/* 文件状态start */
	/**
	 * 合并中
	 */
	public final String FILE_MERGE = "0";
	/**
	 * 校验中
	 */
	public final String FILE_VERIFY = "1";
	/**
	 * 文件损坏
	 */
	public final String FILE_DAMAGE = "2";
	/**
	 * 已完成
	 */
	public final String FILE_FINISHED = "3";
	/* 文件状态end */
	/**
	 * 字段：主键id.
	 */
	public final String FIELD_ID = "id";
	/**
	 * 字段：名称name.
	 */
	public final String FIELD_NAME = "name";
	/**
	 * 字段：删除标识delFlag.
	 */
	public final String FIELD_DELFLAG = "delFlag";
	/**
	 * 字段：排序sortOrder.
	 */
	public final String FIELD_SORTORDER = "sortOrder";
	/**
	 * 字段：创建时间createDate.
	 */
	public final String FIELD_CREATEDATE = "createDate";
	/**
	 * 字段：父节点ids:parentIds.
	 */
	public final String FIELD_PARENTIDS = "parentIds";
	/**
	 * 字段：父节点id:parentId.
	 */
	public final String FIELD_PARENTID = "parentId";
	/**
	 * 权限类型: 模块
	 */
	public final String MODULE = "module"; 
	/**
	 * 权限类型: 子系统
	 */
	public final String SUBSYSTEM = "subsystem"; 
	/**
	 * 权限类型: url
	 */
	public final String URL = "url";
	/**
	 * 字段: 更新时间updatedate
	 */
	public final String FIELD_UPDATEDATE = "updateDate";
	
	/**
	 * 颜色代码-黑色
	 */
	public final String COLOR_CODE_BLACK = "#000000";
	
	/**
	 * 根节点
	 */
	public final String ROOT = "root";
	
	/**
	 * 站内推送
	 */
	public final String NOTICE_TYPE_INNER = "站内推送";
	
	/**
	 * 中心桩号
	 */
	public final String CENTER_STAKE = "centerStake";
	
	/**
	 * 起始桩号
	 */
	public final String START_STAKE = "startStake";
	
	/**
	 * 终点桩号
	 */
	public final String END_STAKE = "endStake";
	
	/**
	 * 附件id
	 */
	public final String FIELD_SESSIONID = "sessionId";
	
	/**
	 * 一级机构
	 */
	public final String FIELD_FIRSTDEGREE = "firstDegree";
	
	/**
	 * 二级机构
	 */
	public final String FIELD_ONCEDEGREE = "onceDegree";
	
	/**
	 * 三级机构
	 */
	public final String FIELD_TWICEDEGREE = "twiceDegree";
	
	/**
	 * 四级机构
	 */
	public final String FIELD_THIRDDEGREE = "thirdDegree";
	
	/**
	 * 一级机构名称
	 */
	public final String FIELD_FIRSTDEGREE_NAME = "firstDegreeName";
	
	/**
	 * 二级机构名称
	 */
	public final String FIELD_ONCEDEGREE_NAME = "onceDegreeName";
	
	/**
	 * 三级机构名称
	 */
	public final String FIELD_TWICEDEGREE_NAME = "twiceDegreeName";
	
	/**
	 * 四级机构名称
	 */
	public final String FIELD_THIRDDEGREE_NAME = "thirdDegreeName";
	
	/**
	 * belongDeptId 对应的 belongDeptName
	 */
	public final String FIELD_BELONG_DEPTID = "belongDeptId";
	
	/**
	 * belongDeptId 对应的 belongDeptName
	 */
	public final String FIELD_BELONG_DEPTNAME = "belongDeptName";
	
	/**
	 * deptId 对应的deptName
	 */
	public final String FIELD_DEPT_ID = "deptId";
	
	/**
	 * belongDeptId 对应的 belongDeptName
	 */
	public final String FIELD_DEPT_NAME = "deptName";
	
	/**
	 * 国道等级
	 */
	public final String G_ROUTEGRADE = "G";
	
	/**
	 * 省道等级
	 */
	public final String S_ROUTEGRADE = "S";
	
	/**
	 * 县道等级
	 */
	public final String X_ROUTEGRADE = "X";
	
	/**
	 * 乡道等级
	 */
	public final String Y_ROUTEGRADE = "Y";

    /**
     * 培训费
     */
    public final String TRAIN = "0";

    /**
     * 食宿费
     */
    public final String EAT = "1";

    /**
     * 交通费
     */
    public final String TRAFFIC = "2";

    /**
     * 其他费
     */
    public final String OTHER = "3";

    /**
     * 误餐费
     */
    public final String FOOD = "4";

    /**
     * 资料费
     */
    public final String DATA = "5";

    /**
     * 报销管理查看自身部门
     */
    public final String SHOW_ALL_DEPT = "showresearch";
    
    /**
     * 报销管理查看自身部门
     */
    public final String SHOWSELFDEPT = "showselfdept";

    /**
     * 报销管理查看自身公司
     */
    public final String SHOWSELFCOMPANY = "showselfcompany";

    /**
     * OCR类型为其他
     */
    public final String OTHERTYPE = "000";

    /**
     * 入库前缀
     */
    public final String RK = "RK-";
    /**
     * 人工录入
     */
    public final String MANUALENTRY = "人工录入";
    /**
     * 智能识别无改动
     */
    public final String RECOGNITIONWITHOUTCHANGE = "智能识别无改动";
    /**
     * 智能识别有改动
     */
    public final String RECOGNITIONCHANGE = "智能识别有改动";
    /**
     * 发票登记前缀
     */
    public final String INVOICEREGISTER = "INVOICEREGISTER";
    /**
     * 工作流-流程分类code-通用流程分类前缀.
     */
    public final String BPM_CATEGORY_CODE_TY = "TY";

    /**
     * 公共流程-车辆维保申请.
     */
    public final String BPM_CATEGORY_CODE_TY_CAR_MAINTENANCE = "TY-CAR-MAINTENANCE";

    /**
     * 公共流程-维保申请-项目.
     */
    public final String BPM_DEF_KEY_TY_CAR_MAINTENANCE_01 = "-CAR-MAINTENANCE-01";
    
    /**
     * 公共流程-维保申请-本部.
     */
    public final String BPM_DEF_KEY_TY_CAR_MAINTENANCE_02 = "-CAR-MAINTENANCE-02";

	/**
	 * 公共流程分类-质量管理系统方案审批.
	 */
	public final String BPM_CATEGORY_CODE_TY_QUALITY = "TY-QUALITY-PLANAPPROVAL";

	/**
	 * 公共流程-方案审批
	 */
	public final String BPM_DEF_KEY_PLAN_APPROVAL = "PLANAPPROVAL";


    
    /**
     * markdown版本管理：0：未发布（即草稿）
     */
    public final String MARKDOWN_VERSION_DRAFT = "0";
    
    /**
     * markdown版本管理：1：已发布（即正式版本）
     */
    public final String MARKDOWN_VERSION_FORMAL = "1";
    
    /**
     * markdown版本管理：2：过期的历史版本（已发布过的正式版本历史）
     */
    public final String MARKDOWN_VERSION_OVERDUE = "2";
    
    /**
     * markdown版本管理：3：已发布的正式版本，但被其他版本替换了
     */
    public final String MARKDOWN_VERSION_BEREPLACE = "3";
    
    /**
     * markdown版本管理：4：过期的草稿版本
     */
    public final String MARKDOWN_VERSION_RECOVERY = "4";
    
    /**
     * markdown版本管理：5：处于审批中的版本.
     */
    public final String MARKDOWN_VERSION_AUDIT = "5";
    
    /**
     * 文件后缀-pdf
     */
    public final String FILE_SUFFIX_PDF = "pdf";
    
    /**
     * 文件后缀-docx
     */
    public final String FILE_SUFFIX_DOCX = "docx";
    
    /**
     * 文件后缀-docx
     */
    public final String FILE_SUFFIX_MD = "md";
    
    /**
     * GPS管理员编码
     */
    public final String ROLE_GPS_ADMINISTRATOR = "GPSAdministrator";
    
    /**
     * 超级管理员编码
     */
    public final String ROLE_ADMINISTRATOR = "administrator";
    
    /**
     * 用车申请管理员编码
     */
    public final String ROLE_CAR_APPLICATION_ADMINISTRATOR = "carApplicationAdministrator";
    
    /**
     * 系统id-车辆管理系统
     */
    public final String SYSTEM_ID_CAR = "4081a8ca73cbbfb20173cbc93b7b0000";
    
    /**
	 * 请升级到最新版本后再继续操作.
	 */
	public final String OLD_CLIENT_VERSION_TIP = "请升级到最新版本后再继续操作";
	
	/**
	 * 此流程已结束.
	 */
	public final String ACTIVITI_END_TIP = "此流程已结束";
	
	/**
	 * 图片文件后缀
	 */
	public final String IMAGE_FILE_SUFFIX = "png,jpg,jpeg,gif,bmp,tif,tiff";
	
	/**
	 * 文档类型文件
	 */
	public final String FILE_SUFFIX = "doc,docx,xls,xlsx,ppt,pptx,markdown,md";

	/**
	 * 除图片文件和文档类型文件外，其它可编辑&可查看的文件后缀
	 */
	public final String OTHER_EDITABLE_FILE_SUFFIX = "pdf,txt,wps";

	/**
	 * 需求任务状态：已关闭
	 */
	public final String REQUIRE_STATUS = "已关闭";
	/**
	 * 需求类型的工作项
	 */
	public final String WORK_TASK_TYPE = "00";

}
