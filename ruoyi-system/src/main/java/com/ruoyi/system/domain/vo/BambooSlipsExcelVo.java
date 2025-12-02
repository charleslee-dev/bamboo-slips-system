package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

/**
 * @author lichengfeng
 * @description BambooSlipsExcelVo
 * @date 2023/6/7 21:43
 */
public class BambooSlipsExcelVo {

    @Excel(name = "*簡號")
    private String code;

    /**
     * 品名
     */
    @Excel(name = "品名")
    private String name;

    @Excel(name = "注释")
    private String note;

    /**
     * 通稱
     */
    @Excel(name = "*通稱", dictCombo = "bamboo_slips_general_called")
    private String generalCalledId;

    /**
     * 遺址
     */
    @Excel(name = "*遺址")
    private String relics;

    /**
     * 時代中歷
     */
    @Excel(name = "時代-中歷", dictCombo = "bamboo_slips_eastern_era")
    private String easternEraId;

    /**
     * 時代西曆
     */
    @Excel(name = "時代-西曆")
    private String westernEra;

    @Excel(name = "出土时间")
    private String excavationTime;

    /**
     * 類型
     */
    @Excel(name = "*類型", dictCombo = "bamboo_slips_type")
    private String typeId;

    /**
     * 形制
     */
    @Excel(name = "形制", dictCombo = "bamboo_slips_form")
    private String formId;

    /**
     * 紋飾
     */
    @Excel(name = "紋飾", dictCombo = "bamboo_slips_figure")
    private String figureId;

    /**
     * 材質
     */
    @Excel(name = "材質", dictCombo = "bamboo_slips_material")
    private String materialId;

    /**
     * 字體
     */
    @Excel(name = "字體", dictCombo = "bamboo_slips_font")
    private String fontId;

    /**
     * 釋文/校記
     */
    @Excel(name = "釋文/校記")
    private String annotationProofreading;

    @Excel(name = "具體材質")
    private String specificMaterial;

    @Excel(name = "完殘")
    private String integrality;

    @Excel(name = "經度")
    private String longitude;

    @Excel(name = "緯度")
    private String latitude;
    /**
     * 長
     */
    @Excel(name = "長（公分）")
    private String length;

    /**
     * 寬
     */
    @Excel(name = "寬（公分）")
    private String width;

    /**
     * 厚
     */
    @Excel(name = "厚（公分）")
    private String thickness;

    /**
     * 徑
     */
    @Excel(name = "徑（公分）")
    private String path;

    /**
     * 重
     */
    @Excel(name = "重（克）")
    private String weight;

    /**
     * 著錄
     */
    @Excel(name = "著錄")
    private String record;

    /**
     * 單件/合編
     */
    @Excel(name = "單件/合編", dictCombo = "bamboo_slips_package")
    private String packageId;

    /**
     * 關聯簡牘簡號
     */
    @Excel(name = "關聯簡牘簡號")
    private String associationCode;

    /**
     * 管藏地點
     */
    @Excel(name = "館藏地點")
    private String collectionLocation;

    @Excel(name = "释文A")
    private String annotationA;
    @Excel(name = "释文B")
    private String annotationB;
    @Excel(name = "释文C")
    private String annotationC;

    @Excel(name = "释文D")
    private String annotationD;

    @Excel(name = "释文E")
    private String annotationE;

    @Excel(name = "释文F")
    private String annotationF;

    @Excel(name = "释文G")
    private String annotationG;

    public String getAnnotationA() {
        return annotationA;
    }

    public void setAnnotationA(String annotationA) {
        this.annotationA = annotationA;
    }

    public String getAnnotationB() {
        return annotationB;
    }

    public void setAnnotationB(String annotationB) {
        this.annotationB = annotationB;
    }

    public String getAnnotationC() {
        return annotationC;
    }

    public void setAnnotationC(String annotationC) {
        this.annotationC = annotationC;
    }

    public String getAnnotationD() {
        return annotationD;
    }

    public void setAnnotationD(String annotationD) {
        this.annotationD = annotationD;
    }

    public String getAnnotationE() {
        return annotationE;
    }

    public void setAnnotationE(String annotationE) {
        this.annotationE = annotationE;
    }

    public String getAnnotationF() {
        return annotationF;
    }

    public void setAnnotationF(String annotationF) {
        this.annotationF = annotationF;
    }

    public String getAnnotationG() {
        return annotationG;
    }

    public void setAnnotationG(String annotationG) {
        this.annotationG = annotationG;
    }

    public String getSpecificMaterial() {
        return specificMaterial;
    }

    public void setSpecificMaterial(String specificMaterial) {
        this.specificMaterial = specificMaterial;
    }

    public String getIntegrality() {
        return integrality;
    }

    public void setIntegrality(String integrality) {
        this.integrality = integrality;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGeneralCalledId() {
        return generalCalledId;
    }

    public void setGeneralCalledId(String generalCalledId) {
        this.generalCalledId = generalCalledId;
    }

    public String getRelics() {
        return relics;
    }

    public void setRelics(String relics) {
        this.relics = relics;
    }

    public String getEasternEraId() {
        return easternEraId;
    }

    public void setEasternEraId(String easternEraId) {
        this.easternEraId = easternEraId;
    }

    public String getWesternEra() {
        return westernEra;
    }

    public void setWesternEra(String westernEra) {
        this.westernEra = westernEra;
    }

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId;
    }

    public String getFormId() {
        return formId;
    }

    public void setFormId(String formId) {
        this.formId = formId;
    }

    public String getFigureId() {
        return figureId;
    }

    public void setFigureId(String figureId) {
        this.figureId = figureId;
    }

    public String getMaterialId() {
        return materialId;
    }

    public void setMaterialId(String materialId) {
        this.materialId = materialId;
    }

    public String getFontId() {
        return fontId;
    }

    public void setFontId(String fontId) {
        this.fontId = fontId;
    }

    public String getAnnotationProofreading() {
        return annotationProofreading;
    }

    public void setAnnotationProofreading(String annotationProofreading) {
        this.annotationProofreading = annotationProofreading;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getWidth() {
        return width;
    }

    public void setWidth(String width) {
        this.width = width;
    }

    public String getThickness() {
        return thickness;
    }

    public void setThickness(String thickness) {
        this.thickness = thickness;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getRecord() {
        return record;
    }

    public void setRecord(String record) {
        this.record = record;
    }

    public String getPackageId() {
        return packageId;
    }

    public void setPackageId(String packageId) {
        this.packageId = packageId;
    }

    public String getAssociationCode() {
        return associationCode;
    }

    public void setAssociationCode(String associationCode) {
        this.associationCode = associationCode;
    }

    public String getCollectionLocation() {
        return collectionLocation;
    }

    public void setCollectionLocation(String collectionLocation) {
        this.collectionLocation = collectionLocation;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getExcavationTime() {
        return excavationTime;
    }

    public void setExcavationTime(String excavationTime) {
        this.excavationTime = excavationTime;
    }
}
