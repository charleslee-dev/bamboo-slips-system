package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.SysEndUserPointsRecord;

import java.util.List;

public interface SearchPointsService {
    AjaxResult sign();

    List<SysEndUserPointsRecord> list();
}
