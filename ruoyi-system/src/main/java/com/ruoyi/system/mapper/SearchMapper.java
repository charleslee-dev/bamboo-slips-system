package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.vo.search.*;

import java.util.List;

public interface SearchMapper {
    List<BambooSlipsResVo> bambooSlips(BambooSlipsQueryVo vo);

    BambooSlipsInfoVo info(Long id);

    List<BambooSlipsImageVo> getBambooSlipsUrls(Long id);

    String getFaceImgUrl(Long id);

    List<CharacterPatternResVo> characterPattern(CharacterPatternQueryVo vo);

    CharacterPatternInfoVo characterPatternInfo(Long id);

    List<ElectronicRecordInfoResVo> electronicRecordInfoQuery(ElectronicRecordInfoQueryVo vo);

    ElectronicRecordInfoInfoVo electronicRecordInfo(Long id);

    List<LiteratureResourceResVo> literatureResourceQuery(LiteratureResourceQueryVo vo);

    LiteratureResourceInfoVo literatureResourceInfo(Long id);

    List<ExpertInfoResVo> expertInfoQuery(ExpertInfoQueryVo vo);

    ExpertInfoInfoVo expertInfo(Long id);

    BambooSlipsInfoVo infoByCode(String code);

    List<BambooSlipsAnnotationVo> getAnnotations(Long id);

    List<CharacterPatternInfoVo> bambooSlipsImageMark(Long imgId);

    List<QuestionListVo> questionList(QuestionListVo vo);
}
