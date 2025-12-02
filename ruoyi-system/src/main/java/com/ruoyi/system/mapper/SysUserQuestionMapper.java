package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysUserQuestion;
import com.ruoyi.system.domain.vo.SysUserQuestionVo;

/**
 * questionMapper接口
 *
 * @author lichengfeng
 * @date 2024-07-15
 */
public interface SysUserQuestionMapper
{
    /**
     * 查询question
     *
     * @param id question主键
     * @return question
     */
    public SysUserQuestion selectSysUserQuestionById(Long id);

    /**
     * 查询question列表
     *
     * @param sysUserQuestion question
     * @return question集合
     */
    public List<SysUserQuestionVo> selectSysUserQuestionList(SysUserQuestion sysUserQuestion);

    /**
     * 新增question
     *
     * @param sysUserQuestion question
     * @return 结果
     */
    public int insertSysUserQuestion(SysUserQuestion sysUserQuestion);

    /**
     * 修改question
     *
     * @param sysUserQuestion question
     * @return 结果
     */
    public int updateSysUserQuestion(SysUserQuestion sysUserQuestion);

    /**
     * 刪除question
     *
     * @param id question主键
     * @return 结果
     */
    public int deleteSysUserQuestionById(Long id);

    /**
     * 批量刪除question
     *
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteSysUserQuestionByIds(Long[] ids);
}
