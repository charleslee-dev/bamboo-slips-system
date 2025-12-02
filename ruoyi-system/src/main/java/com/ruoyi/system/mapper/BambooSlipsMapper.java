package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.system.BambooSlipsAnnotation;
import com.ruoyi.system.domain.BambooSlips;
import org.apache.ibatis.annotations.Param;

/**
 * 简牍信息录入Mapper接口
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public interface BambooSlipsMapper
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
    public int insertBambooSlips(BambooSlips bambooSlips);

    /**
     * 修改简牍信息录入
     *
     * @param bambooSlips 简牍信息录入
     * @return 结果
     */
    public int updateBambooSlips(BambooSlips bambooSlips);

    /**
     * 刪除简牍信息录入
     *
     * @param id 简牍信息录入主键
     * @return 结果
     */
    public int deleteBambooSlipsById(Long id);

    /**
     * 批量刪除简牍信息录入
     *
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteBambooSlipsByIds(Long[] ids);

    int batchUpdateStatus(@Param("ids") String ids, @Param("status") Integer status, @Param("auditBy") String auditBy, @Param("releaseBy") String releaseBy);

    Long getIdByCode(String code);

    Integer getStatusById(Long id);

    void batchInsertAnnotation(List<BambooSlipsAnnotation> annotations);

    void deleteAnnotation(Long id);
    void deleteAnnotationByIds(Long[] ids);

    List<BambooSlipsAnnotation> getAnnotationsById(Long id);
}
