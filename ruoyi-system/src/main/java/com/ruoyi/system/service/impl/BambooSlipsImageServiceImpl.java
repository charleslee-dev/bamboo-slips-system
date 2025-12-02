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
import com.ruoyi.system.domain.BambooSlipsImage;
import com.ruoyi.system.domain.vo.BatchImportResultFailDataVo;
import com.ruoyi.system.domain.vo.BatchImportResultVo;
import com.ruoyi.system.mapper.BambooSlipsImageMapper;
import com.ruoyi.system.mapper.BambooSlipsMapper;
import com.ruoyi.system.service.IBambooSlipsImageService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFPictureData;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 簡牘影像Service業務層處理
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@Service
public class BambooSlipsImageServiceImpl implements IBambooSlipsImageService {
    @Autowired
    private BambooSlipsImageMapper bambooSlipsImageMapper;
    @Autowired
    private BambooSlipsMapper bambooSlipsMapper;

    /**
     * 查詢簡牘影像
     *
     * @param id 簡牘影像主鍵
     * @return 簡牘影像
     */
    @Override
    public BambooSlipsImage selectBambooSlipsImageById(Long id) {
        return bambooSlipsImageMapper.selectBambooSlipsImageById(id);
    }

    /**
     * 查詢簡牘影像列表
     *
     * @param bambooSlipsImage 簡牘影像
     * @return 簡牘影像
     */
    @Override
    public List<BambooSlipsImage> selectBambooSlipsImageList(BambooSlipsImage bambooSlipsImage) {
        return bambooSlipsImageMapper.selectBambooSlipsImageList(bambooSlipsImage);
    }

    /**
     * 新增簡牘影像
     *
     * @param bambooSlipsImage 簡牘影像
     * @return 結果
     */
    @Override
    public int insertBambooSlipsImage(BambooSlipsImage bambooSlipsImage) {
        if (!Objects.isNull(bambooSlipsImage.getId())) {
            return updateBambooSlipsImage(bambooSlipsImage);
        }
        bambooSlipsImage.setName(joinImageName(bambooSlipsImage.getType(), bambooSlipsImage.getDirection()));
        bambooSlipsImage.setCreateBy(SecurityUtils.getUsername());
        return bambooSlipsImageMapper.insertBambooSlipsImage(bambooSlipsImage);
    }

    /**
     * 修改簡牘影像
     *
     * @param bambooSlipsImage 簡牘影像
     * @return 結果
     */
    @Override
    public int updateBambooSlipsImage(BambooSlipsImage bambooSlipsImage) {
        if (StringUtils.isEmpty(bambooSlipsImage.getUrl())){
            return deleteBambooSlipsImageById(bambooSlipsImage.getId());
        }
        bambooSlipsImage.setName(joinImageName(bambooSlipsImage.getType(), bambooSlipsImage.getDirection()));
        return bambooSlipsImageMapper.updateBambooSlipsImage(bambooSlipsImage);
    }

    /**
     * 批量刪除簡牘影像
     *
     * @param ids 需要刪除的簡牘影像主鍵
     * @return 結果
     */
    @Override
    public int deleteBambooSlipsImageByIds(Long[] ids) {
        return bambooSlipsImageMapper.deleteBambooSlipsImageByIds(ids);
    }

    /**
     * 刪除簡牘影像信息
     *
     * @param id 簡牘影像主鍵
     * @return 結果
     */
    @Override
    public int deleteBambooSlipsImageById(Long id) {
        return bambooSlipsImageMapper.deleteBambooSlipsImageById(id);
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
                Long bambooSlipsId = null;
                if (StringUtils.isEmpty(code)) {
                    errorReason.append("簡號為空;");
                } else {
                    Long id = bambooSlipsMapper.getIdByCode(code);
                    if (Objects.isNull(id)) {
                        errorReason.append("無效的簡號;");
                    } else {
                        Integer status = bambooSlipsMapper.getStatusById(id);
                        if (status != 1) {
                            errorReason.append("該簡號當前狀態異常;");
                        } else {
                            bambooSlipsId = id;
                        }
                    }
                }
                String type = DictUtils.getDictValue("bamboo_slips_image_type", ExcelUtil.getCellValue(row, 1).toString());
                if (StringUtils.isEmpty(type)) {
                    errorReason.append("影像類型值無效;");
                }
                String direction = DictUtils.getDictValue("bamboo_slips_image_direction", ExcelUtil.getCellValue(row, 2).toString());
                if (StringUtils.isEmpty(type)) {
                    errorReason.append("影像方向值無效;");
                }
                StringBuilder fileUrls = new StringBuilder();
                XSSFPictureData image1 = ExcelUtil.getSheetPicturesXlsx(sheet, i, 3);
                if (!Objects.isNull(image1)) {
                    byte[] data = image1.getData();
                    if (FileUtils.checkByteSize(data, 1)) {
                        errorReason.append("影像-1大於1MB;");
                    } else {
                        String filePath = RuoYiConfig.getUploadPath();
                        String fileName = FileUtils.writeBytes(data, filePath);
                        fileUrls.append(fileName);
                    }
                }
                XSSFPictureData image2 = ExcelUtil.getSheetPicturesXlsx(sheet, i, 4);
                if (!Objects.isNull(image2)) {
                    byte[] data = image2.getData();
                    if (FileUtils.checkByteSize(data, 1)) {
                        errorReason.append("影像-2大於1MB;");
                    } else {
                        String filePath = RuoYiConfig.getUploadPath();
                        String fileName = FileUtils.writeBytes(data, filePath);
                        fileUrls.append(",").append(fileName);
                    }
                }
                XSSFPictureData image3 = ExcelUtil.getSheetPicturesXlsx(sheet, i, 5);
                if (!Objects.isNull(image3)) {
                    byte[] data = image3.getData();
                    if (FileUtils.checkByteSize(data, 1)) {
                        errorReason.append("影像-3大於1MB;");
                    } else {
                        String filePath = RuoYiConfig.getUploadPath();
                        String fileName = FileUtils.writeBytes(data, filePath);
                        fileUrls.append(",").append(fileName);
                    }
                }
                if (StringUtils.isEmpty(fileUrls)) {
                    errorReason.append("至少一張影像;");
                }
                if (StringUtils.isNotEmpty(errorReason)) {
                    fail.setReason(errorReason.toString());
                    failData.add(fail);
                } else {
                    BambooSlipsImage bambooSlipsImage = new BambooSlipsImage();
                    bambooSlipsImage.setBambooSlipsId(bambooSlipsId);
                    bambooSlipsImage.setType(type);
                    bambooSlipsImage.setDirection(direction);
                    Long id = bambooSlipsImageMapper.getIdByCondizione(bambooSlipsImage);
                    bambooSlipsImage.setId(id);
                    bambooSlipsImage.setUrl(fileUrls.toString());
                    successData.add(bambooSlipsImage);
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

    private String joinImageName(String type, String direction) {
        String bambooSlipsImageType = DictUtils.getDictLabel("bamboo_slips_image_type", type);
        String bambooSlipsImageDirection = DictUtils.getDictLabel("bamboo_slips_image_direction", direction);
        return bambooSlipsImageType + "-" + bambooSlipsImageDirection;
    }
}
