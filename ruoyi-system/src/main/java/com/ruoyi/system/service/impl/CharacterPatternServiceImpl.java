package com.ruoyi.system.service.impl;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.UnicodeUtil;
import com.ruoyi.common.utils.excelFile.ExcelData;
import com.ruoyi.common.utils.excelFile.ExcelFileUtil;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.CharacterPattern;
import com.ruoyi.system.domain.vo.BatchImportResultFailDataVo;
import com.ruoyi.system.domain.vo.BatchImportResultVo;
import com.ruoyi.system.mapper.CharacterPatternMapper;
import com.ruoyi.system.service.ICharacterPatternService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFPictureData;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 文字字形信息錄入Service業務層處理
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@Service
public class CharacterPatternServiceImpl implements ICharacterPatternService {
    @Autowired
    private CharacterPatternMapper characterPatternMapper;

    /**
     * 查詢文字字形信息錄入
     *
     * @param id 文字字形信息錄入主鍵
     * @return 文字字形信息錄入
     */
    @Override
    public CharacterPattern selectCharacterPatternById(Long id) {
        return characterPatternMapper.selectCharacterPatternById(id);
    }

    /**
     * 查詢文字字形信息錄入列表
     *
     * @param characterPattern 文字字形信息錄入
     * @return 文字字形信息錄入
     */
    @Override
    public List<CharacterPattern> selectCharacterPatternList(CharacterPattern characterPattern) {
        return characterPatternMapper.selectCharacterPatternList(characterPattern);
    }

    /**
     * 新增文字字形信息錄入
     *
     * @param characterPattern 文字字形信息錄入
     * @return 結果
     */
    @Override
    public int insertCharacterPattern(CharacterPattern characterPattern) {
        Integer num = characterPatternMapper.getCharacterPatternCodeByAssociationCode(characterPattern.getAssociationCode(), characterPattern.getChineseCharacter());
        String unicode = UnicodeUtil.unicodeEncode(characterPattern.getChineseCharacter());
        String code = unicode + "-" + characterPattern.getAssociationCode() + "-";
        if (num == 0) {
            characterPattern.setCode(code + "001");
        } else {
            num++;
            if (num < 9) {
                code += "00" + num;
            } else if (num > 99) {
                code += num.toString();
            } else {
                code += "0" + num;
            }
            characterPattern.setCode(code);
        }
        characterPattern.setCreateBy(SecurityUtils.getUsername());
        return characterPatternMapper.insertCharacterPattern(characterPattern);
    }

    /**
     * 修改文字字形信息錄入
     *
     * @param characterPattern 文字字形信息錄入
     * @return 結果
     */
    @Override
    public int updateCharacterPattern(CharacterPattern characterPattern) {
        characterPattern.setUpdateBy(SecurityUtils.getUsername());
        return characterPatternMapper.updateCharacterPattern(characterPattern);
    }

    /**
     * 批量刪除文字字形信息錄入
     *
     * @param ids 需要刪除的文字字形信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteCharacterPatternByIds(Long[] ids) {
        return characterPatternMapper.deleteCharacterPatternByIds(ids);
    }

    /**
     * 刪除文字字形信息錄入信息
     *
     * @param id 文字字形信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteCharacterPatternById(Long id) {
        return characterPatternMapper.deleteCharacterPatternById(id);
    }

    /**
     * 提交文字字形信息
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
        return characterPatternMapper.batchUpdateStatus(ids, status, auditBy, releaseBy);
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
                String chineseCharacter = ExcelUtil.getCellValue(row, 0).toString();
                if (StringUtils.isEmpty(chineseCharacter)) {
                    errorReason.append("漢字為空;");
                }
                XSSFPictureData image = ExcelUtil.getSheetPicturesXlsx(sheet, i, 1);
                String fileName = null;
                if (Objects.isNull(image)) {
                    errorReason.append("圖像為空;");
                } else {
                    byte[] data = image.getData();
                    String filePath = RuoYiConfig.getUploadPath();
                    fileName = FileUtils.writeBytes(data, filePath);
                }
                String annotation = ExcelUtil.getCellValue(row, 2).toString();
                if (StringUtils.isEmpty(annotation)) {
                    errorReason.append("釋文為空;");
                }
                String pinyin = ExcelUtil.getCellValue(row, 3).toString();
//                if (StringUtils.isEmpty(pinyin)) {
//                    errorReason.append("拼音為空;");
//                }
                String fontId = DictUtils.getDictValue("character_pattern_font", ExcelUtil.getCellValue(row, 4).toString());
//                if (StringUtils.isEmpty(fontId)) {
//                    errorReason.append("字體值無效;");
//                }
                String associationCode = ExcelUtil.getCellValue(row, 5).toString();
                if (StringUtils.isEmpty(associationCode)) {
                    errorReason.append("關聯簡號為空;");
                }
                if (StringUtils.isNotEmpty(errorReason)) {
                    fail.setReason(errorReason.toString());
                    failData.add(fail);
                } else {
                    CharacterPattern characterPattern = new CharacterPattern();
                    characterPattern.setChineseCharacter(chineseCharacter);
                    characterPattern.setImage(fileName);
                    characterPattern.setAnnotation(annotation);
                    characterPattern.setFontId(fontId);
                    characterPattern.setPinyin(pinyin);
                    characterPattern.setAssociationCode(associationCode);
                    successData.add(characterPattern);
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

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult batchInsertCharacterPattern(List<CharacterPattern> characterPatterns) {
        try {
            characterPatternMapper.deleteByImgId(characterPatterns.get(0).getMarkImgId());
            characterPatterns.forEach(this::insertCharacterPattern);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("操作失败");
        }
        return null;
    }

    @Override
    public AjaxResult bambooSlipsImageMark(Long imgId) {
        List<CharacterPattern> list = characterPatternMapper.bambooSlipsImageMark(imgId);
        return AjaxResult.success(list);
    }

}
