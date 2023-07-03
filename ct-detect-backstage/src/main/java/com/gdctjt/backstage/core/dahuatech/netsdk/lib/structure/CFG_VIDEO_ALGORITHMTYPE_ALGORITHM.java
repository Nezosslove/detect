package com.gdctjt.backstage.core.dahuatech.netsdk.lib.structure;


import com.gdctjt.backstage.core.dahuatech.netsdk.lib.DHNetSDK;

/** 
* @author 291189
* @description  算法百分占比，总100 
* @date 2022/09/15 15:38:18
*/
public class CFG_VIDEO_ALGORITHMTYPE_ALGORITHM extends DHNetSDK.SdkStructure {
/** 
检测百分比
*/
public			int					nDetectionPercent;
/** 
识别百分比
*/
public			int					nRecognitionPercent;
/** 
属性百分比
*/
public			int					nAttributePercent;

public CFG_VIDEO_ALGORITHMTYPE_ALGORITHM(){
}
}