package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

public class ExpertInfoResVo {

    private Long id;
    private String name;
    private String sex;
    private String photo;
    private String personalProfile;
    private String awardsAndHonor;
    private String organization;
    private String researchDirection;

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

    public String getAwardsAndHonor() {
        return awardsAndHonor;
    }

    public void setAwardsAndHonor(String awardsAndHonor) {
        this.awardsAndHonor = awardsAndHonor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getPersonalProfile() {
        return personalProfile;
    }

    public void setPersonalProfile(String personalProfile) {
        this.personalProfile = personalProfile;
    }
}
