package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.CharacterPattern;
import com.ruoyi.system.domain.vo.search.CharacterPatternInfoVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.security.core.parameters.P;

/**
 * 文字字形信息录入Mapper接口
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public interface CharacterPatternMapper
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
     * 刪除文字字形信息录入
     *
     * @param id 文字字形信息录入主键
     * @return 结果
     */
    public int deleteCharacterPatternById(Long id);

    /**
     * 批量刪除文字字形信息录入
     *
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteCharacterPatternByIds(Long[] ids);

    int batchUpdateStatus(@Param ("ids") String ids, @Param("status") Integer status, @Param("auditBy") String auditBy, @Param("releaseBy") String releaseBy);

    Integer getCharacterPatternCodeByAssociationCode(@Param("associationCode") String associationCode,@Param("chineseCharacter") String chineseCharacter);

    void deleteByImgId(String markImgId);

    List<CharacterPattern> bambooSlipsImageMark(Long imgId);
}
