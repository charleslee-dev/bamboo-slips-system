package com.ruoyi.web.controller.index;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.service.IndexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/index")
public class IndexController {

    @Autowired
    private IndexService indexService;


    @GetMapping("/totalNum")
    public AjaxResult totalNum() {
        return indexService.totalNum();
    }

    @GetMapping("/bambooSlipsCount")
    public AjaxResult bambooSlipsCount() {
        return indexService.bambooSlipsCount();
    }

    @GetMapping("/searchCount")
    public AjaxResult searchCount() {
        return indexService.searchCount();
    }

}
