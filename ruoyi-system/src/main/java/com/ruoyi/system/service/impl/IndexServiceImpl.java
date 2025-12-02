package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.system.domain.vo.IndexTotalNumVo;
import com.ruoyi.system.mapper.IndexMapper;
import com.ruoyi.system.service.IndexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class IndexServiceImpl implements IndexService {

    @Autowired
    private IndexMapper indexMapper;

    @Override
    public AjaxResult totalNum() {
        IndexTotalNumVo indexTotalNumVo = indexMapper.totalNum();
        return AjaxResult.success(indexTotalNumVo);
    }

    @Override
    public AjaxResult bambooSlipsCount() {
        List<SysDictData> dicts = DictUtils.getDictCache("bamboo_slips_general_called");
        Map<String, List> map = new HashMap<>(2);
        if (dicts != null) {
            List<String> dictData = new ArrayList<>(dicts.size());
            List<Integer> countData = new ArrayList<>(dicts.size());
            dicts.forEach(dict -> {
                dictData.add(dict.getDictLabel());
                Integer count = indexMapper.getBambooSlipsCountByGeneralCalled(dict.getDictValue());
                countData.add(count);
            });
            map.put("dictData", dictData);
            map.put("countData", countData);
        }
        return AjaxResult.success(map);
    }

    @Override
    public AjaxResult searchCount() {
        Map<String, List> map = new HashMap<>(2);
        Date now = new Date();
        List<String> dateData = new ArrayList<>(7);
        for (int i = -6; i <= 0; i++) {
            Date day = DateUtils.getDateTimeByDays(now, i);
            dateData.add(DateUtils.parseDateToStr("yyyy-MM-dd", day));
        }
        List<Integer> countData = new ArrayList<>(7);
        dateData.forEach(date -> {
            Integer count = indexMapper.getSearchCountByDate(date);
            countData.add(count);
        });
        map.put("dateData", dateData);
        map.put("countData", countData);
        return AjaxResult.success(map);
    }

    @Override
    public AjaxResult totalNumRelease() {
        IndexTotalNumVo indexTotalNumVo = indexMapper.totalNumRelease();
        return AjaxResult.success(indexTotalNumVo);
    }

    @Override
    public AjaxResult searchTotal() {
        return AjaxResult.success(indexMapper.getSearchTotal());
    }

}
