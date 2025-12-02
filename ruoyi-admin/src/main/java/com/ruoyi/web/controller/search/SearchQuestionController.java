package com.ruoyi.web.controller.search;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.vo.search.QuestionListVo;
import com.ruoyi.system.domain.vo.search.QuestionVo;
import com.ruoyi.system.domain.vo.search.SearchBaseVo;
import com.ruoyi.system.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search/question")
public class SearchQuestionController extends BaseController {

    @Autowired
    private SearchService searchService;

    @PostMapping("/submit")
    public AjaxResult submit(@RequestBody QuestionVo questionVo) {
        return searchService.submitQuestion(questionVo);
    }

    @GetMapping("/list")
    public TableDataInfo list(QuestionListVo vo){
        startPage(vo.getPageNum(), vo.getPageSize());
        List<QuestionListVo> list = searchService.questionList(vo);
        return getDataTable(list);
    }

}
