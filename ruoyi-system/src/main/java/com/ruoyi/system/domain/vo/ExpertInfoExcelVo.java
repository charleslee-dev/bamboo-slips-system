package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

public class ExpertInfoExcelVo {

    /** 姓名 */
    @Excel (name = "*姓名")
    private String name;

    /** 性別 */
    @Excel(name = "*性別", dictCombo = "sys_user_sex")
    private String sex;

    /** 出生日期 */
    @Excel(name = "出生日期")
    private String birthday;

    /** 照片 */
    @Excel(name = "照片")
    private String photo;

    /** 所屬機構 */
    @Excel(name = "*所屬機構")
    private String organization;

    /** 研究方向 */
    @Excel(name = "*研究方向")
    private String researchDirection;

    /** 個人簡介 */
    @Excel(name = "*個人簡介")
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }

    public String getResearchDirection() {
        return researchDirection;
    }

    public void setResearchDirection(String researchDirection) {
        this.researchDirection = researchDirection;
    }

    public String getPersonalProfile() {
        return personalProfile;
    }

    public void setPersonalProfile(String personalProfile) {
        this.personalProfile = personalProfile;
    }

    public String getMainResults() {
        return mainResults;
    }

    public void setMainResults(String mainResults) {
        this.mainResults = mainResults;
    }

    public String getAwardsAndHonor() {
        return awardsAndHonor;
    }

    public void setAwardsAndHonor(String awardsAndHonor) {
        this.awardsAndHonor = awardsAndHonor;
    }

    public String getRepresentativeThesis() {
        return representativeThesis;
    }

    public void setRepresentativeThesis(String representativeThesis) {
        this.representativeThesis = representativeThesis;
    }

    public String getMonograph() {
        return monograph;
    }

    public void setMonograph(String monograph) {
        this.monograph = monograph;
    }

    public String getPatent() {
        return patent;
    }

    public void setPatent(String patent) {
        this.patent = patent;
    }
}
