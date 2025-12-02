package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 專家信息錄入對象 expert_info
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public class ExpertInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主鍵 */
    private Long id;

    /** 姓名 */
    @Excel(name = "姓名")
    private String name;

    /** 性別 */
    @Excel(name = "性別", dictType = "sys_user_sex")
    private String sex;

    /** 出生日期 */
    @Excel(name = "出生日期")
    private String birthday;

    /** 照片 */
    @Excel(name = "照片", cellType = Excel.ColumnType.IMAGE)
    private String photo;

    /** 所屬機構 */
    @Excel(name = "所屬機構")
    private String organization;

    /** 研究方向 */
    @Excel(name = "研究方向")
    private String researchDirection;

    /** 個人簡介 */
    @Excel(name = "個人簡介")
    private String personalProfile;

    /** 主要成果 */
    @Excel(name = "主要成果")
    private String mainResults;

    /** 獲獎及榮譽 */
    @Excel(name = "獲獎及榮譽")
    private String awardsAndHonor;

    /** 代表論文 */
    @Excel(name = "代表論文")
    private String representativeThesis;

    /** 專著 */
    @Excel(name = "專著")
    private String monograph;

    /** 專利 */
    @Excel(name = "專利")
    private String patent;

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
    public void setSex(String sex) 
    {
        this.sex = sex;
    }

    public String getSex() 
    {
        return sex;
    }
    public void setBirthday(String birthday) 
    {
        this.birthday = birthday;
    }

    public String getBirthday() 
    {
        return birthday;
    }
    public void setPhoto(String photo) 
    {
        this.photo = photo;
    }

    public String getPhoto() 
    {
        return photo;
    }
    public void setOrganization(String organization) 
    {
        this.organization = organization;
    }

    public String getOrganization() 
    {
        return organization;
    }
    public void setResearchDirection(String researchDirection) 
    {
        this.researchDirection = researchDirection;
    }

    public String getResearchDirection() 
    {
        return researchDirection;
    }
    public void setPersonalProfile(String personalProfile) 
    {
        this.personalProfile = personalProfile;
    }

    public String getPersonalProfile() 
    {
        return personalProfile;
    }
    public void setMainResults(String mainResults) 
    {
        this.mainResults = mainResults;
    }

    public String getMainResults() 
    {
        return mainResults;
    }
    public void setAwardsAndHonor(String awardsAndHonor) 
    {
        this.awardsAndHonor = awardsAndHonor;
    }

    public String getAwardsAndHonor() 
    {
        return awardsAndHonor;
    }
    public void setRepresentativeThesis(String representativeThesis) 
    {
        this.representativeThesis = representativeThesis;
    }

    public String getRepresentativeThesis() 
    {
        return representativeThesis;
    }
    public void setMonograph(String monograph) 
    {
        this.monograph = monograph;
    }

    public String getMonograph() 
    {
        return monograph;
    }
    public void setPatent(String patent) 
    {
        this.patent = patent;
    }

    public String getPatent() 
    {
        return patent;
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
            .append("sex", getSex())
            .append("birthday", getBirthday())
            .append("photo", getPhoto())
            .append("organization", getOrganization())
            .append("researchDirection", getResearchDirection())
            .append("personalProfile", getPersonalProfile())
            .append("mainResults", getMainResults())
            .append("awardsAndHonor", getAwardsAndHonor())
            .append("representativeThesis", getRepresentativeThesis())
            .append("monograph", getMonograph())
            .append("patent", getPatent())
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
