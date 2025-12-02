package com.ruoyi.system.service;

import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.domain.SysEndUser;
import com.ruoyi.system.domain.vo.EndUserActiveVo;
import com.ruoyi.system.domain.vo.EndUserRegisterVo;
import com.ruoyi.system.domain.vo.EndUserUpdatePwdVo;
import com.ruoyi.system.domain.vo.SysEndUserAuditCancelVo;

import java.util.List;

/**
 * 網站用戶Service接口
 *
 * @author Charles Lee
 * @date 2023-06-26
 */
public interface ISysEndUserService {
    /**
     * 查询網站用戶
     *
     * @param id 網站用戶主键
     * @return 網站用戶
     */
    public SysEndUser selectSysEndUserById(Long id);

    /**
     * 查询網站用戶列表
     *
     * @param sysEndUser 網站用戶
     * @return 網站用戶集合
     */
    public List<SysEndUser> selectSysEndUserList(SysEndUser sysEndUser);

    /**
     * 新增網站用戶
     *
     * @param sysEndUser 網站用戶
     * @return 结果
     */
    public AjaxResult insertSysEndUser(SysEndUser sysEndUser);

    /**
     * 修改網站用戶
     *
     * @param sysEndUser 網站用戶
     * @return 结果
     */
    public AjaxResult updateSysEndUser(SysEndUser sysEndUser);

    /**
     * 批量刪除網站用戶
     *
     * @param ids 需要刪除的網站用戶主键集合
     * @return 结果
     */
    public AjaxResult deleteSysEndUserByIds(Long id);

    /**
     * 刪除網站用戶信息
     *
     * @param id 網站用戶主键
     * @return 结果
     */
    public int deleteSysEndUserById(Long id);

    AjaxResult register(EndUserRegisterVo vo);

    AjaxResult active(EndUserActiveVo vo);

    AjaxResult updatePwd(EndUserUpdatePwdVo vo);

    AjaxResult resetPwd(Long userId, String password);

    AjaxResult updateStatus(SysEndUserAuditCancelVo vo);

    AjaxResult sendRegisterCode(String email);

    AjaxResult sendForgetPwdCode(String email);

    AjaxResult forgetPassword(String email, String password, String code);

    AjaxResult unlock(String code, String uuid, String ipAddress);
}
