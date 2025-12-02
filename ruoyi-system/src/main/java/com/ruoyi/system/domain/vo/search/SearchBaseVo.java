package com.ruoyi.system.domain.vo.search;

public class SearchBaseVo {

    private Integer pageNum = 1;
    private Integer pageSize = 10;

    private String releaseStartTime;
    private String releaseEndTime;

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public String getReleaseStartTime() {
        return releaseStartTime;
    }

    public void setReleaseStartTime(String releaseStartTime) {
        this.releaseStartTime = releaseStartTime;
    }

    public String getReleaseEndTime() {
        return releaseEndTime;
    }

    public void setReleaseEndTime(String releaseEndTime) {
        this.releaseEndTime = releaseEndTime;
    }
}
