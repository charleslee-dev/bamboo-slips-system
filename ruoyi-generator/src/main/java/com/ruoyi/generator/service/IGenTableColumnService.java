package com.ruoyi.generator.service;

import java.util.List;
import com.ruoyi.generator.domain.GenTableColumn;

/**
 * 業務字段 服務層
 *
 * @author ruoyi
 */
public interface IGenTableColumnService
{
    /**
     * 查詢業務字段列表
     *
     * @param tableId 業務字段編號
     * @return 業務字段集合
     */
    public List<GenTableColumn> selectGenTableColumnListByTableId(Long tableId);

    /**
     * 新增業務字段
     *
     * @param genTableColumn 業務字段信息
     * @return 結果
     */
    public int insertGenTableColumn(GenTableColumn genTableColumn);

    /**
     * 修改業務字段
     *
     * @param genTableColumn 業務字段信息
     * @return 結果
     */
    public int updateGenTableColumn(GenTableColumn genTableColumn);

    /**
     * 刪除業務字段信息
     *
     * @param ids 需要刪除的數據ID
     * @return 結果
     */
    public int deleteGenTableColumnByIds(String ids);
}
