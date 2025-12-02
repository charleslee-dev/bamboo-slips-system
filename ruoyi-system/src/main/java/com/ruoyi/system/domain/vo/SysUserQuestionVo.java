package com.ruoyi.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * question对象 sys_user_question
 *
 * @author lichengfeng
 * @date 2024-07-15
 */
public class SysUserQuestionVo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ?? */
    private Long id;

    /** ???? */
    @Excel(name = "????")
    private Long endUserId;

    private String endUserName;

    /** ???? */
    @Excel(name = "????")
    private String type;

    /** ???? */
    @Excel(name = "????")
    private String description;

    /** ???? */
    @Excel(name = "????")
    private String result;

    /** ???? */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "????", width = 30, dateFormat = "yyyy-MM-dd")
    private Date submitTime;

    /** ???? */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "????", width = 30, dateFormat = "yyyy-MM-dd")
    private Date realTime;

    /** ??? */
    @Excel(name = "???")
    private String realUser;

    private String realUserName;

    /** ?? */
    @Excel(name = "??")
    private String status;

    public String getEndUserName() {
        return endUserName;
    }

    public void setEndUserName(String endUserName) {
        this.endUserName = endUserName;
    }

    public String getRealUserName() {
        return realUserName;
    }

    public void setRealUserName(String realUserName) {
        this.realUserName = realUserName;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setEndUserId(Long endUserId)
    {
        this.endUserId = endUserId;
    }

    public Long getEndUserId()
    {
        return endUserId;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getDescription()
    {
        return description;
    }
    public void setResult(String result)
    {
        this.result = result;
    }

    public String getResult()
    {
        return result;
    }
    public void setSubmitTime(Date submitTime)
    {
        this.submitTime = submitTime;
    }

    public Date getSubmitTime()
    {
        return submitTime;
    }
    public void setRealTime(Date realTime)
    {
        this.realTime = realTime;
    }

    public Date getRealTime()
    {
        return realTime;
    }
    public void setRealUser(String realUser)
    {
        this.realUser = realUser;
    }

    public String getRealUser()
    {
        return realUser;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("endUserId", getEndUserId())
            .append("type", getType())
            .append("description", getDescription())
            .append("result", getResult())
            .append("submitTime", getSubmitTime())
            .append("realTime", getRealTime())
            .append("realUser", getRealUser())
            .append("status", getStatus())
            .toString();
    }
}
