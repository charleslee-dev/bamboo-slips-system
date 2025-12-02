package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

public class CharacterPatternInfoVo {

    private String code;
    private String image;
    private String chineseCharacter;
    private String annotation;
    private String pinyin;
    private String fontId;
    private String fontDesc;
    private String associationCode;

    private String generalCalledId;

    private String generalCalledDesc;

    private String markPosition;
    private String releaseTime;

    public String getGeneralCalledId() {
        return generalCalledId;
    }

    public void setGeneralCalledId(String generalCalledId) {
        this.generalCalledId = generalCalledId;
        this.generalCalledDesc = DictUtils.getDictLabel("bamboo_slips_general_called", generalCalledId);
    }

    public String getGeneralCalledDesc() {
        return generalCalledDesc;
    }

    public void setGeneralCalledDesc(String generalCalledDesc) {
        this.generalCalledDesc = generalCalledDesc;
    }

    public String getMarkPosition() {
        return markPosition;
    }

    public void setMarkPosition(String markPosition) {
        this.markPosition = markPosition;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getChineseCharacter() {
        return chineseCharacter;
    }

    public void setChineseCharacter(String chineseCharacter) {
        this.chineseCharacter = chineseCharacter;
    }

    public String getAnnotation() {
        return annotation;
    }

    public void setAnnotation(String annotation) {
        this.annotation = annotation;
    }

    public String getPinyin() {
        return pinyin;
    }

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin;
    }

    public String getFontId() {
        return fontId;
    }

    public void setFontId(String fontId) {
        this.fontId = fontId;
        this.fontDesc = DictUtils.getDictLabel("character_pattern_font", this.fontId);
    }

    public String getFontDesc() {
        return fontDesc;
    }

    public void setFontDesc(String fontDesc) {
        this.fontDesc = fontDesc;
    }

    public String getAssociationCode() {
        return associationCode;
    }

    public void setAssociationCode(String associationCode) {
        this.associationCode = associationCode;
    }

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }
}
