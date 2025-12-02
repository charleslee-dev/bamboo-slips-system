package com.ruoyi.system.service.impl;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.excelFile.ExcelData;
import com.ruoyi.common.utils.excelFile.ExcelFileUtil;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.ExpertInfo;
import com.ruoyi.system.domain.vo.BatchImportResultFailDataVo;
import com.ruoyi.system.domain.vo.BatchImportResultVo;
import com.ruoyi.system.mapper.ExpertInfoMapper;
import com.ruoyi.system.service.IExpertInfoService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFPictureData;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 專家信息錄入Service業務層處理
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@Service
public class ExpertInfoServiceImpl implements IExpertInfoService {
    @Autowired
    private ExpertInfoMapper expertInfoMapper;

    /**
     * 查詢專家信息錄入
     *
     * @param id 專家信息錄入主鍵
     * @return 專家信息錄入
     */
    @Override
    public ExpertInfo selectExpertInfoById(Long id) {
        return expertInfoMapper.selectExpertInfoById(id);
    }

    /**
     * 查詢專家信息錄入列表
     *
     * @param expertInfo 專家信息錄入
     * @return 專家信息錄入
     */
    @Override
    public List<ExpertInfo> selectExpertInfoList(ExpertInfo expertInfo) {
        return expertInfoMapper.selectExpertInfoList(expertInfo);
    }

    /**
     * 新增專家信息錄入
     *
     * @param expertInfo 專家信息錄入
     * @return 結果
     */
    @Override
    public int insertExpertInfo(ExpertInfo expertInfo) {
        expertInfo.setCreateBy(SecurityUtils.getUsername());
        return expertInfoMapper.insertExpertInfo(expertInfo);
    }

    /**
     * 修改專家信息錄入
     *
     * @param expertInfo 專家信息錄入
     * @return 結果
     */
    @Override
    public int updateExpertInfo(ExpertInfo expertInfo) {
        expertInfo.setUpdateBy(SecurityUtils.getUsername());
        return expertInfoMapper.updateExpertInfo(expertInfo);
    }

    /**
     * 批量刪除專家信息錄入
     *
     * @param ids 需要刪除的專家信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteExpertInfoByIds(Long[] ids) {
        return expertInfoMapper.deleteExpertInfoByIds(ids);
    }

    /**
     * 刪除專家信息錄入信息
     *
     * @param id 專家信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteExpertInfoById(Long id) {
        return expertInfoMapper.deleteExpertInfoById(id);
    }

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
        return expertInfoMapper.batchUpdateStatus(ids, status, auditBy, releaseBy);
    }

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
                String name = ExcelUtil.getCellValue(row, 0).toString();
                if (StringUtils.isEmpty(name)) {
                    errorReason.append("姓名為空;");
                }
                String sexId = DictUtils.getDictValue("sys_user_sex", ExcelUtil.getCellValue(row, 1).toString());
                if (StringUtils.isEmpty(sexId)) {
                    errorReason.append("性別值無效;");
                }
                String birthdayStr = ExcelUtil.getCellValue(row, 2).toString();
                Date birthday = null;
                if (StringUtils.isEmpty(birthdayStr)) {
                    errorReason.append("出生日期為空;");
                } else {
                    try {
                        birthday = DateUtils.parseDate(birthdayStr);
                    } catch (Exception e) {
                        errorReason.append("出生日期格式錯誤;");
                    }
                }
                XSSFPictureData image = ExcelUtil.getSheetPicturesXlsx(sheet, i, 3);
                String photo = null;
                if (Objects.isNull(image)) {
                    errorReason.append("照片為空;");
                } else {
                    byte[] data = image.getData();
                    String filePath = RuoYiConfig.getUploadPath();
                    photo = FileUtils.writeBytes(data, filePath);
                }
                String organization = ExcelUtil.getCellValue(row, 4).toString();
                if (StringUtils.isEmpty(organization)) {
                    errorReason.append("所屬機構為空;");
                }
                String researchDirection = ExcelUtil.getCellValue(row, 5).toString();
                if (StringUtils.isEmpty(organization)) {
                    errorReason.append("研究方向為空;");
                }
                String personalProfile = ExcelUtil.getCellValue(row, 6).toString();
                if (StringUtils.isEmpty(personalProfile)) {
                    errorReason.append("個人簡介為空;");
                }
                String mainResults = ExcelUtil.getCellValue(row, 7).toString();
                String awardsAndHonor = ExcelUtil.getCellValue(row, 8).toString();
                String representativeThesis = ExcelUtil.getCellValue(row, 9).toString();
                String monograph = ExcelUtil.getCellValue(row, 10).toString();
                String patent = ExcelUtil.getCellValue(row, 11).toString();

                if (StringUtils.isNotEmpty(errorReason)) {
                    fail.setReason(errorReason.toString());
                    failData.add(fail);
                } else {
                    ExpertInfo expertInfo = new ExpertInfo();
                    expertInfo.setName(name);
                    expertInfo.setSex(sexId);
                    expertInfo.setPhoto(photo);
                    expertInfo.setBirthday(birthdayStr);
                    expertInfo.setOrganization(organization);
                    expertInfo.setResearchDirection(researchDirection);
                    expertInfo.setPersonalProfile(personalProfile);
                    expertInfo.setMainResults(mainResults);
                    expertInfo.setAwardsAndHonor(awardsAndHonor);
                    expertInfo.setRepresentativeThesis(representativeThesis);
                    expertInfo.setMonograph(monograph);
                    expertInfo.setPatent(patent);
                    successData.add(expertInfo);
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
