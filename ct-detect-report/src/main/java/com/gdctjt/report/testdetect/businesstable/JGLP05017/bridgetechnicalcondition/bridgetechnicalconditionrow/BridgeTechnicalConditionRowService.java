package com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.attachment.IAttachmentFeign;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * JGLP05017桥梁技术状况试验检测记录表
 * @author qianxinghui
 * @date 2022/6/17 14:26
 */
@Service
@RequiredArgsConstructor
public class BridgeTechnicalConditionRowService extends BaseService<BridgeTechnicalConditionRow> implements IBridgeTechnicalConditionRowService
{
    private final BridgeTechnicalConditionRowRepository bridgeTechnicalConditionRowRepository;
    private final IAttachmentFeign attachmentFeign;
    @Override
    public List<BridgeTechnicalConditionRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo)
    {
        return this.bridgeTechnicalConditionRowRepository.findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(recordReviewId, rowParentId, pageNo);
    }

    @Override
    public List<BridgeTechnicalConditionRow> findByRowParentId(String rowParentId)
    {
        return this.bridgeTechnicalConditionRowRepository.findByRowParentIdAndDelFlagOrderBySortOrder(rowParentId, Constant.operate.YES);
    }

    @Override
    public Map<String,BridgeTechnicalConditionRow> findByAttachmentId(String attachmentId)
    {
        Map<String,BridgeTechnicalConditionRow> map = new HashMap<>();
        RestResult<String> restResult = attachmentFeign.findSessionIdByAttachmentId(attachmentId);
        // 下载图片
        if (RestCode.OK.getCode() == restResult.getCode() && Util.blank.isNotBlank(restResult.getData()))
        {
            BridgeTechnicalConditionRow  bridgeTechnicalConditionRowPhoto = this.bridgeTechnicalConditionRowRepository.findByPhotoSessionIdAndDelFlag(restResult.getData(),Constant.operate.YES);
            if(Util.blank.isNotBlank(bridgeTechnicalConditionRowPhoto))
            {
                map.put("photo",bridgeTechnicalConditionRowPhoto);
                return map;
            }
            BridgeTechnicalConditionRow  bridgeTechnicalConditionRowPicture = this.bridgeTechnicalConditionRowRepository.findByPictureSessionIdAndDelFlag(restResult.getData(),Constant.operate.YES);
            if(Util.blank.isNotBlank(bridgeTechnicalConditionRowPicture))
            {
                map.put("picture",bridgeTechnicalConditionRowPicture);
                return map;
            }
        }
        return null;
    }
}
