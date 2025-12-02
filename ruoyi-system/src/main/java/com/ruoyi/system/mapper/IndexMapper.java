package com.ruoyi.system.mapper;

import com.ruoyi.system.domain.vo.IndexTotalNumVo;

public interface IndexMapper {
    IndexTotalNumVo totalNum();

    Integer getBambooSlipsCountByGeneralCalled(String dictValue);

    Integer getSearchCountByDate(String date);

    IndexTotalNumVo totalNumRelease();

    int getSearchTotal();
}
