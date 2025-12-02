package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

public class ElectronicRecordInfoInfoVo {

    private String bookName;
    private String seriesBookName;
    private String isbn;
    private String author;
    private String publishingHouse;
    private String publishingDate;
    private String pagination;
    private String generalCalledId;
    private String generalCalledDesc;
    private String categoryId;
    private String categoryDesc;
    private String themeWord;
    private String classifyNumber;
    private String subjectCode;
    private String excerpt;
    private String coverImage;
    private String downloadFlag;
    private String electronicVersion;
    private String releaseTime;

    public String getDownloadFlag() {
        return downloadFlag;
    }

    public void setDownloadFlag(String downloadFlag) {
        this.downloadFlag = downloadFlag;
    }

    public String getGeneralCalledDesc() {
        return generalCalledDesc;
    }

    public void setGeneralCalledDesc(String generalCalledDesc) {
        this.generalCalledDesc = generalCalledDesc;
    }

    public String getCategoryDesc() {
        return categoryDesc;
    }

    public void setCategoryDesc(String categoryDesc) {
        this.categoryDesc = categoryDesc;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public String getSeriesBookName() {
        return seriesBookName;
    }

    public void setSeriesBookName(String seriesBookName) {
        this.seriesBookName = seriesBookName;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublishingHouse() {
        return publishingHouse;
    }

    public void setPublishingHouse(String publishingHouse) {
        this.publishingHouse = publishingHouse;
    }

    public String getPublishingDate() {
        return publishingDate;
    }

    public void setPublishingDate(String publishingDate) {
        this.publishingDate = publishingDate;
    }

    public String getPagination() {
        return pagination;
    }

    public void setPagination(String pagination) {
        this.pagination = pagination;
    }

    public String getGeneralCalledId() {
        return generalCalledId;
    }

    public void setGeneralCalledId(String generalCalledId) {
        this.generalCalledId = generalCalledId;
        this.generalCalledDesc = DictUtils.getDictLabel("bamboo_slips_general_called", this.generalCalledId);
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
        this.categoryDesc = DictUtils.getDictLabel("electronic_record_category", this.categoryId);
    }

    public String getThemeWord() {
        return themeWord;
    }

    public void setThemeWord(String themeWord) {
        this.themeWord = themeWord;
    }

    public String getClassifyNumber() {
        return classifyNumber;
    }

    public void setClassifyNumber(String classifyNumber) {
        this.classifyNumber = classifyNumber;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public void setSubjectCode(String subjectCode) {
        this.subjectCode = subjectCode;
    }

    public String getExcerpt() {
        return excerpt;
    }

    public void setExcerpt(String excerpt) {
        this.excerpt = excerpt;
    }

    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public String getElectronicVersion() {
        return electronicVersion;
    }

    public void setElectronicVersion(String electronicVersion) {
        this.electronicVersion = electronicVersion;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }
}
