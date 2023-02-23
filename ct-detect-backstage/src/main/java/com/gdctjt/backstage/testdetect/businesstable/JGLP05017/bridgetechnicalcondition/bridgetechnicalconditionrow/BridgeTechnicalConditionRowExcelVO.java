package com.gdctjt.backstage.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.gdctjt.backstage.core.entity.BaseRowEntity;
import com.gdctjt.core.annotation.FieldMetadataAnno;
import com.gdctjt.core.annotation.TableMetadataAnno;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLDeleteAll;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * JGLP05017桥梁技术状况试验检测记录表行数据导出Excel VO
 * @author yeguanhong
 * @date 2023-02-23 17:15:01
 */
@Data
@ApiModel
public class BridgeTechnicalConditionRowExcelVO extends BaseRowEntity
{
	@ApiModelProperty(value="序号")
	private Integer index;

	@ApiModelProperty(value="构件名称")
	private String componentName;

	@ApiModelProperty(value="构件编号")
	private String componentNo;

	@ApiModelProperty(value="病害类型")
	private String diseaseType;

	@ApiModelProperty(value="病害位置及描述")
	private String position;

	@ApiModelProperty(value="特征参数1")
	private String featureOne;

	@ApiModelProperty(value="值1")
	private String valueOne;

	@ApiModelProperty(value="特征参数2")
	private String featureTwo;

	@ApiModelProperty(value="值2")
	private String valueTwo;

	@ApiModelProperty(value="重要性")
	private String importance;

	@ApiModelProperty(value="标度")
	private String scale;

	@ApiModelProperty(value="趋势")
	private String trend;

	@ApiModelProperty(value="是否新增")
	private String isAdd;

	@ApiModelProperty(value="照片编号")
	private String photoNo;

	@ApiModelProperty(value="照片附件")
	private String photoSessionId;

	@ApiModelProperty(value="图片编号")
	private String pictureNo;

	@ApiModelProperty(value="图片附件")
	private String pictureSessionId;

	@ApiModelProperty(value="第1列值，面积（m×m）")
	private String colValue1;

	@ApiModelProperty(value="第2列值，长度（m）")
	private String colValue2;

	@ApiModelProperty(value="第3列值，宽度（mm）")
	private String colValue3;

	@ApiModelProperty(value="第4列值，高差（mm）")
	private String colValue4;

	@ApiModelProperty(value="第5列值，角度（°）")
	private String colValue5;

	@ApiModelProperty(value="第6列值，厚度（mm）")
	private String colValue6;

	@ApiModelProperty(value="第7列值，深度（mm）")
	private String colValue7;

	public static final String[] COL_NAMES = new String[]{"面积（m×m）","长度（m）","宽度（mm）","高差（mm）","角度（°）","厚度（mm）","深度（mm）"};

	public void setColValue(){
		if(COL_NAMES[0].equals(featureOne))
		{
			colValue1 = valueOne;
		}
		if(COL_NAMES[0].equals(featureTwo))
		{
			colValue1 = valueTwo;
		}

		if(COL_NAMES[1].equals(featureOne))
		{
			colValue2 = valueOne;
		}
		if(COL_NAMES[1].equals(featureTwo))
		{
			colValue2 = valueTwo;
		}

		if(COL_NAMES[2].equals(featureOne))
		{
			colValue3 = valueOne;
		}
		if(COL_NAMES[2].equals(featureTwo))
		{
			colValue3 = valueTwo;
		}

		if(COL_NAMES[3].equals(featureOne))
		{
			colValue4 = valueOne;
		}
		if(COL_NAMES[3].equals(featureTwo))
		{
			colValue4 = valueTwo;
		}

		if(COL_NAMES[4].equals(featureOne))
		{
			colValue5 = valueOne;
		}
		if(COL_NAMES[4].equals(featureTwo))
		{
			colValue5 = valueTwo;
		}

		if(COL_NAMES[5].equals(featureOne))
		{
			colValue6 = valueOne;
		}
		if(COL_NAMES[5].equals(featureTwo))
		{
			colValue6 = valueTwo;
		}

		if(COL_NAMES[6].equals(featureOne))
		{
			colValue7 = valueOne;
		}
		if(COL_NAMES[6].equals(featureTwo))
		{
			colValue7 = valueTwo;
		}
	}
}




