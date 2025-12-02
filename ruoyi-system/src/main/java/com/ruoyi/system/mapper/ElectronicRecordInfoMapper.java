package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.ElectronicRecordInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 电子著作信息录入Mapper接口
 *
 * @author Charles Lee
 * @date 2023-06-12
 */
public interface ElectronicRecordInfoMapper {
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
     * 刪除电子著作信息录入
     *
     * @param id 电子著作信息录入主键
     * @return 结果
     */
    public int deleteElectronicRecordInfoById(Long id);

    /**
     * 批量刪除电子著作信息录入
     *
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteElectronicRecordInfoByIds(Long[] ids);

    int batchUpdateStatus(@Param ("ids") String ids, @Param ("status") Integer status, @Param ("auditBy") String auditBy, @Param ("releaseBy") String releaseBy);
}
