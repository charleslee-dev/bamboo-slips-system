package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

import java.util.Date;

public class ElectronicRecordInfoExcelVo {

    @Excel (name = "*書名")
    private String bookName;

    @Excel (name = "叢書名")
    private String seriesBookName;

    @Excel (name = "*ISBN")
    private String isbn;

    @Excel (name = "*作者")
    private String author;

    @Excel (name = "*出版社")
    private String publishingHouse;

    @Excel (name = "*版次")
    private Date publishingDate;

    @Excel (name = "簡牘通稱", dictCombo = "bamboo_slips_general_called")
    private String generalCalledId;

    @Excel (name = "*分類", dictCombo = "electronic_record_category")
    private String categoryId;

    @Excel (name = "*頁碼")
    private String pagination;

    @Excel (name = "主題詞")
    private String themeWord;

    @Excel (name = "中圖分類號")
    private String classifyNumber;

    @Excel (name = "學科編號")
    private String subjectCode;

    @Excel (name = "摘要")
    private String excerpt;

    @Excel (name = "*封面", prompt = "請將圖片放置在對應單元格內")
    private String coverImage;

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

    public Date getPublishingDate() {
        return publishingDate;
    }

    public void setPublishingDate(Date publishingDate) {
        this.publishingDate = publishingDate;
    }

    public String getPagination() {
        return pagination;
    }

    public void setPagination(String pagination) {
        this.pagination = pagination;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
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

    public String getGeneralCalledId() {
        return generalCalledId;
    }

    public void setGeneralCalledId(String generalCalledId) {
        this.generalCalledId = generalCalledId;
    }
}

