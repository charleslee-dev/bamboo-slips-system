package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.excelFile.ExcelData;
import com.ruoyi.common.utils.excelFile.ExcelFileUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.BambooSlipsAnnotation;
import com.ruoyi.system.domain.BambooSlips;
import com.ruoyi.system.domain.BambooSlipsImage;
import com.ruoyi.system.domain.vo.BatchImportResultFailDataVo;
import com.ruoyi.system.domain.vo.BatchImportResultVo;
import com.ruoyi.system.mapper.BambooSlipsImageMapper;
import com.ruoyi.system.mapper.BambooSlipsMapper;
import com.ruoyi.system.service.IBambooSlipsService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

/**
 * 簡牘信息錄入Service業務層處理
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@Service
public class BambooSlipsServiceImpl implements IBambooSlipsService {
    @Autowired
    private BambooSlipsMapper bambooSlipsMapper;
    @Autowired
    private BambooSlipsImageMapper bambooSlipsImageMapper;

    /**
     * 查詢簡牘信息錄入
     *
     * @param id 簡牘信息錄入主鍵
     * @return 簡牘信息錄入
     */
    @Override
    public BambooSlips selectBambooSlipsById(Long id) {
        BambooSlips bambooSlips = bambooSlipsMapper.selectBambooSlipsById(id);
        BambooSlipsImage bambooSlipsImage = new BambooSlipsImage();
        bambooSlipsImage.setBambooSlipsId(id);
        List<BambooSlipsImage> bambooSlipsImages = bambooSlipsImageMapper.selectBambooSlipsImageList(bambooSlipsImage);
        bambooSlips.setImages(bambooSlipsImages);
        List<BambooSlipsAnnotation> annotations = bambooSlipsMapper.getAnnotationsById(id);
        bambooSlips.setAnnotations(annotations);
        return bambooSlips;
    }

    /**
     * 查詢簡牘信息錄入列表
     *
     * @param bambooSlips 簡牘信息錄入
     * @return 簡牘信息錄入
     */
    @Override
    public List<BambooSlips> selectBambooSlipsList(BambooSlips bambooSlips) {
        return bambooSlipsMapper.selectBambooSlipsList(bambooSlips);
    }

    /**
     * 新增簡牘信息錄入
     *
     * @param bambooSlips 簡牘信息錄入
     * @return 結果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult insertBambooSlips(BambooSlips bambooSlips) {
        Long id = bambooSlipsMapper.getIdByCode(bambooSlips.getCode());
        if (!Objects.isNull(id)) {
            throw new RuntimeException("簡號【" + bambooSlips.getCode() + "】已存在");
        }
        bambooSlips.setCreateBy(SecurityUtils.getUsername());
        try {
            bambooSlipsMapper.insertBambooSlips(bambooSlips);
            if (bambooSlips.getAnnotations().size() > 0){
                bambooSlips.getAnnotations().forEach(a -> {
                    a.setBambooSlipsId(bambooSlips.getId());
                });
                bambooSlipsMapper.batchInsertAnnotation(bambooSlips.getAnnotations());
            }
        } catch (Exception e) {
            e.printStackTrace();
            return AjaxResult.error("操作失敗");
        }
        return AjaxResult.success();
    }

    /**
     * 修改簡牘信息錄入
     *
     * @param bambooSlips 簡牘信息錄入
     * @return 結果
     */
    @Override
    public AjaxResult updateBambooSlips(BambooSlips bambooSlips) {
        BambooSlips info = bambooSlipsMapper.selectBambooSlipsById(bambooSlips.getId());
        if (!bambooSlips.getCode().equals(info.getCode())) {
            Long id = bambooSlipsMapper.getIdByCode(bambooSlips.getCode());
            if (!Objects.isNull(id)) {
                throw new RuntimeException("簡號【" + bambooSlips.getCode() + "】已存在");
            }
        }
        bambooSlips.setUpdateBy(SecurityUtils.getUsername());
        try {
            bambooSlipsMapper.updateBambooSlips(bambooSlips);
            bambooSlipsMapper.deleteAnnotation(bambooSlips.getId());
            if (bambooSlips.getAnnotations().size() > 0){
                bambooSlips.getAnnotations().forEach(a -> {
                    a.setBambooSlipsId(bambooSlips.getId());
                });
                bambooSlipsMapper.batchInsertAnnotation(bambooSlips.getAnnotations());
            }
        }catch (Exception e){
            e.printStackTrace();
            return AjaxResult.error("操作失敗");
        }
        return AjaxResult.success();
    }

    /**
     * 批量刪除簡牘信息錄入
     *
     * @param ids 需要刪除的簡牘信息錄入主鍵
     * @return 結果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult deleteBambooSlipsByIds(Long[] ids) {
        try {
            bambooSlipsMapper.deleteBambooSlipsByIds(ids);
            bambooSlipsMapper.deleteAnnotationByIds(ids);
        }catch (Exception e){
            e.printStackTrace();
            return AjaxResult.error("操作失敗");
        }
        return AjaxResult.success();
    }

    /**
     * 刪除簡牘信息錄入信息
     *
     * @param id 簡牘信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteBambooSlipsById(Long id) {
        return bambooSlipsMapper.deleteBambooSlipsById(id);
    }

    /**
     * 提交簡牘信息
     *
     * @param ids
     * @return
     */
    @Override
    public int submitAudit(String ids, Integer status) {
        String auditBy = null;
        String releaseBy = null;
        if (status == 3) {
            auditBy = SecurityUtils.getUsername();
        }
        if (status == 4) {
            releaseBy = SecurityUtils.getUsername();
        }
        return bambooSlipsMapper.batchUpdateStatus(ids, status, auditBy, releaseBy);
    }

    /**
     * 校驗批量信息
     *
     * @param file
     * @return
     */
    @Override
    public AjaxResult checkBatchData(String file) {
        BatchImportResultVo result = new BatchImportResultVo();
        List<BatchImportResultFailDataVo> failData = new ArrayList<>();
        List<Object> successData = new ArrayList<>();
        try {
            ExcelData excelData = ExcelFileUtil.getExcelData(file);
            XSSFSheet sheet = excelData.getSheet();
            int rows = excelData.getRows();
            for (int i = 1; i < rows; i++) {
                StringBuilder errorReason = new StringBuilder();

                Integer line = i + 1;
                BatchImportResultFailDataVo fail = new BatchImportResultFailDataVo();
                fail.setLine(line);
                Row row = sheet.getRow(i);
                String code = ExcelUtil.getCellValue(row, 0).toString();
                if (StringUtils.isEmpty(code)) {
                    errorReason.append("簡號為空;");
                } else {
                    Long id = bambooSlipsMapper.getIdByCode(code);
                    if (!Objects.isNull(id)) {
                        errorReason.append("簡號重複;");
                    }
                }
                String name = ExcelUtil.getCellValue(row, 1).toString();
                String note = ExcelUtil.getCellValue(row, 2).toString();
                String generalCalledId = DictUtils.getDictValue("bamboo_slips_general_called", ExcelUtil.getCellValue(row, 3).toString());
                if (StringUtils.isEmpty(generalCalledId)) {
                    errorReason.append("通稱值無效;");
                }
                String relics = ExcelUtil.getCellValue(row, 4).toString();
                if (StringUtils.isEmpty(relics)) {
                    errorReason.append("遺址爲空;");
                }
                String easternEraId = DictUtils.getDictValue("bamboo_slips_eastern_era", ExcelUtil.getCellValue(row, 5).toString());
                String westernEra = ExcelUtil.getCellValue(row, 6).toString();
                String excavationTime = ExcelUtil.getCellValue(row, 7).toString();
                String typeId = DictUtils.getDictValue("bamboo_slips_type", ExcelUtil.getCellValue(row, 8).toString());
                if (StringUtils.isEmpty(typeId)) {
                    errorReason.append("類型無效;");
                }
                String formId = DictUtils.getDictValue("bamboo_slips_form", ExcelUtil.getCellValue(row, 9).toString());
                String figureId = DictUtils.getDictValue("bamboo_slips_figure", ExcelUtil.getCellValue(row, 10).toString());
                String materialId = DictUtils.getDictValue("bamboo_slips_material", ExcelUtil.getCellValue(row, 11).toString());
                String fontId = DictUtils.getDictValue("bamboo_slips_font", ExcelUtil.getCellValue(row, 12).toString());
                String annotationProofreading = ExcelUtil.getCellValue(row, 13).toString();
                String specificMaterial = ExcelUtil.getCellValue(row, 14).toString();
                String integrality = ExcelUtil.getCellValue(row, 15).toString();

                Pattern pattern = Pattern.compile("[0-9]*\\.?[0-9]+");
                String longitude = ExcelUtil.getCellValue(row, 16).toString();
                if (!StringUtils.isEmpty(longitude)) {
                    if (!pattern.matcher(longitude).matches()) {
                        errorReason.append("經度類型異常;");
                    }
                }
                String latitude = ExcelUtil.getCellValue(row, 17).toString();
                if (!StringUtils.isEmpty(latitude)) {
                    if (!pattern.matcher(latitude).matches()) {
                        errorReason.append("緯度類型異常;");
                    }
                }
                String length = ExcelUtil.getCellValue(row, 18).toString();
                if (!StringUtils.isEmpty(length)) {
                    if (!pattern.matcher(length).matches()) {
                        errorReason.append("長（公分）類型異常;");
                    }
                }
                String width = ExcelUtil.getCellValue(row, 19).toString();
                if (!StringUtils.isEmpty(width)) {
                    if (!pattern.matcher(width).matches()) {
                        errorReason.append("寬（公分）類型異常;");
                    }
                }
                String thickness = ExcelUtil.getCellValue(row, 20).toString();
                if (!StringUtils.isEmpty(thickness)) {
                    if (!pattern.matcher(thickness).matches()) {
                        errorReason.append("厚（公分）類型異常;");
                    }
                }
                String path = ExcelUtil.getCellValue(row, 21).toString();
                if (!StringUtils.isEmpty(path)) {
                    if (!pattern.matcher(path).matches()) {
                        errorReason.append("徑（公分）類型異常;");
                    }
                }
                String weight = ExcelUtil.getCellValue(row, 22).toString();
                if (!StringUtils.isEmpty(weight)) {
                    if (!pattern.matcher(weight).matches()) {
                        errorReason.append("重（克）類型異常;");
                    }
                }
                String record = ExcelUtil.getCellValue(row, 23).toString();
                String packageId = DictUtils.getDictValue("bamboo_slips_package", ExcelUtil.getCellValue(row, 24).toString());
                String associationCode = ExcelUtil.getCellValue(row, 25).toString();
                String collectionLocation = ExcelUtil.getCellValue(row, 26).toString();
                String annotationA = ExcelUtil.getCellValue(row, 27).toString();
                String annotationB = ExcelUtil.getCellValue(row, 28).toString();
                String annotationC = ExcelUtil.getCellValue(row, 29).toString();
                String annotationD = ExcelUtil.getCellValue(row, 30).toString();
                String annotationE = ExcelUtil.getCellValue(row, 31).toString();
                String annotationF = ExcelUtil.getCellValue(row, 32).toString();
                String annotationG = ExcelUtil.getCellValue(row, 33).toString();
                if (StringUtils.isNotEmpty(errorReason)) {
                    fail.setReason(errorReason.toString());
                    failData.add(fail);
                } else {
                    BambooSlips bambooSlips = new BambooSlips();
                    bambooSlips.setCode(code);
                    bambooSlips.setName(name);
                    bambooSlips.setNote(note);
                    bambooSlips.setGeneralCalledId(generalCalledId);
                    bambooSlips.setRelics(relics);
                    bambooSlips.setEasternEraId(easternEraId);
                    bambooSlips.setWesternEra(westernEra);
                    bambooSlips.setExcavationTime(excavationTime);
                    bambooSlips.setFigureId(figureId);
                    bambooSlips.setTypeId(typeId);
                    bambooSlips.setFontId(fontId);
                    bambooSlips.setFormId(formId);
                    bambooSlips.setMaterialId(materialId);
                    bambooSlips.setAnnotationProofreading(annotationProofreading);
                    bambooSlips.setSpecificMaterial(specificMaterial);
                    bambooSlips.setIntegrality(integrality);
                    bambooSlips.setLength(length);
                    bambooSlips.setWidth(width);
                    bambooSlips.setThickness(thickness);
                    bambooSlips.setPath(path);
                    bambooSlips.setWeight(weight);
                    bambooSlips.setLongitude(longitude);
                    bambooSlips.setLatitude(latitude);
                    bambooSlips.setRecord(record);
                    bambooSlips.setPackageId(packageId);
                    bambooSlips.setAssociationCode(associationCode);
                    bambooSlips.setCollectionLocation(collectionLocation);
                    List<BambooSlipsAnnotation> annotations = new ArrayList<>();
                    if (StringUtils.isNotEmpty(annotationA)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("A");
                        annotation.setAnnotation(annotationA);
                        annotations.add(annotation);

                    }
                    if (StringUtils.isNotEmpty(annotationB)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("B");
                        annotation.setAnnotation(annotationB);
                        annotations.add(annotation);

                    }
                    if (StringUtils.isNotEmpty(annotationC)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("C");
                        annotation.setAnnotation(annotationC);
                        annotations.add(annotation);

                    }
                    if (StringUtils.isNotEmpty(annotationD)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("D");
                        annotation.setAnnotation(annotationD);
                        annotations.add(annotation);

                    }
                    if (StringUtils.isNotEmpty(annotationE)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("E");
                        annotation.setAnnotation(annotationE);
                        annotations.add(annotation);

                    }
                    if (StringUtils.isNotEmpty(annotationF)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("F");
                        annotation.setAnnotation(annotationF);
                        annotations.add(annotation);

                    }
                    if (StringUtils.isNotEmpty(annotationG)){
                        BambooSlipsAnnotation annotation = new BambooSlipsAnnotation();
                        annotation.setTitle("G");
                        annotation.setAnnotation(annotationG);
                        annotations.add(annotation);

                    }
                    bambooSlips.setAnnotations(annotations);
                    successData.add(bambooSlips);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("讀取文件失敗: " + e.getMessage());
        }
        result.setFailData(failData);
        result.setSuccessData(successData);
        return AjaxResult.success(result);
    }
}
