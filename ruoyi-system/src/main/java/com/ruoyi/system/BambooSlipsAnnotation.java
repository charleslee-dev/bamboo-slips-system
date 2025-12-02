package com.ruoyi.system;

import com.ruoyi.common.core.domain.BaseEntity;

public class BambooSlipsAnnotation{

    private Long bambooSlipsId;

    private String title;

    private String annotation;

    public Long getBambooSlipsId() {
        return bambooSlipsId;
    }

    public void setBambooSlipsId(Long bambooSlipsId) {
        this.bambooSlipsId = bambooSlipsId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAnnotation() {
        return annotation;
    }

    public void setAnnotation(String annotation) {
        this.annotation = annotation;
    }
}
