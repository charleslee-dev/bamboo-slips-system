package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

public class LiteratureResourceInfoVo {
    private String name;
    private String author;
    private String authorUnit;
    private String publishDate;
    private String excerpt;
    private String keyWord;
    private String funded;
    private String topic;
    private String album;
    private String specialTopic;
    private String pagination;
    private String pageNumber;
    private String categoryNumber;
    private String size;
    private String typeId;
    private String typeDesc;
    private String additionalFields1;
    private String additionalFields2;
    private String additionalFields3;
    private String annex;
    private String releaseTime;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthorUnit() {
        return authorUnit;
    }

    public void setAuthorUnit(String authorUnit) {
        this.authorUnit = authorUnit;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    public String getExcerpt() {
        return excerpt;
    }

    public void setExcerpt(String excerpt) {
        this.excerpt = excerpt;
    }

    public String getKeyWord() {
        return keyWord;
    }

    public void setKeyWord(String keyWord) {
        this.keyWord = keyWord;
    }

    public String getFunded() {
        return funded;
    }

    public void setFunded(String funded) {
        this.funded = funded;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getSpecialTopic() {
        return specialTopic;
    }

    public void setSpecialTopic(String specialTopic) {
        this.specialTopic = specialTopic;
    }

    public String getPagination() {
        return pagination;
    }

    public void setPagination(String pagination) {
        this.pagination = pagination;
    }

    public String getPageNumber() {
        return pageNumber;
    }

    public void setPageNumber(String pageNumber) {
        this.pageNumber = pageNumber;
    }

    public String getCategoryNumber() {
        return categoryNumber;
    }

    public void setCategoryNumber(String categoryNumber) {
        this.categoryNumber = categoryNumber;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
        this.typeDesc = DictUtils.getDictLabel("literature_resource_type", typeId);
    }

    public String getTypeDesc() {
        return typeDesc;
    }

    public void setTypeDesc(String typeDesc) {
        this.typeDesc = typeDesc;
    }

    public String getAdditionalFields1() {
        return additionalFields1;
    }

    public void setAdditionalFields1(String additionalFields1) {
        this.additionalFields1 = additionalFields1;
    }

    public String getAdditionalFields2() {
        return additionalFields2;
    }

    public void setAdditionalFields2(String additionalFields2) {
        this.additionalFields2 = additionalFields2;
    }

    public String getAdditionalFields3() {
        return additionalFields3;
    }

    public void setAdditionalFields3(String additionalFields3) {
        this.additionalFields3 = additionalFields3;
    }

    public String getAnnex() {
        return annex;
    }

    public void setAnnex(String annex) {
        this.annex = annex;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }
}
