package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文献资源对象 literature_resource
 *
 * @author Charles Lee
 * @date 2023-06-13
 */
public class LiteratureResource extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 题名 */
    @Excel(name = "题名")
    private String name;

    /** 作者 */
    @Excel(name = "作者")
    private String author;

    /** 作者单位 */
    @Excel(name = "作者单位")
    private String authorUnit;

    /** 来源 */
    @Excel(name = "来源")
    private String source;

    /** 发表时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发表时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date publishDate;

    /** 摘要 */
    @Excel(name = "摘要")
    private String excerpt;

    /** 关键词 */
    @Excel(name = "关键词")
    private String keyWord;

    /** 基金资助 */
    @Excel(name = "基金资助")
    private String funded;

    /** 主题 */
    @Excel(name = "主题")
    private String topic;

    /** 专辑 */
    @Excel(name = "专辑")
    private String album;

    /** 专题 */
    @Excel(name = "专题")
    private String specialTopic;

    /** 页码 */
    @Excel(name = "页码")
    private String pagination;

    /** 页数 */
    @Excel(name = "页数")
    private String pageNumber;

    /** 分类号 */
    @Excel(name = "分类号")
    private String categoryNumber;

    /** 大小 */
    @Excel(name = "大小")
    private String size;

    /** 文献类别 */
    @Excel(name = "文献类别", dictType = "literature_resource_type")
    private String typeId;

    /** 附件 */
    @Excel(name = "附件")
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

    /** 状态 */
    @Excel(name = "状态", dictType = "sys_audit_status")
    private Integer status;

    @Excel(name = "是否投稿")
    private String contributeFlag;

    @Excel(name = "投稿人")
    private Long contributeBy;

    @Excel(name = "投稿人")
    private String contributeByName;

    /** 审核人 */
    @Excel(name = "审核人")
    private String auditBy;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /** 发布人 */
    @Excel(name = "发布人")
    private String releaseBy;

    /** 发布时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date releaseTime;
    private String statusScope;

    public String getContributeByName() {
        return contributeByName;
    }

    public void setContributeByName(String contributeByName) {
        this.contributeByName = contributeByName;
    }

    public String getContributeFlag() {
        return contributeFlag;
    }

    public void setContributeFlag(String contributeFlag) {
        this.contributeFlag = contributeFlag;
    }

    public Long getContributeBy() {
        return contributeBy;
    }

    public void setContributeBy(Long contributeBy) {
        this.contributeBy = contributeBy;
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
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setAuthor(String author)
    {
        this.author = author;
    }

    public String getAuthor()
    {
        return author;
    }
    public void setAuthorUnit(String authorUnit)
    {
        this.authorUnit = authorUnit;
    }

    public String getAuthorUnit()
    {
        return authorUnit;
    }
    public void setSource(String source)
    {
        this.source = source;
    }

    public String getSource()
    {
        return source;
    }
    public void setPublishDate(Date publishDate)
    {
        this.publishDate = publishDate;
    }

    public Date getPublishDate()
    {
        return publishDate;
    }
    public void setExcerpt(String excerpt)
    {
        this.excerpt = excerpt;
    }

    public String getExcerpt()
    {
        return excerpt;
    }
    public void setKeyWord(String keyWord)
    {
        this.keyWord = keyWord;
    }

    public String getKeyWord()
    {
        return keyWord;
    }
    public void setFunded(String funded)
    {
        this.funded = funded;
    }

    public String getFunded()
    {
        return funded;
    }
    public void setTopic(String topic)
    {
        this.topic = topic;
    }

    public String getTopic()
    {
        return topic;
    }
    public void setAlbum(String album)
    {
        this.album = album;
    }

    public String getAlbum()
    {
        return album;
    }
    public void setSpecialTopic(String specialTopic)
    {
        this.specialTopic = specialTopic;
    }

    public String getSpecialTopic()
    {
        return specialTopic;
    }
    public void setPagination(String pagination)
    {
        this.pagination = pagination;
    }

    public String getPagination()
    {
        return pagination;
    }
    public void setPageNumber(String pageNumber)
    {
        this.pageNumber = pageNumber;
    }

    public String getPageNumber()
    {
        return pageNumber;
    }
    public void setCategoryNumber(String categoryNumber)
    {
        this.categoryNumber = categoryNumber;
    }

    public String getCategoryNumber()
    {
        return categoryNumber;
    }
    public void setSize(String size)
    {
        this.size = size;
    }

    public String getSize()
    {
        return size;
    }
    public void setTypeId(String typeId)
    {
        this.typeId = typeId;
    }

    public String getTypeId()
    {
        return typeId;
    }
    public void setAnnex(String annex)
    {
        this.annex = annex;
    }

    public String getAnnex()
    {
        return annex;
    }
    public void setAdditionalFields1(String additionalFields1)
    {
        this.additionalFields1 = additionalFields1;
    }

    public String getAdditionalFields1()
    {
        return additionalFields1;
    }
    public void setAdditionalFields2(String additionalFields2)
    {
        this.additionalFields2 = additionalFields2;
    }

    public String getAdditionalFields2()
    {
        return additionalFields2;
    }
    public void setAdditionalFields3(String additionalFields3)
    {
        this.additionalFields3 = additionalFields3;
    }

    public String getAdditionalFields3()
    {
        return additionalFields3;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("author", getAuthor())
            .append("authorUnit", getAuthorUnit())
            .append("source", getSource())
            .append("publishDate", getPublishDate())
            .append("excerpt", getExcerpt())
            .append("keyWord", getKeyWord())
            .append("funded", getFunded())
            .append("topic", getTopic())
            .append("album", getAlbum())
            .append("specialTopic", getSpecialTopic())
            .append("pagination", getPagination())
            .append("pageSize", getPageNumber())
            .append("categoryNumber", getCategoryNumber())
            .append("size", getSize())
            .append("typeId", getTypeId())
            .append("annex", getAnnex())
            .append("additionalFields1", getAdditionalFields1())
            .append("additionalFields2", getAdditionalFields2())
            .append("additionalFields3", getAdditionalFields3())
            .append("status", getStatus())
            .append("auditBy", getAuditBy())
            .append("auditTime", getAuditTime())
            .append("releaseBy", getReleaseBy())
            .append("releaseTime", getReleaseTime())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
