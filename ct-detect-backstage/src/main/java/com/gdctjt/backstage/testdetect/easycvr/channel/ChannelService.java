package com.gdctjt.backstage.testdetect.easycvr.channel;

import cn.hutool.core.util.StrUtil;
import com.gdctjt.backstage.core.service.BackService;
import com.gdctjt.backstage.testdetect.instrument.Instrument;
import com.gdctjt.backstage.testdetect.instrument.InstrumentRepository;
import com.gdctjt.backstage.testdetect.laboratorymanager.ILaboratoryManagerService;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManager;
import com.gdctjt.backstage.testdetect.laboratorymanager.LaboratoryManagerRepository;
import com.gdctjt.core.constants.Constant;
import com.gdctjt.core.model.DictionaryData;
import com.gdctjt.core.utils.Util;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 实验室信息管理 Service
 * @author leiyunhong
 * @date 2023-02-20 11:44:32
 */
@Service
@RequiredArgsConstructor
public class ChannelService extends BackService<Channel> implements IChannelService
{
    private final ChannelRepository channelRepository;
    @Override
    public Page<Channel> listJson(String parentDeviceID,String name, String online, Pageable pageable)
    {
        return channelRepository.findByParentDeviceIDAndNameAndOnlineAndDelFlag(parentDeviceID,name, online, Constant.operate.YES, pageable);
    }
}
