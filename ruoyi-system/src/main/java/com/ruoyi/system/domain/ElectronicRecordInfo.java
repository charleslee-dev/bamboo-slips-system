package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 电子著作信息錄入對象 electronic_record_info
 *
 * @author Charles Lee
 * @date 2023-06-12
 */
public class ElectronicRecordInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主鍵 */
    private Long id;

    /** 書名 */
    @Excel(name = "書名")
    private String bookName;

    /** 叢書名 */
    @Excel(name = "叢書名")
    private String seriesBookName;

    /** ISBN */
    @Excel(name = "ISBN")
    private String isbn;

    /** 作者 */
    @Excel(name = "作者")
    private String author;

    /** 出版社 */
    @Excel(name = "出版社")
    private String publishingHouse;

    /** 版次 */
    @Excel(name = "版次")
    private String publishingDate;

    /** 頁碼 */
    @Excel(name = "頁碼")
    private String pagination;

    @Excel(name = "簡牘通稱", dictType = "bamboo_slips_general_called")
    private String generalCalledId;

    /** 分類ID */
    @Excel(name = "分類", dictType = "electronic_record_category")
    private String categoryId;

    /** 主題詞 */
    @Excel(name = "主題詞")
    private String themeWord;

    /** 中圖分類號 */
    @Excel(name = "中圖分類號")
    private String classifyNumber;

    /** 學科編號 */
    @Excel(name = "學科編號")
    private String subjectCode;

    /** 摘要 */
    @Excel(name = "摘要")
    private String excerpt;

    /** 封面 */
    @Excel(name = "封面", cellType = Excel.ColumnType.IMAGE)
    private String coverImage;

    @Excel(name = "是否可下载")
    private String downloadFlag;

    /** 电子版 */
    @Excel(name = "电子版")
    private String electronicVersion;

    /** 狀態 */
    @Excel(name = "狀態", dictType = "sys_audit_status")
    private Integer status;

    /** 審核人 */
    @Excel(name = "審核人")
    private String auditBy;

    /** 審核時間 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "審核時間", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 發布人 */
    @Excel(name = "發布人")
    private String releaseBy;

    /** 發布時間 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "發布時間", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date releaseTime;

    private String statusScope;

    public String getDownloadFlag() {
        return downloadFlag;
    }

    public void setDownloadFlag(String downloadFlag) {
        this.downloadFlag = downloadFlag;
    }

    public String getStatusScope() {
        return statusScope;
    }

    public void setStatusScope(String statusScope) {
        this.statusScope = statusScope;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setBookName(String bookName)
    {
        this.bookName = bookName;
    }

    public String getBookName()
    {
        return bookName;
    }
    public void setSeriesBookName(String seriesBookName)
    {
        this.seriesBookName = seriesBookName;
    }

    public String getSeriesBookName()
    {
        return seriesBookName;
    }
    public void setIsbn(String isbn)
    {
        this.isbn = isbn;
    }

    public String getIsbn()
    {
        return isbn;
    }
    public void setAuthor(String author)
    {
        this.author = author;
    }

    public String getAuthor()
    {
        return author;
    }
    public void setPublishingHouse(String publishingHouse)
    {
        this.publishingHouse = publishingHouse;
    }

    public String getPublishingHouse()
    {
        return publishingHouse;
    }
    public void setPublishingDate(String publishingDate)
    {
        this.publishingDate = publishingDate;
    }

    public String getPublishingDate()
    {
        return publishingDate;
    }
    public void setPagination(String pagination)
    {
        this.pagination = pagination;
    }

    public String getPagination()
    {
        return pagination;
    }
    public void setCategoryId(String categoryId)
    {
        this.categoryId = categoryId;
    }

    public String getCategoryId()
    {
        return categoryId;
    }
    public void setThemeWord(String themeWord)
    {
        this.themeWord = themeWord;
    }

    public String getThemeWord()
    {
        return themeWord;
    }
    public void setClassifyNumber(String classifyNumber)
    {
        this.classifyNumber = classifyNumber;
    }

    public String getClassifyNumber()
    {
        return classifyNumber;
    }
    public void setSubjectCode(String subjectCode)
    {
        this.subjectCode = subjectCode;
    }

    public String getSubjectCode()
    {
        return subjectCode;
    }
    public void setExcerpt(String excerpt)
    {
        this.excerpt = excerpt;
    }

    public String getExcerpt()
    {
        return excerpt;
    }
    public void setCoverImage(String coverImage)
    {
        this.coverImage = coverImage;
    }

    public String getCoverImage()
    {
        return coverImage;
    }
    public void setElectronicVersion(String electronicVersion)
    {
        this.electronicVersion = electronicVersion;
    }

    public String getElectronicVersion()
    {
        return electronicVersion;
    }
    public void setStatus(Integer status)
    {
        this.status = status;
    }

    public Integer getStatus()
    {
        return status;
    }
    public void setAuditBy(String auditBy)
    {
        this.auditBy = auditBy;
    }

    public String getAuditBy()
    {
        return auditBy;
    }
    public void setAuditTime(Date auditTime)
    {
        this.auditTime = auditTime;
    }

    public Date getAuditTime()
    {
        return auditTime;
    }
    public void setReleaseBy(String releaseBy)
    {
        this.releaseBy = releaseBy;
    }

    public String getReleaseBy()
    {
        return releaseBy;
    }
    public void setReleaseTime(Date releaseTime)
    {
        this.releaseTime = releaseTime;
    }

    public Date getReleaseTime()
    {
        return releaseTime;
    }

    public String getGeneralCalledId() {
        return generalCalledId;
    }

    public void setGeneralCalledId(String generalCalledId) {
        this.generalCalledId = generalCalledId;
    }
}
