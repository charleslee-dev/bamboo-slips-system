package com.ruoyi.system.service.impl;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.SysUserSearchRecord;
import com.ruoyi.system.mapper.UserSearchRecordMapper;
import com.ruoyi.system.service.UserSearchRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserSearchRecordServiceImpl implements UserSearchRecordService {

    @Autowired
    private UserSearchRecordMapper userSearchRecordMapper;

    @Override
    public void insertSearchRecord(Integer type, Object requestParams, Object result) {
        SysUserSearchRecord sysUserSearchRecord = new SysUserSearchRecord();
        sysUserSearchRecord.setSearchType(type);
        sysUserSearchRecord.setSearchParams(JSON.toJSONString(requestParams));
        sysUserSearchRecord.setSearchResult(JSON.toJSONString(result));
//        sysUserSearchRecord.setSearchBy(SecurityUtils.getUsername());
        userSearchRecordMapper.insert(sysUserSearchRecord);
    }
}
