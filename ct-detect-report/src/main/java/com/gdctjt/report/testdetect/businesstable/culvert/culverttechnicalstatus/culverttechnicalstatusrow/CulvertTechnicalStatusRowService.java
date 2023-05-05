package com.gdctjt.report.testdetect.businesstable.culvert.culverttechnicalstatus.culverttechnicalstatusrow;

import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.enums.RestCode;
import com.gdctjt.core.model.RestResult;
import com.gdctjt.core.service.BaseService;
import com.gdctjt.core.utils.Util;
import com.gdctjt.feign.upload.attachment.IAttachmentFeign;
import com.gdctjt.report.testdetect.businesstable.JGLP05017.bridgetechnicalcondition.bridgetechnicalconditionrow.BridgeTechnicalConditionRow;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *涵洞技术状况试验检测记录表
 * @author zhangke 
 * @date 2022/4/1 14:09
 */
@Service
@RequiredArgsConstructor
public class CulvertTechnicalStatusRowService extends BaseService<CulvertTechnicalStatusRow> implements ICulvertTechnicalStatusRowService
{
    private final CulvertTechnicalStatusRowRepository culvertTechnicalStatusRowRepository;
    private final IAttachmentFeign attachmentFeign;

    @Override
    public List<CulvertTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo)
    {
        return this.culvertTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(recordReviewId, rowParentId, pageNo);
    }

    @Override
    public List<CulvertTechnicalStatusRow> findByRowParentId(String rowParentId)
    {
        return this.culvertTechnicalStatusRowRepository.findByRowParentIdAndDelFlagOrderBySortOrder(rowParentId, Constant.operate.YES);
    }

    @Override
    public Map<String,CulvertTechnicalStatusRow> findByAttachmentId(String attachmentId)
    {
        Map<String,CulvertTechnicalStatusRow> map = new HashMap<>();
        RestResult<String> restResult = attachmentFeign.findSessionIdByAttachmentId(attachmentId);
        // 下载图片
        if (RestCode.OK.getCode() == restResult.getCode() && Util.blank.isNotBlank(restResult.getData()))
        {
            CulvertTechnicalStatusRow  culvertTechnicalStatusRowPhoto = this.culvertTechnicalStatusRowRepository.findByPhotoSessionIdAndDelFlag(restResult.getData(),Constant.operate.YES);
            if(Util.blank.isNotBlank(culvertTechnicalStatusRowPhoto))
            {
                map.put("photo",culvertTechnicalStatusRowPhoto);
                return map;
            }
            CulvertTechnicalStatusRow  culvertTechnicalStatusRowPicture = this.culvertTechnicalStatusRowRepository.findByImgSessionIdAndDelFlag(restResult.getData(),Constant.operate.YES);
            if(Util.blank.isNotBlank(culvertTechnicalStatusRowPicture))
            {
                map.put("picture",culvertTechnicalStatusRowPicture);
                return map;
            }
        }
        return null;
    }
}
