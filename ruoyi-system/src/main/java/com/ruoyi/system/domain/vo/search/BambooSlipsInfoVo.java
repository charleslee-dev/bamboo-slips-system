package com.ruoyi.system.domain.vo.search;

import com.ruoyi.common.utils.DictUtils;

import java.util.ArrayList;
import java.util.List;

public class BambooSlipsInfoVo {

    private Long id;
    private String code;
    private String name;
    private String note;
    private String generalCalledId;
    private String generalCalledDesc;
    private String relics;
    private String easternEraId;
    private String easternEraDesc;
    private String westernEra;
    private String typeId;
    private String typeDesc;
    private String formId;
    private String formDesc;
    private String figureId;
    private String figureDesc;
    private String materialId;
    private String materialDesc;
    private String fontId;
    private String fontDesc;
    private String annotationProofreading;
    private String specificMaterial;
    private String integrality;
    private String length;
    private String width;
    private String thickness;
    private String path;
    private String weight;
    private String longitude;
    private String latitude;
    private String record;
    private String packageId;
    private String packageDesc;
    private String associationCode;
    private String collectionLocation;
    private String releaseTime;
    private List<BambooSlipsAnnotationVo> annotations;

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<BambooSlipsAnnotationVo> getAnnotations() {
        return annotations;
    }

    public void setAnnotations(List<BambooSlipsAnnotationVo> annotations) {
        this.annotations = annotations;
    }

    private List<BambooSlipsImageVo> urlList = new ArrayList<>();

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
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
        this.generalCalledDesc = DictUtils.getDictLabel("bamboo_slips_general_called", this.generalCalledId);
    }

    public String getGeneralCalledDesc() {
        return generalCalledDesc;
    }

    public void setGeneralCalledDesc(String generalCalledDesc) {
        this.generalCalledDesc = generalCalledDesc;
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

    public String getEasternEraDesc() {
        return easternEraDesc;
    }

    public void setEasternEraDesc(String easternEraDesc) {
        this.easternEraDesc = easternEraDesc;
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
        this.typeDesc = DictUtils.getDictLabel("bamboo_slips_type", this.typeId);
    }

    public String getTypeDesc() {
        return typeDesc;
    }

    public void setTypeDesc(String typeDesc) {
        this.typeDesc = typeDesc;
    }

    public String getFormId() {
        return formId;
    }

    public void setFormId(String formId) {
        this.formId = formId;
        this.formDesc = DictUtils.getDictLabel("bamboo_slips_form", this.formId);
    }

    public String getFormDesc() {
        return formDesc;
    }

    public void setFormDesc(String formDesc) {
        this.formDesc = formDesc;
    }

    public String getFigureId() {
        return figureId;
    }

    public void setFigureId(String figureId) {
        this.figureId = figureId;
        this.figureDesc = DictUtils.getDictLabel("bamboo_slips_figure", this.figureId);
    }

    public String getFigureDesc() {
        return figureDesc;
    }

    public void setFigureDesc(String figureDesc) {
        this.figureDesc = figureDesc;
    }

    public String getMaterialId() {
        return materialId;
    }

    public void setMaterialId(String materialId) {
        this.materialId = materialId;
        this.materialDesc = DictUtils.getDictLabel("bamboo_slips_material", this.materialId);
    }

    public String getMaterialDesc() {
        return materialDesc;
    }

    public void setMaterialDesc(String materialDesc) {
        this.materialDesc = materialDesc;
    }

    public String getFontId() {
        return fontId;
    }

    public void setFontId(String fontId) {
        this.fontId = fontId;
        this.fontDesc = DictUtils.getDictLabel("bamboo_slips_font", this.fontId);
    }

    public String getFontDesc() {
        return fontDesc;
    }

    public void setFontDesc(String fontDesc) {
        this.fontDesc = fontDesc;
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
        this.packageDesc = DictUtils.getDictLabel("bamboo_slips_package", this.packageId);
    }

    public String getPackageDesc() {
        return packageDesc;
    }

    public void setPackageDesc(String packageDesc) {
        this.packageDesc = packageDesc;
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

    public String getReleaseTime() {
        return releaseTime;
    }

    public void setReleaseTime(String releaseTime) {
        this.releaseTime = releaseTime;
    }

    public List<BambooSlipsImageVo> getUrlList() {
        return urlList;
    }

    public void setUrlList(List<BambooSlipsImageVo> urlList) {
        this.urlList = urlList;
    }
}
