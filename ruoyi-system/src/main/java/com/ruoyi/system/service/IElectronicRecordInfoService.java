package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.ElectronicRecordInfo;

/**
 * 电子著作信息录入Service接口
 * 
 * @author Charles Lee
 * @date 2023-06-12
 */
public interface IElectronicRecordInfoService 
{
    /**
     * 查询电子著作信息录入
     * 
     * @param id 电子著作信息录入主键
     * @return 电子著作信息录入
     */
    public ElectronicRecordInfo selectElectronicRecordInfoById(Long id);

    /**
     * 查询电子著作信息录入列表
     * 
     * @param electronicRecordInfo 电子著作信息录入
     * @return 电子著作信息录入集合
     */
    public List<ElectronicRecordInfo> selectElectronicRecordInfoList(ElectronicRecordInfo electronicRecordInfo);

    /**
     * 新增电子著作信息录入
     * 
     * @param electronicRecordInfo 电子著作信息录入
     * @return 结果
     */
    public int insertElectronicRecordInfo(ElectronicRecordInfo electronicRecordInfo);

    /**
     * 修改电子著作信息录入
     * 
     * @param electronicRecordInfo 电子著作信息录入
     * @return 结果
     */
    public int updateElectronicRecordInfo(ElectronicRecordInfo electronicRecordInfo);

    /**
     * 批量刪除电子著作信息录入
     * 
     * @param ids 需要刪除的电子著作信息录入主键集合
     * @return 结果
     */
    public int deleteElectronicRecordInfoByIds(Long[] ids);

    /**
     * 刪除电子著作信息录入信息
     * 
     * @param id 电子著作信息录入主键
     * @return 结果
     */
    public int deleteElectronicRecordInfoById(Long id);

    int submitAudit(String ids, Integer status);

    AjaxResult checkBatchData(String file);
}
