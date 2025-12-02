package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;

import java.util.Date;

public class LiteratureResourceExcelVo {

    @Excel (name = "*題名")
    private String name;

    /** 作者 */
    @Excel(name = "*作者")
    private String author;

    /** 作者單位 */
    @Excel(name = "*作者單位")
    private String authorUnit;

    /** 來源 */
    @Excel(name = "*來源")
    private String source;

    /** 發表時間 */
    @JsonFormat (pattern = "yyyy-MM-dd")
    @Excel(name = "*發表時間", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishDate;

    /** 摘要 */
    @Excel(name = "*摘要")
    private String excerpt;

    /** 關鍵詞 */
    @Excel(name = "*關鍵詞")
    private String keyWord;

    /** 基金資助 */
    @Excel(name = "基金資助")
    private String funded;

    /** 主題 */
    @Excel(name = "主題")
    private String topic;

    /** 專輯 */
    @Excel(name = "專輯")
    private String album;

    /** 專題 */
    @Excel(name = "專題")
    private String specialTopic;

    /** 頁碼 */
    @Excel(name = "頁碼")
    private String pagination;

    /** 頁數 */
    @Excel(name = "頁數")
    private String pageNumber;

    /** 分類號 */
    @Excel(name = "*分類號")
    private String categoryNumber;

    /** 大小 */
    @Excel(name = "大小")
    private String size;

    /** 文獻類別 */
    @Excel(name = "*文獻類別", dictCombo = "literature_resource_type")
    private String typeId;

    @Excel(name = "原文附件")
    private String annex;

    /** 附加字段1 */
    @Excel(name = "附加字段1")
    private String additionalFields1;

    /** 附加字段2 */
    @Excel(name = "附加字段2")
    private String additionalFields2;

    /** 附加字段3 */
    @Excel(name = "附加字段3")
    private String additionalFields3;

    public String getAnnex() {
        return annex;
    }

    public void setAnnex(String annex) {
        this.annex = annex;
    }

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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Date getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(Date publishDate) {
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
}
