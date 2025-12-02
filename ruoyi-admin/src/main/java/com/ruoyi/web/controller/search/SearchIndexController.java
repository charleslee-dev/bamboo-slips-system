package com.ruoyi.web.controller.search;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.service.IndexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/search/index")
public class SearchIndexController {

    @Autowired
    private IndexService indexService;

    @GetMapping("/bambooSlipsCount")
    public AjaxResult bambooSlipsCount() {
        return indexService.bambooSlipsCount();
    }

    @GetMapping("/totalNum")
    public AjaxResult totalNum() {
        return indexService.totalNumRelease();
    }

    @GetMapping("/searchTotal")
    public AjaxResult searchTotal() {
        return indexService.searchTotal();
    }

}
