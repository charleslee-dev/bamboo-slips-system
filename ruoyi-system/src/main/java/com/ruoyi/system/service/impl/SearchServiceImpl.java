package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysUserQuestion;
import com.ruoyi.system.domain.vo.search.*;
import com.ruoyi.system.mapper.IndexMapper;
import com.ruoyi.system.mapper.SearchMapper;
import com.ruoyi.system.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class SearchServiceImpl implements SearchService {

    @Autowired
    private IndexMapper indexMapper;
    @Autowired
    private SearchMapper searchMapper;
    @Autowired
    private SysUserQuestionServiceImpl sysUserQuestionService;


    @Override
    public AjaxResult getBambooSlipsGeneralCalledInfo() {
        List<SysDictData> dicts = DictUtils.getDictCache("bamboo_slips_general_called");
        List<BambooSlipsListVo> list = new ArrayList<>();
        if (dicts != null) {
            dicts.forEach(dict -> {
                BambooSlipsListVo bambooSlipsListVo = new BambooSlipsListVo();
                bambooSlipsListVo.setGeneralCalledId(dict.getDictValue());
                bambooSlipsListVo.setGeneralCalledName(dict.getDictLabel());
                Integer count = indexMapper.getBambooSlipsCountByGeneralCalled(dict.getDictValue());
                bambooSlipsListVo.setBambooSlipsCount(count);
                list.add(bambooSlipsListVo);
            });
        }
        return AjaxResult.success(list);
    }

    @Override
    public List<BambooSlipsResVo> bambooSlips(BambooSlipsQueryVo vo, String urlPrefix) {
        if (StringUtils.isNotEmpty(vo.getLengthScope())) {
            vo.setLengthScopeStart(vo.getLengthScope().split(",")[0]);
            vo.setLengthScopeEnd(vo.getLengthScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getWidthScope())) {
            vo.setWidthScopeStart(vo.getWidthScope().split(",")[0]);
            vo.setWidthScopeEnd(vo.getWidthScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getWeightScope())) {
            vo.setWeightScopeStart(vo.getWeightScope().split(",")[0]);
            vo.setWeightScopeEnd(vo.getWeightScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getPathScope())) {
            vo.setPathScopeStart(vo.getPathScope().split(",")[0]);
            vo.setPathScopeEnd(vo.getPathScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getThicknessScope())) {
            vo.setThicknessScopeStart(vo.getThicknessScope().split(",")[0]);
            vo.setThicknessScopeEnd(vo.getThicknessScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getLongitudeScope())) {
            vo.setLongitudeScopeStart(vo.getLongitudeScope().split(",")[0]);
            vo.setLongitudeScopeEnd(vo.getLongitudeScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getLatitudeScope())) {
            vo.setLatitudeScopeStart(vo.getLatitudeScope().split(",")[0]);
            vo.setLatitudeScopeEnd(vo.getLatitudeScope().split(",")[1]);
        }
        List<BambooSlipsResVo> list = searchMapper.bambooSlips(vo);
        list.forEach(l -> {
            String url = searchMapper.getFaceImgUrl(l.getId());
            if (StringUtils.isNotEmpty(url)) {
                l.setUrl(urlPrefix + url);
            }
        });
        return list;
    }

    @Override
    public AjaxResult bambooSlipsInfo(Long id, String code, String urlPrefix) {
        BambooSlipsInfoVo info;
        if (id != null) {
            info = searchMapper.info(id);
        } else {
            info = searchMapper.infoByCode(code);
        }
        if (Objects.isNull(info)) {
            return AjaxResult.error("未找到相關簡牘信息");
        }
        List<BambooSlipsImageVo> urlList = searchMapper.getBambooSlipsUrls(info.getId());
        urlList.forEach(url -> {
            url.setUrl(urlPrefix + url.getUrl());
        });
        List<BambooSlipsAnnotationVo> annotations = searchMapper.getAnnotations(info.getId());
        info.setAnnotations(annotations);
        info.setUrlList(urlList);
        return AjaxResult.success(info);
    }

    @Override
    public List<CharacterPatternResVo> characterPatternQuery(CharacterPatternQueryVo vo, String url) {
        List<CharacterPatternResVo> list = searchMapper.characterPattern(vo);
        list.forEach(l -> {
            if (StringUtils.isNotEmpty(l.getImage())) {
                l.setImage(url + l.getImage());
            }
        });
        return list;
    }

    @Override
    public AjaxResult characterPatternInfo(Long id, String url) {
        CharacterPatternInfoVo info = searchMapper.characterPatternInfo(id);
        if (Objects.isNull(info)) {
            return AjaxResult.error("未找到相關字形信息");
        }
        if (StringUtils.isNotEmpty(info.getImage())) {
            info.setImage(url + info.getImage());
        }
        return AjaxResult.success(info);
    }

    @Override
    public List<ElectronicRecordInfoResVo> electronicRecordInfoQuery(ElectronicRecordInfoQueryVo vo, String url) {
        if (StringUtils.isNotEmpty(vo.getPaginationScope())) {
            vo.setPaginationScopeStart(vo.getPaginationScope().split(",")[0]);
            vo.setPaginationScopeEnd(vo.getPaginationScope().split(",")[1]);
        }
        List<ElectronicRecordInfoResVo> list = searchMapper.electronicRecordInfoQuery(vo);
        list.forEach(l -> {
            if (StringUtils.isNotEmpty(l.getCoverImage())) {
                l.setCoverImage(url + l.getCoverImage());
            }
        });
        return list;
    }

    @Override
    public AjaxResult electronicRecordInfo(Long id, String url) {
        ElectronicRecordInfoInfoVo info = searchMapper.electronicRecordInfo(id);
        if (Objects.isNull(info)) {
            return AjaxResult.error("未找到相關著作信息");
        }
        if (StringUtils.isNotEmpty(info.getCoverImage())) {
            info.setCoverImage(url + info.getCoverImage());
        }
        if (StringUtils.isNotEmpty(info.getElectronicVersion())) {
            info.setElectronicVersion(url + info.getElectronicVersion());
        }
        if (info.getDownloadFlag().equals("0")) {
            info.setElectronicVersion(null);
        }
        return AjaxResult.success(info);
    }

    @Override
    public List<LiteratureResourceResVo> literatureResourceQuery(LiteratureResourceQueryVo vo, String url) {
        if (StringUtils.isNotEmpty(vo.getPageNumberScope())) {
            vo.setPageNumberScopeStart(vo.getPageNumberScope().split(",")[0]);
            vo.setPageNumberScopeEnd(vo.getPageNumberScope().split(",")[1]);
        }
        if (StringUtils.isNotEmpty(vo.getPaginationScope())) {
            vo.setPaginationScopeStart(vo.getPaginationScope().split(",")[0]);
            vo.setPaginationScopeEnd(vo.getPaginationScope().split(",")[1]);
        }
        List<LiteratureResourceResVo> list = searchMapper.literatureResourceQuery(vo);
        list.forEach(l -> {
            if (StringUtils.isNotEmpty(l.getAnnex())) {
                l.setAnnex(url + l.getAnnex());
            }
        });
        return list;
    }

    @Override
    public AjaxResult literatureResourceInfo(Long id, String url) {
        LiteratureResourceInfoVo info = searchMapper.literatureResourceInfo(id);
        if (Objects.isNull(info)) {
            return AjaxResult.error("未找到相關文獻信息");
        }
        info.setAnnex(url + info.getAnnex());
        return AjaxResult.success(info);
    }

    @Override
    public List<ExpertInfoResVo> expertInfoQuery(ExpertInfoQueryVo vo, String url) {
        List<ExpertInfoResVo> list = searchMapper.expertInfoQuery(vo);
        list.forEach(l -> {
            if (StringUtils.isNotEmpty(l.getPhoto())) {
                l.setPhoto(url + l.getPhoto());
            }
        });
        return list;
    }

    @Override
    public AjaxResult expertInfo(Long id, String url) {
        ExpertInfoInfoVo info = searchMapper.expertInfo(id);
        if (Objects.isNull(info)) {
            return AjaxResult.error("未找到相關專家信息");
        }
        if (StringUtils.isNotEmpty(info.getPhoto())) {
            info.setPhoto(url + info.getPhoto());
        }
        return AjaxResult.success(info);
    }

    @Override
    public AjaxResult bambooSlipsImageMark(Long imgId) {
        List<CharacterPatternInfoVo> list = searchMapper.bambooSlipsImageMark(imgId);
        return AjaxResult.success(list);
    }

    @Override
    public List<BambooSlipsAnnotationVo> getAnnotations(Long id) {
        return searchMapper.getAnnotations(id);
    }

    @Override
    public AjaxResult submitQuestion(QuestionVo questionVo) {
        SysUserQuestion sysUserQuestion = new SysUserQuestion();
        sysUserQuestion.setEndUserId(SecurityUtils.getUserId());
        sysUserQuestion.setType(questionVo.getType());
        sysUserQuestion.setDescription(questionVo.getDescription());
        sysUserQuestionService.insertSysUserQuestion(sysUserQuestion);
        return AjaxResult.success();
    }

    @Override
    public List<QuestionListVo> questionList(QuestionListVo vo) {
        vo.setEndUserId(SecurityUtils.getUserId());
        return searchMapper.questionList(vo);
    }
}
