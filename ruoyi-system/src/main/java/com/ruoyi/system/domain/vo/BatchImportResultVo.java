package com.ruoyi.system.domain.vo;

import com.ruoyi.system.domain.CharacterPattern;

import java.util.ArrayList;
import java.util.List;

public class BatchImportResultVo {

    private List<BatchImportResultFailDataVo> failData = new ArrayList<>();

    private List<Object> successData = new ArrayList<>();


    public List<BatchImportResultFailDataVo> getFailData() {
        return failData;
    }

    public void setFailData(List<BatchImportResultFailDataVo> failData) {
        this.failData = failData;
    }

    public List<Object> getSuccessData() {
        return successData;
    }

    public void setSuccessData(List<Object> successData) {
        this.successData = successData;
    }
}
