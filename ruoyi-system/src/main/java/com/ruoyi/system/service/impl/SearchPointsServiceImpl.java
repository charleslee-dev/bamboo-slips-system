package com.ruoyi.system.service.impl;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.utils.DictUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.SysEndUserPointsRecord;
import com.ruoyi.system.mapper.ServiceUserPointsMapper;
import com.ruoyi.system.service.SearchPointsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SearchPointsServiceImpl implements SearchPointsService {

    @Autowired
    private ServiceUserPointsMapper mapper;

    @Override
    @Transactional
    public AjaxResult sign() {
        try {
            Long userId = SecurityUtils.getUserId();
            // 查询用户积分信息
            Integer userPoints = mapper.getUserPoints(userId);
            // 插入积分记录
            SysEndUserPointsRecord record = new SysEndUserPointsRecord();
            record.setEndUserId(userId);
            record.setType(DictUtils.getDictLabel("user_points_type", "用户签到"));
            record.setOptType("1");
            record.setOptPoints(10);
            Integer totalPoints = 10 + userPoints;
            record.setRestPoints(totalPoints);
            mapper.insertPointsRecord(record);
            // 修改用户积分
            mapper.updateUserPoints(userId, totalPoints);
        } catch (Exception e) {
            return AjaxResult.error("操作失败");
        }
        return AjaxResult.success();
    }

    @Override
    public List<SysEndUserPointsRecord> list() {
        return mapper.pointsRecordList(SecurityUtils.getUserId());
    }
}
