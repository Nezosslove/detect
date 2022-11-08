package com.gdctjt.core.model;

import java.util.List;

import com.gdctjt.core.constants.Constant;
import cn.hutool.core.util.StrUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ztree实体类
 * @author chenguang
 * @date 2019-06-23 11:12:18
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZtreeEntity implements TreeInterface {
	/**
	 *
	 */
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;
	/**
	 * 自定义属性，节点id.
	 */
	private String id;
	/**
	 * 自定义属性，父节点id.
	 */
	private String parentId;
	/**
	 * 自定义属性，所有的父节点
	 */
	private String parentIds;
	/**
	 * 自定义属性，颜色
	 */
	private String color;
	/**
	 * 自定义属性，对应着ztree的name，表示节点名称.
	 */
	private String text;
	/**
	 * 自定义属性，节点编码.
	 */
	private String code;
	/**
	 * 自定义属性，节点对应的Url.
	 */
	private String actionUrl = "";
	/**
	 * 自定义属性，用于标识节点是什么类型的（根节点：root，其它：实体类名称或者其他业务相关值）.
	 */
	private String type = "";
	/**
	 * 自定义属性，用于当鼠标移动到节点上时，显示用户自定义控件.
	 */
	private boolean showOperatePrivilege = true;
	/**
	 * 自定义属性，有效标识.
	 */
	private String effectiveFlag = Constant.operate.YES;
	/**
	 * 节点图标的 className，默认值：无.
	 */
	private String iconSkin = "";
	/**
	 * 设置节点的 checkbox / radio 是否禁用，默认值：false.
	 */
	private boolean chkDisabled = false;
	/**
	 * 节点的 checkBox / radio 的 勾选状态，默认值：false.
	 */
	private boolean checked = false;
	/**
	 * 记录 treeNode 节点的 展开 / 折叠 状态，默认值：false.
	 */
	private boolean open = true;
	/**
	 * 设置节点是否隐藏 checkbox / radio，true 表示此节点不显示 checkbox / radio，默认值：false.
	 */
	private boolean nocheck = false;
	/**
	 * 节点自定义图标的 URL 路径.
	 */
	private String icon;

	/**
	 * 用于树的拖动，目标节点的id.
	 */
	private String targetId;
	/**
	 * 用于树的拖动，拖动源节点的id.
	 */
	private String sourceId;
	/**
	 * 用于树的拖动，源节点的拖动类型，有"inner"：成为子节点，"prev"：成为同级前一个节点，"next"：成为同级后一个节点.
	 */
	private String moveType;
	/**
	 * 用于树的拖动，目标节点的类型.
	 */
	private String targetType;
	/**
	 * 用于树的拖动，拖动源节点的类型.
	 */
	private String sourceType;
	/**
	 * 路径，用于存放模块路径或其它
	 */
	private String path;
	/**
	 * 标志位，用于存放模块标志、删除标志或者其它
	 */
	private String flag;
	/**
	 * 排序标记位
	 */
	private Long sortOrder;

	/**
	 * 电话.
	 */
	private String telephone;

	/**
	 * 子节点
	 */
	private List<ZtreeEntity> children;

	/**
	 * 层级
	 */
	private Long grade;

	/**
	 * 取得根节点.
	 * @author liyuci
	 * @date 2018-04-19 15:10:10
	 * @param name
	 * @return
	 */
	public static ZtreeEntity getRoot(String name)
	{
		ZtreeEntity rootTree = new ZtreeEntity();
		rootTree.setId(Constant.operate.ROOT);
		rootTree.setParentId("");
		if(StrUtil.isBlank(name))
		{
			rootTree.setText("根节点");
		}
		else
		{
			rootTree.setText(name);
		}
		rootTree.setCode(Constant.operate.ROOT);
		rootTree.setIconSkin("home-fill");
		rootTree.setColor("#67C23A");
		rootTree.setType(Constant.operate.ROOT);
		rootTree.setOpen(true);
		return rootTree;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getParentIds() {
		return parentIds;
	}

	public void setParentIds(String parentIds) {
		this.parentIds = parentIds;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getActionUrl() {
		return actionUrl;
	}

	public void setActionUrl(String actionUrl) {
		this.actionUrl = actionUrl;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public boolean isShowOperatePrivilege() {
		return showOperatePrivilege;
	}

	public void setShowOperatePrivilege(boolean showOperatePrivilege) {
		this.showOperatePrivilege = showOperatePrivilege;
	}

	public String getEffectiveFlag() {
		return effectiveFlag;
	}

	public void setEffectiveFlag(String effectiveFlag) {
		this.effectiveFlag = effectiveFlag;
	}

	public String getIconSkin() {
		return iconSkin;
	}

	public void setIconSkin(String iconSkin) {
		this.iconSkin = iconSkin;
	}

	public boolean isChkDisabled() {
		return chkDisabled;
	}

	public void setChkDisabled(boolean chkDisabled) {
		this.chkDisabled = chkDisabled;
	}

	public boolean isChecked() {
		return checked;
	}

	public void setChecked(boolean checked) {
		this.checked = checked;
	}

	public boolean isOpen() {
		return open;
	}

	public void setOpen(boolean open) {
		this.open = open;
	}

	public boolean isNocheck() {
		return nocheck;
	}

	public void setNocheck(boolean nocheck) {
		this.nocheck = nocheck;
	}

	public String getIcon() {
		return icon;
	}

	public void setIcon(String icon) {
		this.icon = icon;
	}

	public String getTargetId() {
		return targetId;
	}

	public void setTargetId(String targetId) {
		this.targetId = targetId;
	}

	public String getSourceId() {
		return sourceId;
	}

	public void setSourceId(String sourceId) {
		this.sourceId = sourceId;
	}

	public String getMoveType() {
		return moveType;
	}

	public void setMoveType(String moveType) {
		this.moveType = moveType;
	}

	public String getTargetType() {
		return targetType;
	}

	public void setTargetType(String targetType) {
		this.targetType = targetType;
	}

	public String getSourceType() {
		return sourceType;
	}

	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public List<ZtreeEntity> getChildren() {
		return children;
	}

	public void setChildren(List<ZtreeEntity> children) {
		this.children = children;
	}

	public void setChild (ZtreeEntity child) {
		this.children.add(child);
	}

	public Long getSortOrder() {
		return sortOrder;
	}

	public void setSortOrder(Long sortOrder) {
		this.sortOrder = sortOrder;
	}

	public String getTelephone()
	{
		return telephone;
	}

	public void setTelephone(String telephone)
	{
		this.telephone = telephone;
	}

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@Override
	public void setChildNode(List children) {
        this.children = children;	
	}

}
