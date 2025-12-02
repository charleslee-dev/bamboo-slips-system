package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.SysEndUserPointsRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ServiceUserPointsMapper {

    Integer getUserPoints(@Param("userId") Long userId);

    void insertPointsRecord(SysEndUserPointsRecord record);

    void updateUserPoints(@Param("userId") Long userId, @Param("points") Integer points);

    List<SysEndUserPointsRecord> pointsRecordList(@Param("userId") Long userId);
}
