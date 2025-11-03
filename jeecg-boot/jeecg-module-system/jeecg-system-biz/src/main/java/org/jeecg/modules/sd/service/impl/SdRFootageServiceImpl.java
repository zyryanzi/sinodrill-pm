package org.jeecg.modules.sd.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.sd.entity.SdRFootage;
import org.jeecg.modules.sd.mapper.SdRFootageMapper;
import org.jeecg.modules.sd.service.ISdRFootageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @Description: 进尺表
 * @Author: jeecg-boot
 * @Date: 2025-10-16
 * @Version: V1.0
 */
@Service
public class SdRFootageServiceImpl extends ServiceImpl<SdRFootageMapper, SdRFootage> implements ISdRFootageService {

    @Autowired
    private SdRFootageMapper sdRFootageMapper;

    @Override
    public Page<SdRFootage> listHoleName(Page<SdRFootage> page, Long projId, Long rigId) {
        LambdaQueryWrapper<SdRFootage> wrapper = new LambdaQueryWrapper<>();
        if (Objects.nonNull(projId)) {
            wrapper.eq(SdRFootage::getProjId, projId);
        }
        if (Objects.nonNull(rigId)) {
            wrapper.eq(SdRFootage::getRigId, rigId);
        }
        return sdRFootageMapper.selectPage(page, wrapper
                .select(SdRFootage::getHoleNo, SdRFootage::getProjId, SdRFootage::getRigId)
                .groupBy(Arrays.asList(SdRFootage::getHoleNo, SdRFootage::getProjId, SdRFootage::getRigId))
                .eq(SdRFootage::getStatus, "1"));
    }
}
