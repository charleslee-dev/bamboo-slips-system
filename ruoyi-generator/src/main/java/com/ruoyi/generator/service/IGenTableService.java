package com.ruoyi.generator.service;

import java.util.List;
import java.util.Map;
import com.ruoyi.generator.domain.GenTable;

/**
 * 業務 服務層
 *
 * @author ruoyi
 */
public interface IGenTableService
{
    /**
     * 查詢業務列表
     *
     * @param genTable 業務信息
     * @return 業務集合
     */
    public List<GenTable> selectGenTableList(GenTable genTable);

    /**
     * 查詢據庫列表
     *
     * @param genTable 業務信息
     * @return 數據庫表集合
     */
    public List<GenTable> selectDbTableList(GenTable genTable);

    /**
     * 查詢據庫列表
     *
     * @param tableNames 表名稱組
     * @return 數據庫表集合
     */
    public List<GenTable> selectDbTableListByNames(String[] tableNames);

    /**
     * 查詢所有表信息
     *
     * @return 表信息集合
     */
    public List<GenTable> selectGenTableAll();

    /**
     * 查詢業務信息
     *
     * @param id 業務ID
     * @return 業務信息
     */
    public GenTable selectGenTableById(Long id);

    /**
     * 修改業務
     *
     * @param genTable 業務信息
     * @return 結果
     */
    public void updateGenTable(GenTable genTable);

    /**
     * 刪除業務信息
     *
     * @param tableIds 需要刪除的表數據ID
     * @return 結果
     */
    public void deleteGenTableByIds(Long[] tableIds);

    /**
     * 導入表結構
     *
     * @param tableList 導入表列表
     */
    public void importGenTable(List<GenTable> tableList);

    /**
     * 預覽代碼
     *
     * @param tableId 表編號
     * @return 預覽數據列表
     */
    public Map<String, String> previewCode(Long tableId);

    /**
     * 生成代碼（下載方式）
     *
     * @param tableName 表名稱
     * @return 數據
     */
    public byte[] downloadCode(String tableName);

    /**
     * 生成代碼（自定義路徑）
     *
     * @param tableName 表名稱
     * @return 數據
     */
    public void generatorCode(String tableName);

    /**
     * 同步數據庫
     *
     * @param tableName 表名稱
     */
    public void synchDb(String tableName);

    /**
     * 批量生成代碼（下載方式）
     *
     * @param tableNames 表數組
     * @return 數據
     */
    public byte[] downloadCode(String[] tableNames);

    /**
     * 修改保存參數校驗
     *
     * @param genTable 業務信息
     */
    public void validateEdit(GenTable genTable);
}
