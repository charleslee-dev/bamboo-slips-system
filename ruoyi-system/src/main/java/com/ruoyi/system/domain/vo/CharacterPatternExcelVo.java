package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

/**
 * 文字字形信息錄入對象 character_pattern
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public class CharacterPatternExcelVo {

    /**
     * 主鍵
     */
    private Long id;

    /**
     * 漢字
     */
    @Excel(name = "*漢字")
    private String chineseCharacter;

    /**
     * 圖像
     */
    @Excel(name = "*圖像", cellType = Excel.ColumnType.IMAGE, prompt = "請將圖片放置在對應單元格內")
    private String image;

    /**
     * 釋文
     */
    @Excel(name = "*釋文")
    private String annotation;

    /**
     * 拼音
     */
    @Excel(name = "拼音")
    private String pinyin;

    /**
     * 字體
     */
    @Excel(name = "字體", dictType = "character_pattern_font", dictCombo = "character_pattern_font")
    private String fontId;

    /**
     * 關聯簡號
     */
    @Excel(name = "關聯簡號")
    private String associationCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getChineseCharacter() {
        return chineseCharacter;
    }

    public void setChineseCharacter(String chineseCharacter) {
        this.chineseCharacter = chineseCharacter;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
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
    }

    public String getAssociationCode() {
        return associationCode;
    }

    public void setAssociationCode(String associationCode) {
        this.associationCode = associationCode;
    }

}
