package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.vo.search.*;

import java.util.List;

public interface SearchService {
    AjaxResult getBambooSlipsGeneralCalledInfo();

    List<BambooSlipsResVo> bambooSlips(BambooSlipsQueryVo vo, String urlPrefix);

    AjaxResult bambooSlipsInfo(Long id, String code, String urlPrefix);

    List<CharacterPatternResVo> characterPatternQuery(CharacterPatternQueryVo vo, String url);

    AjaxResult characterPatternInfo(Long id, String url);

    List<ElectronicRecordInfoResVo> electronicRecordInfoQuery(ElectronicRecordInfoQueryVo vo, String url);

    AjaxResult electronicRecordInfo(Long id, String url);

    List<LiteratureResourceResVo> literatureResourceQuery(LiteratureResourceQueryVo vo, String url);

    AjaxResult literatureResourceInfo(Long id, String url);

    List<ExpertInfoResVo> expertInfoQuery(ExpertInfoQueryVo vo, String url);

    AjaxResult expertInfo(Long id, String url);

    AjaxResult bambooSlipsImageMark(Long imgId);

    List<BambooSlipsAnnotationVo> getAnnotations(Long id);

    AjaxResult submitQuestion(QuestionVo questionVo);

    List<QuestionListVo> questionList(QuestionListVo vo);
}
