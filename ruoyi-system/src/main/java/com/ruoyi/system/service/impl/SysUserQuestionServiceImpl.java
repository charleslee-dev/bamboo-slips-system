package com.ruoyi.system.service.impl;

import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.domain.SysUserQuestion;
import com.ruoyi.system.domain.vo.SysUserQuestionVo;
import com.ruoyi.system.mapper.SysUserQuestionMapper;
import com.ruoyi.system.service.ISysUserQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * questionService业务层处理
 *
 * @author lichengfeng
 * @date 2024-07-15
 */
@Service
public class SysUserQuestionServiceImpl implements ISysUserQuestionService {
    @Autowired
    private SysUserQuestionMapper sysUserQuestionMapper;

    /**
     * 查询question
     *
     * @param id question主键
     * @return question
     */
    @Override
    public SysUserQuestion selectSysUserQuestionById(Long id) {
        return sysUserQuestionMapper.selectSysUserQuestionById(id);
    }

    /**
     * 查询question列表
     *
     * @param sysUserQuestion question
     * @return question
     */
    @Override
    public List<SysUserQuestionVo> selectSysUserQuestionList(SysUserQuestion sysUserQuestion) {
        return sysUserQuestionMapper.selectSysUserQuestionList(sysUserQuestion);
    }

    /**
     * 新增question
     *
     * @param sysUserQuestion question
     * @return 结果
     */
    @Override
    public int insertSysUserQuestion(SysUserQuestion sysUserQuestion) {
        sysUserQuestion.setEndUserId(SecurityUtils.getUserId());
        return sysUserQuestionMapper.insertSysUserQuestion(sysUserQuestion);
    }

    /**
     * 修改question
     *
     * @param sysUserQuestion question
     * @return 结果
     */
    @Override
    public int updateSysUserQuestion(SysUserQuestion sysUserQuestion) {
        if (sysUserQuestion.getStatus().equals("1")){
            sysUserQuestion.setRealUser(SecurityUtils.getUserId().toString());
            sysUserQuestion.setRealTime(new Date());
        }
        return sysUserQuestionMapper.updateSysUserQuestion(sysUserQuestion);
    }

    /**
     * 批量刪除question
     *
     * @param ids 需要刪除的question主键
     * @return 结果
     */
    @Override
    public int deleteSysUserQuestionByIds(Long[] ids) {
        return sysUserQuestionMapper.deleteSysUserQuestionByIds(ids);
    }

    /**
     * 刪除question信息
     *
     * @param id question主键
     * @return 结果
     */
    @Override
    public int deleteSysUserQuestionById(Long id) {
        return sysUserQuestionMapper.deleteSysUserQuestionById(id);
    }
}
