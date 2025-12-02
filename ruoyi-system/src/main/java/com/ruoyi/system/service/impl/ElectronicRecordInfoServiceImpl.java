package com.ruoyi.system.service.impl;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.excelFile.ExcelData;
import com.ruoyi.common.utils.excelFile.ExcelFileUtil;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.ElectronicRecordInfo;
import com.ruoyi.system.domain.vo.BatchImportResultFailDataVo;
import com.ruoyi.system.domain.vo.BatchImportResultVo;
import com.ruoyi.system.mapper.ElectronicRecordInfoMapper;
import com.ruoyi.system.service.IElectronicRecordInfoService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFPictureData;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 电子著作信息錄入Service業務層處理
 *
 * @author Charles Lee
 * @date 2023-06-12
 */
@Service
public class ElectronicRecordInfoServiceImpl implements IElectronicRecordInfoService {
    @Autowired
    private ElectronicRecordInfoMapper electronicRecordInfoMapper;

    /**
     * 查詢电子著作信息錄入
     *
     * @param id 电子著作信息錄入主鍵
     * @return 电子著作信息錄入
     */
    @Override
    public ElectronicRecordInfo selectElectronicRecordInfoById(Long id) {
        return electronicRecordInfoMapper.selectElectronicRecordInfoById(id);
    }

    /**
     * 查詢电子著作信息錄入列表
     *
     * @param electronicRecordInfo 电子著作信息錄入
     * @return 电子著作信息錄入
     */
    @Override
    public List<ElectronicRecordInfo> selectElectronicRecordInfoList(ElectronicRecordInfo electronicRecordInfo) {
        return electronicRecordInfoMapper.selectElectronicRecordInfoList(electronicRecordInfo);
    }

    /**
     * 新增电子著作信息錄入
     *
     * @param electronicRecordInfo 电子著作信息錄入
     * @return 結果
     */
    @Override
    public int insertElectronicRecordInfo(ElectronicRecordInfo electronicRecordInfo) {
        electronicRecordInfo.setCreateBy(SecurityUtils.getUsername());
        return electronicRecordInfoMapper.insertElectronicRecordInfo(electronicRecordInfo);
    }

    /**
     * 修改电子著作信息錄入
     *
     * @param electronicRecordInfo 电子著作信息錄入
     * @return 結果
     */
    @Override
    public int updateElectronicRecordInfo(ElectronicRecordInfo electronicRecordInfo) {
        electronicRecordInfo.setUpdateBy(SecurityUtils.getUsername());
        return electronicRecordInfoMapper.updateElectronicRecordInfo(electronicRecordInfo);
    }

    /**
     * 批量刪除电子著作信息錄入
     *
     * @param ids 需要刪除的电子著作信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteElectronicRecordInfoByIds(Long[] ids) {
        return electronicRecordInfoMapper.deleteElectronicRecordInfoByIds(ids);
    }

    /**
     * 刪除电子著作信息錄入信息
     *
     * @param id 电子著作信息錄入主鍵
     * @return 結果
     */
    @Override
    public int deleteElectronicRecordInfoById(Long id) {
        return electronicRecordInfoMapper.deleteElectronicRecordInfoById(id);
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
        return electronicRecordInfoMapper.batchUpdateStatus(ids, status, auditBy, releaseBy);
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
                String bookName = ExcelUtil.getCellValue(row, 0).toString();
                if (StringUtils.isEmpty(bookName)) {
                    errorReason.append("書名為空;");
                }
                String seriesBookName = ExcelUtil.getCellValue(row, 1).toString();
                if (StringUtils.isEmpty(bookName)) {
                    errorReason.append("叢書名為空;");
                }
                String ISBN = ExcelUtil.getCellValue(row, 2).toString();
                if (StringUtils.isEmpty(bookName)) {
                    errorReason.append("ISBN為空;");
                }
                String author = ExcelUtil.getCellValue(row, 3).toString();
                if (StringUtils.isEmpty(author)) {
                    errorReason.append("作者為空;");
                }
                String publishingHouse = ExcelUtil.getCellValue(row, 4).toString();
                if (StringUtils.isEmpty(publishingHouse)) {
                    errorReason.append("出版社為空;");
                }
                String publishingDate = ExcelUtil.getCellValue(row, 5).toString();
                if (StringUtils.isEmpty(publishingDate)) {
                    errorReason.append("版次為空;");
                }
                String generalCalledId = DictUtils.getDictValue("bamboo_slips_general_called", ExcelUtil.getCellValue(row, 6).toString());
                if (StringUtils.isEmpty(generalCalledId)) {
                    errorReason.append("簡牘通稱值無效;");
                }
                String categoryId = DictUtils.getDictValue("electronic_record_category", ExcelUtil.getCellValue(row, 7).toString());
                if (StringUtils.isEmpty(categoryId)) {
                    errorReason.append("分類值無效;");
                }
                String pagination = ExcelUtil.getCellValue(row, 8).toString();
                if (StringUtils.isEmpty(pagination)) {
                    errorReason.append("頁碼為空;");
                }
                String themeWord = ExcelUtil.getCellValue(row, 9).toString();
//                if (StringUtils.isEmpty(themeWord)) {
//                    errorReason.append("主題詞為空;");
//                }
                String classifyNumber = ExcelUtil.getCellValue(row, 10).toString();
//                if (StringUtils.isEmpty(classifyNumber)) {
//                    errorReason.append("中圖分類號為空;");
//                }
                String subjectCode = ExcelUtil.getCellValue(row, 11).toString();
//                if (StringUtils.isEmpty(subjectCode)) {
//                    errorReason.append("學科編號為空;");
//                }
                String excerpt = ExcelUtil.getCellValue(row, 12).toString();
//                if (StringUtils.isEmpty(excerpt)) {
//                    errorReason.append("摘要為空;");
//                }
                XSSFPictureData image = ExcelUtil.getSheetPicturesXlsx(sheet, i, 13);
                String coverImage = null;
                if (Objects.isNull(image)) {
                    errorReason.append("封面為空;");
                } else {
                    byte[] data = image.getData();
                    String filePath = RuoYiConfig.getUploadPath();
                    coverImage = FileUtils.writeBytes(data, filePath);
                }
                if (StringUtils.isNotEmpty(errorReason)) {
                    fail.setReason(errorReason.toString());
                    failData.add(fail);
                } else {
                    ElectronicRecordInfo electronicRecordInfo = new ElectronicRecordInfo();
                    electronicRecordInfo.setBookName(bookName);
                    electronicRecordInfo.setSeriesBookName(seriesBookName);
                    electronicRecordInfo.setIsbn(ISBN);
                    electronicRecordInfo.setAuthor(author);
                    electronicRecordInfo.setPublishingHouse(publishingHouse);
                    electronicRecordInfo.setPublishingDate(publishingDate);
                    electronicRecordInfo.setPagination(pagination);
                    electronicRecordInfo.setCategoryId(categoryId);
                    electronicRecordInfo.setThemeWord(themeWord);
                    electronicRecordInfo.setClassifyNumber(classifyNumber);
                    electronicRecordInfo.setExcerpt(excerpt);
                    electronicRecordInfo.setCoverImage(coverImage);
                    successData.add(electronicRecordInfo);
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
