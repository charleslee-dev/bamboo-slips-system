package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.excelFile.ExcelData;
import com.ruoyi.common.utils.excelFile.ExcelFileUtil;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.LiteratureResource;
import com.ruoyi.system.domain.SysEndUser;
import com.ruoyi.system.domain.vo.BatchImportResultFailDataVo;
import com.ruoyi.system.domain.vo.BatchImportResultVo;
import com.ruoyi.system.domain.vo.LiteratureResourceMyContributeVo;
import com.ruoyi.system.mapper.LiteratureResourceMapper;
import com.ruoyi.system.mapper.SysEndUserMapper;
import com.ruoyi.system.service.ILiteratureResourceService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 文献资源Service业务层处理
 *
 * @author Charles Lee
 * @date 2023-06-13
 */
@Service
public class LiteratureResourceServiceImpl implements ILiteratureResourceService {
    @Autowired
    private LiteratureResourceMapper literatureResourceMapper;
    @Autowired
    private SysEndUserMapper endUserMapper;

    /**
     * 查询文献资源
     *
     * @param id 文献资源主键
     * @return 文献资源
     */
    @Override
    public LiteratureResource selectLiteratureResourceById(Long id) {
        LiteratureResource info = literatureResourceMapper.selectLiteratureResourceById(id);
        if (info.getContributeFlag().equals("1") && null != info.getContributeBy()){
            SysEndUser sysEndUser = endUserMapper.selectSysEndUserById(info.getContributeBy());
            if (!Objects.isNull(sysEndUser)){
                info.setContributeByName(sysEndUser.getUserName());
            }
        }
        return info;
    }

    /**
     * 查询文献资源列表
     *
     * @param literatureResource 文献资源
     * @return 文献资源
     */
    @Override
    public List<LiteratureResource> selectLiteratureResourceList(LiteratureResource literatureResource) {
        List<LiteratureResource> list = literatureResourceMapper.selectLiteratureResourceList(literatureResource);
        list.forEach(l -> {
            if (l.getContributeFlag().equals("1") && null != l.getContributeBy()){
                SysEndUser sysEndUser = endUserMapper.selectSysEndUserById(l.getContributeBy());
                if (!Objects.isNull(sysEndUser)){
                    l.setContributeByName(sysEndUser.getUserName());
                }
            }
        });
        return list;
    }

    /**
     * 新增文献资源
     *
     * @param literatureResource 文献资源
     * @return 结果
     */
    @Override
    public int insertLiteratureResource(LiteratureResource literatureResource) {
        if (StringUtils.isEmpty(literatureResource.getContributeFlag())) {
            literatureResource.setContributeFlag("0");
        } else if (literatureResource.getContributeFlag().equals("1")) {
            literatureResource.setContributeBy(SecurityUtils.getUserId());
        }
        String username = SecurityUtils.getUsername();
        literatureResource.setCreateBy(username);
        return literatureResourceMapper.insertLiteratureResource(literatureResource);
    }

    /**
     * 修改文献资源
     *
     * @param literatureResource 文献资源
     * @return 结果
     */
    @Override
    public int updateLiteratureResource(LiteratureResource literatureResource) {
        literatureResource.setUpdateBy(SecurityUtils.getUsername());
        return literatureResourceMapper.updateLiteratureResource(literatureResource);
    }

    /**
     * 批量刪除文献资源
     *
     * @param ids 需要刪除的文献资源主键
     * @return 结果
     */
    @Override
    public int deleteLiteratureResourceByIds(Long[] ids) {
        return literatureResourceMapper.deleteLiteratureResourceByIds(ids);
    }

