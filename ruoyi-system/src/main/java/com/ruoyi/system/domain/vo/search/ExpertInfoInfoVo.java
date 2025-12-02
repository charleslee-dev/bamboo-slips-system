package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

public class ExpertInfoInfoVo {

    private String name;
    private String sex;
    private String birthday;
    private String photo;
    private String organization;
    private String researchDirection;
    private String personalProfile;
    private String mainResults;
    private String awardsAndHonor;
    private String representativeThesis;
    private String monograph;
    private String patent;
    private String releaseTime;

    public String getPersonalProfile() {
        return personalProfile;
    }

    public void setPersonalProfile(String personalProfile) {
        this.personalProfile = personalProfile;
    }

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
        this.sex = DictUtils.getDictLabel("sys_user_sex", sex);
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

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }
}
