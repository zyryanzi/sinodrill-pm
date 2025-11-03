package org.jeecg.modules.sd.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.jeecg.modules.sd.entity.SdRFootage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @Description: 进尺表
 * @Author: jeecg-boot
 * @Date:   2025-10-16
 * @Version: V1.0
 */
public interface ISdRFootageService extends IService<SdRFootage> {

    /**
     * 获取孔名
     *
     * @param page
     * @param projId
     * @param rigId
     * @return
     */
    Page<SdRFootage> listHoleName(Page<SdRFootage> page, Long projId, Long rigId);
}
