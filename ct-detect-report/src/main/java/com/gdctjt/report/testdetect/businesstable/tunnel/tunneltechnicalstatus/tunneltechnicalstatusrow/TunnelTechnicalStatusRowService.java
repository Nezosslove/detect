package com.gdctjt.report.testdetect.businesstable.tunnel.tunneltechnicalstatus.tunneltechnicalstatusrow;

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
 * @author houxiaohui
 * @date 2022/6/20 10:16
 */
@Service
@RequiredArgsConstructor
public class TunnelTechnicalStatusRowService extends BaseService<TunnelTechnicalStatusRow> implements ITunnelTechnicalStatusRowService
{
    private final TunnelTechnicalStatusRowRepository tunnelTechnicalStatusRowRepository;
    private final IAttachmentFeign attachmentFeign;
    @Override
    public List<TunnelTechnicalStatusRow> findByRecordReviewIdAndRowParentIdAndPageNo(String recordReviewId, String rowParentId, Integer pageNo)
    {
        return this.tunnelTechnicalStatusRowRepository.findByRecordReviewIdAndRowParentIdAndPageNoOrderBySortOrder(recordReviewId, rowParentId, pageNo);
    }

    @Override
    public List<TunnelTechnicalStatusRow> findByRowParentId(String rowParentId)
    {
        return this.tunnelTechnicalStatusRowRepository.findByRowParentIdAndDelFlagOrderBySortOrder(rowParentId, Constant.operate.YES);
    }

    @Override
    public Map<String,TunnelTechnicalStatusRow> findByAttachmentId(String attachmentId)
    {
        Map<String,TunnelTechnicalStatusRow> map = new HashMap<>();
        RestResult<String> restResult = attachmentFeign.findSessionIdByAttachmentId(attachmentId);
        // 下载图片
        if (RestCode.OK.getCode() == restResult.getCode() && Util.blank.isNotBlank(restResult.getData()))
        {
            TunnelTechnicalStatusRow  tunnelTechnicalStatusRowPhoto = this.tunnelTechnicalStatusRowRepository.findByPhotoSessionIdAndDelFlag(restResult.getData(),Constant.operate.YES);
            if(Util.blank.isNotBlank(tunnelTechnicalStatusRowPhoto))
            {
                map.put("photo",tunnelTechnicalStatusRowPhoto);
                return map;
            }
            TunnelTechnicalStatusRow  tunnelTechnicalStatusRowPicture = this.tunnelTechnicalStatusRowRepository.findByImgSessionIdAndDelFlag(restResult.getData(),Constant.operate.YES);
            if(Util.blank.isNotBlank(tunnelTechnicalStatusRowPicture))
            {
                map.put("picture",tunnelTechnicalStatusRowPicture);
                return map;
            }
        }
        return null;
    }
}
