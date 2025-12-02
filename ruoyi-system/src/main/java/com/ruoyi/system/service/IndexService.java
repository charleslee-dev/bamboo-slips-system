package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.AjaxResult;

public interface IndexService {
    AjaxResult totalNum();

    AjaxResult bambooSlipsCount();

    AjaxResult searchCount();

    AjaxResult totalNumRelease();

    AjaxResult searchTotal();
}
