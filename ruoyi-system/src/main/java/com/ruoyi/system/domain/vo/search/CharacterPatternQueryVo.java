package com.ruoyi.system.domain.vo.search;

public class CharacterPatternQueryVo extends SearchBaseVo {
    private String code;
    private Integer codeType;
    private String chineseCharacter;
    private String annotation;
    private String annotationType;
    private String pinyin;
    private String pinyinType;
    private String fontId;
    private String associationCode;
    private String associationCodeType;
    private String bambooGeneralCalled;

    public String getBambooGeneralCalled() {
        return bambooGeneralCalled;
    }

    public void setBambooGeneralCalled(String bambooGeneralCalled) {
        this.bambooGeneralCalled = bambooGeneralCalled;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Integer getCodeType() {
        return codeType;
    }

    public void setCodeType(Integer codeType) {
        this.codeType = codeType;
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

    public String getAnnotationType() {
        return annotationType;
    }

    public void setAnnotationType(String annotationType) {
        this.annotationType = annotationType;
    }

    public String getPinyin() {
        return pinyin;
    }

    public void setPinyin(String pinyin) {
        this.pinyin = pinyin;
    }

    public String getPinyinType() {
        return pinyinType;
    }

    public void setPinyinType(String pinyinType) {
        this.pinyinType = pinyinType;
    }

    public String getFontId() {
        return fontId;
    }

    public void setFontId(String fontId) {
        this.fontId = fontId;
    }

    public String getAssociationCode() {
        return associationCode;
    }

    public void setAssociationCode(String associationCode) {
        this.associationCode = associationCode;
    }

    public String getAssociationCodeType() {
        return associationCodeType;
    }

    public void setAssociationCodeType(String associationCodeType) {
        this.associationCodeType = associationCodeType;
    }
}
