package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.BambooSlipsImage;

/**
 * 简牍影像Service接口
 * 
 * @author Charles Lee
 * @date 2023-06-06
 */
public interface IBambooSlipsImageService 
{
    /**
     * 查询简牍影像
     * 
     * @param id 简牍影像主键
     * @return 简牍影像
     */
    public BambooSlipsImage selectBambooSlipsImageById(Long id);

    /**
     * 查询简牍影像列表
     * 
     * @param bambooSlipsImage 简牍影像
     * @return 简牍影像集合
     */
    public List<BambooSlipsImage> selectBambooSlipsImageList(BambooSlipsImage bambooSlipsImage);

    /**
     * 新增简牍影像
     * 
     * @param bambooSlipsImage 简牍影像
     * @return 结果
     */
    public int insertBambooSlipsImage(BambooSlipsImage bambooSlipsImage);

    /**
     * 修改简牍影像
     * 
     * @param bambooSlipsImage 简牍影像
     * @return 结果
     */
    public int updateBambooSlipsImage(BambooSlipsImage bambooSlipsImage);

    /**
     * 批量刪除简牍影像
     * 
     * @param ids 需要刪除的简牍影像主键集合
     * @return 结果
     */
    public int deleteBambooSlipsImageByIds(Long[] ids);

    /**
     * 刪除简牍影像信息
     * 
     * @param id 简牍影像主键
     * @return 结果
     */
    public int deleteBambooSlipsImageById(Long id);

    /**
     * 校验批量信息
     * @param file
     * @return
     */
    AjaxResult checkBatchData(String file);
}
