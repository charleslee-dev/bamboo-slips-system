package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

import java.util.List;

public class BambooSlipsResVo {

    private Long id;

    private String code;

    private String url;

    private String generalCalledId;

    private String generalCalledDesc;

    public String getGeneralCalledId() {
        return generalCalledId;
    }

    public void setGeneralCalledId(String generalCalledId) {
        this.generalCalledId = generalCalledId;
        this.generalCalledDesc = DictUtils.getDictLabel("bamboo_slips_general_called", generalCalledId);
    }

    public String getGeneralCalledDesc() {
        return generalCalledDesc;
    }

    public void setGeneralCalledDesc(String generalCalledDesc) {
        this.generalCalledDesc = generalCalledDesc;
    }

    private List<BambooSlipsAnnotationVo> annotations;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public List<BambooSlipsAnnotationVo> getAnnotations() {
        return annotations;
    }

    public void setAnnotations(List<BambooSlipsAnnotationVo> annotations) {
        this.annotations = annotations;
    }
}
