package com.ruoyi.system.domain;

public class SysEndUserPointsRecord {

    private Long id;

    private Long endUserId;

    private String type;

    private String optType;

    private Integer optPoints;

    private Integer restPoints;

    private String createTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEndUserId() {
        return endUserId;
    }

    public void setEndUserId(Long endUserId) {
        this.endUserId = endUserId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getOptType() {
        return optType;
    }

    public void setOptType(String optType) {
        this.optType = optType;
    }

    public Integer getOptPoints() {
        return optPoints;
    }

    public void setOptPoints(Integer optPoints) {
        this.optPoints = optPoints;
    }

    public Integer getRestPoints() {
        return restPoints;
    }

    public void setRestPoints(Integer restPoints) {
        this.restPoints = restPoints;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
