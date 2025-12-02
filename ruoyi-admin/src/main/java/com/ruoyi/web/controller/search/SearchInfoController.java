package com.ruoyi.web.controller.search;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.service.ISysDictTypeService;
import com.ruoyi.system.service.IndexService;
import com.ruoyi.system.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search/info")
public class SearchInfoController {

    @Autowired
    private SearchService searchService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 简牍详情
     *
     * @param id
     * @return
     */
    @GetMapping("/bambooSlips")
    public AjaxResult bambooSlipsInfo(@RequestParam(required = false) Long id,
                                      @RequestParam(required = false) String code) {
        return searchService.bambooSlipsInfo(id, code, serverConfig.getUrl());
    }

    /**
     * 文字字形详情
     *
     * @param id
     * @return
     */
    @GetMapping("/characterPattern/{id}")
    public AjaxResult characterPatternInfo(@PathVariable Long id) {
        return searchService.characterPatternInfo(id, serverConfig.getUrl());
    }

    /**
     * 电子著录详情
     *
     * @param id
     * @return
     */
    @GetMapping("/electronicRecordInfo/{id}")
    public AjaxResult electronicRecordInfo(@PathVariable Long id) {
        return searchService.electronicRecordInfo(id, serverConfig.getUrl());
    }

    /**
     * 文献资源详情
     *
     * @param id
     * @return
     */
    @GetMapping("/literatureResource/{id}")
    public AjaxResult literatureResourceInfo(@PathVariable Long id) {
        return searchService.literatureResourceInfo(id, serverConfig.getUrl());
    }

    /**
     * 专家信息详情
     *
     * @param id
     * @return
     */
    @GetMapping("/expertInfo/{id}")
    public AjaxResult expertInfo(@PathVariable Long id) {
        return searchService.expertInfo(id, serverConfig.getUrl());
    }

    /**
     * 查询简牍影像标注
     * @param bambooSlipsCode
     * @param direction
     * @param type
     * @return
     */
    @GetMapping("/bambooSlipsImageMark/{imgId}")
    public AjaxResult bambooSlipsImageMark(@PathVariable Long imgId) {
        return searchService.bambooSlipsImageMark(imgId);
    }

}