    /**
     * 刪除文献资源信息
     *
     * @param id 文献资源主键
     * @return 结果
     */
    @Override
    public int deleteLiteratureResourceById(Long id) {
        return literatureResourceMapper.deleteLiteratureResourceById(id);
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
        return literatureResourceMapper.batchUpdateStatus(ids, status, auditBy, releaseBy);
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
                    errorReason.append("题名;");
                }
                String author = ExcelUtil.getCellValue(row, 1).toString();
//                if (StringUtils.isEmpty(author)) {
//                    errorReason.append("作者為空;");
//                }
                String authorUnit = ExcelUtil.getCellValue(row, 2).toString();
//                if (StringUtils.isEmpty(authorUnit)) {
//                    errorReason.append("作者單位為空;");
//                }
                String source = ExcelUtil.getCellValue(row, 3).toString();
                if (StringUtils.isEmpty(source)) {
                    errorReason.append("來源為空;");
                }
                String publishDateStr = ExcelUtil.getCellValue(row, 4).toString();
                Date publishDate = null;
                if (StringUtils.isEmpty(publishDateStr)) {
                    errorReason.append("发表时间為空;");
                } else {
                    try {
                        publishDate = DateUtils.parseDate(publishDateStr);
                    } catch (Exception e) {
                        errorReason.append("发表时间格式錯誤;");
                    }
                }
                String excerpt = ExcelUtil.getCellValue(row, 5).toString();
                if (StringUtils.isEmpty(excerpt)) {
                    errorReason.append("摘要為空;");
                }
                String keyWord = ExcelUtil.getCellValue(row, 6).toString();
                if (StringUtils.isEmpty(keyWord)) {
                    errorReason.append("關鍵詞為空;");
                }
                String funded = ExcelUtil.getCellValue(row, 7).toString();
                String topic = ExcelUtil.getCellValue(row, 8).toString();
                String album = ExcelUtil.getCellValue(row, 9).toString();
                String specialTopic = ExcelUtil.getCellValue(row, 10).toString();
                String pagination = ExcelUtil.getCellValue(row, 11).toString();
                String pageNumber = ExcelUtil.getCellValue(row, 12).toString();
                String categoryNumber = ExcelUtil.getCellValue(row, 13).toString();
                if (StringUtils.isEmpty(categoryNumber)) {
                    errorReason.append("分类号為空;");
                }
                String size = ExcelUtil.getCellValue(row, 14).toString();
                String typeId = DictUtils.getDictValue("literature_resource_type", ExcelUtil.getCellValue(row, 15).toString());
                if (StringUtils.isEmpty(typeId)) {
                    errorReason.append("文献类别值無效;");
                }
                String annex = ExcelUtil.getCellValue(row, 16).toString();
                String additionalFields1 = ExcelUtil.getCellValue(row, 17).toString();
                String additionalFields2 = ExcelUtil.getCellValue(row, 18).toString();
                String additionalFields3 = ExcelUtil.getCellValue(row, 19).toString();
                if (StringUtils.isNotEmpty(errorReason)) {
                    fail.setReason(errorReason.toString());
                    failData.add(fail);
                } else {
                    LiteratureResource literatureResource = new LiteratureResource();
                    literatureResource.setName(name);
                    literatureResource.setAuthor(author);
                    literatureResource.setAuthorUnit(authorUnit);
                    literatureResource.setSource(source);
                    literatureResource.setPublishDate(publishDate);
                    literatureResource.setExcerpt(excerpt);
                    literatureResource.setKeyWord(keyWord);
                    literatureResource.setFunded(funded);
                    literatureResource.setTopic(topic);
                    literatureResource.setAlbum(album);
                    literatureResource.setSpecialTopic(specialTopic);
                    literatureResource.setPagination(pagination);
                    literatureResource.setPageNumber(pageNumber);
                    literatureResource.setCategoryNumber(categoryNumber);
                    literatureResource.setSize(size);
                    literatureResource.setTypeId(typeId);
                    literatureResource.setAnnex(annex);
                    literatureResource.setAdditionalFields1(additionalFields1);
                    literatureResource.setAdditionalFields2(additionalFields2);
                    literatureResource.setAdditionalFields3(additionalFields3);
                    successData.add(literatureResource);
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
    public List<LiteratureResourceMyContributeVo> myContribute() {
        return literatureResourceMapper.myContribute(SecurityUtils.getUserId());
    }
}
