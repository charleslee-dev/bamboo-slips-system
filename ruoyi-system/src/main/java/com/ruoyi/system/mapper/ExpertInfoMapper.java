package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ExpertInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 专家信息录入Mapper接口
 * 
 * @author Charles Lee
 * @date 2023-06-06
 */
public interface ExpertInfoMapper 
{
    /**
     * 查询专家信息录入
     * 
     * @param id 专家信息录入主键
     * @return 专家信息录入
     */
    public ExpertInfo selectExpertInfoById(Long id);

    /**
     * 查询专家信息录入列表
     * 
     * @param expertInfo 专家信息录入
     * @return 专家信息录入集合
     */
    public List<ExpertInfo> selectExpertInfoList(ExpertInfo expertInfo);

    /**
     * 新增专家信息录入
     * 
     * @param expertInfo 专家信息录入
     * @return 结果
     */
    public int insertExpertInfo(ExpertInfo expertInfo);

    /**
     * 修改专家信息录入
     * 
     * @param expertInfo 专家信息录入
     * @return 结果
     */
    public int updateExpertInfo(ExpertInfo expertInfo);

    /**
     * 刪除专家信息录入
     * 
     * @param id 专家信息录入主键
     * @return 结果
     */
    public int deleteExpertInfoById(Long id);

    /**
     * 批量刪除专家信息录入
     * 
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteExpertInfoByIds(Long[] ids);

    int batchUpdateStatus(@Param ("ids") String ids, @Param ("status") Integer status, @Param ("auditBy") String auditBy, @Param ("releaseBy") String releaseBy);
}
