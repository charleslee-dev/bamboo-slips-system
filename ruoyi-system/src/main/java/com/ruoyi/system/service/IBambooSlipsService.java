package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.BambooSlips;

/**
 * 简牍信息录入Service接口
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public interface IBambooSlipsService
{
    /**
     * 查询简牍信息录入
     *
     * @param id 简牍信息录入主键
     * @return 简牍信息录入
     */
    public BambooSlips selectBambooSlipsById(Long id);

    /**
     * 查询简牍信息录入列表
     *
     * @param bambooSlips 简牍信息录入
     * @return 简牍信息录入集合
     */
    public List<BambooSlips> selectBambooSlipsList(BambooSlips bambooSlips);

    /**
     * 新增简牍信息录入
     *
     * @param bambooSlips 简牍信息录入
     * @return 结果
     */
    public AjaxResult insertBambooSlips(BambooSlips bambooSlips);

    /**
     * 修改简牍信息录入
     *
     * @param bambooSlips 简牍信息录入
     * @return 结果
     */
    public AjaxResult updateBambooSlips(BambooSlips bambooSlips);

    /**
     * 批量刪除简牍信息录入
     *
     * @param ids 需要刪除的简牍信息录入主键集合
     * @return 结果
     */
    public AjaxResult deleteBambooSlipsByIds(Long[] ids);

    /**
     * 刪除简牍信息录入信息
     *
     * @param id 简牍信息录入主键
     * @return 结果
     */
    public int deleteBambooSlipsById(Long id);

    /**
     * 提交简牍信息
     * @param ids
     * @return
     */
    int submitAudit(String ids, Integer status);

    /**
     * 校验批量信息
     * @param file
     * @return
     */
    AjaxResult checkBatchData(String file);
}
