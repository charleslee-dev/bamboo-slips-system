package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.CharacterPattern;

/**
 * 文字字形信息录入Service接口
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public interface ICharacterPatternService
{
    /**
     * 查询文字字形信息录入
     *
     * @param id 文字字形信息录入主键
     * @return 文字字形信息录入
     */
    public CharacterPattern selectCharacterPatternById(Long id);

    /**
     * 查询文字字形信息录入列表
     *
     * @param characterPattern 文字字形信息录入
     * @return 文字字形信息录入集合
     */
    public List<CharacterPattern> selectCharacterPatternList(CharacterPattern characterPattern);

    /**
     * 新增文字字形信息录入
     *
     * @param characterPattern 文字字形信息录入
     * @return 结果
     */
    public int insertCharacterPattern(CharacterPattern characterPattern);

    /**
     * 修改文字字形信息录入
     *
     * @param characterPattern 文字字形信息录入
     * @return 结果
     */
    public int updateCharacterPattern(CharacterPattern characterPattern);

    /**
     * 批量刪除文字字形信息录入
     *
     * @param ids 需要刪除的文字字形信息录入主键集合
     * @return 结果
     */
    public int deleteCharacterPatternByIds(Long[] ids);

    /**
     * 刪除文字字形信息录入信息
     *
     * @param id 文字字形信息录入主键
     * @return 结果
     */
    public int deleteCharacterPatternById(Long id);

    /**
     * 提交文字字形信息
     * @param ids
     * @param status
     * @return
     */
    int submitAudit(String ids, Integer status);

    /**
     * 校验批量信息
     *
     * @param file
     * @return
     */
    AjaxResult checkBatchData(String file);

    AjaxResult batchInsertCharacterPattern(List<CharacterPattern> characterPatterns);

    AjaxResult bambooSlipsImageMark(Long imgId);
}
