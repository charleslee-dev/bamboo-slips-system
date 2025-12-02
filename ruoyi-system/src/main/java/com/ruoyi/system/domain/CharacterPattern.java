package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 文字字形信息錄入對象 character_pattern
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public class CharacterPattern extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主鍵 */
    private Long id;

    /** 編號 */
    @Excel(name = "編號")
    private String code;

    /** 漢字 */
    @Excel(name = "漢字")
    private String chineseCharacter;

    /** 圖像 */
    @Excel(name = "圖像", cellType = Excel.ColumnType.IMAGE)
    private String image;

    /** 釋文 */
    @Excel(name = "釋文")
    private String annotation;

    /** 拼音 */
    @Excel(name = "拼音")
    private String pinyin;

    /** 字體 */
    @Excel(name = "字體", dictType = "character_pattern_font")
    private String fontId;

    /** 關聯簡號 */
    @Excel(name = "關聯簡號")
    private String associationCode;

    private String markImgId;

    private String markPosition;

    /** 狀態 */
    @Excel(name = "狀態", dictType = "sys_audit_status")
    private Integer status;

    private String statusScope;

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

    public String getMarkImgId() {
        return markImgId;
    }

    public void setMarkImgId(String markImgId) {
        this.markImgId = markImgId;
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
    public void setImage(String image)
    {
        this.image = image;
    }

    public String getImage()
    {
        return image;
    }
    public void setCode(String code)
    {
        this.code = code;
    }

    public String getCode()
    {
        return code;
    }
    public void setChineseCharacter(String chineseCharacter)
    {
        this.chineseCharacter = chineseCharacter;
    }

    public String getChineseCharacter()
    {
        return chineseCharacter;
    }
    public void setAnnotation(String annotation)
    {
        this.annotation = annotation;
    }

    public String getAnnotation()
    {
        return annotation;
    }
    public void setPinyin(String pinyin)
    {
        this.pinyin = pinyin;
    }

    public String getPinyin()
    {
        return pinyin;
    }
    public void setFontId(String fontId)
    {
        this.fontId = fontId;
    }

    public String getFontId()
    {
        return fontId;
    }
    public void setAssociationCode(String associationCode)
    {
        this.associationCode = associationCode;
    }

    public String getAssociationCode()
    {
        return associationCode;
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

    public String getMarkPosition() {
        return markPosition;
    }

    public void setMarkPosition(String markPosition) {
        this.markPosition = markPosition;
    }
}
