package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.web.service.SysEndUserService;
import com.ruoyi.system.domain.SysEndUser;
import com.ruoyi.system.domain.vo.EndUserActiveVo;
import com.ruoyi.system.domain.vo.EndUserRegisterVo;
import com.ruoyi.system.domain.vo.EndUserUpdatePwdVo;
import com.ruoyi.system.domain.vo.SysEndUserAuditCancelVo;
import com.ruoyi.system.domain.vo.search.EndUserLoginVo;
import com.ruoyi.system.service.ISysEndUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 網站用戶Controller
 *
 * @author Charles Lee
 * @date 2023-06-26
 */
@RestController
@RequestMapping("/end/user")
public class SysEndUserController extends BaseController {
    @Autowired
    private ISysEndUserService sysEndUserService;
    @Autowired
    private SysEndUserService sysEndUserService2;

    /**
     * 網站用戶登錄
     *
     * @param vo
     * @return
     */
    @PostMapping("/login")
    public AjaxResult login(@RequestBody EndUserLoginVo vo) {
        return sysEndUserService2.login(vo);
    }

    /**
     * 網站用戶註冊
     *
     * @param vo
     * @return
     */
    @PostMapping("/register")
    public AjaxResult register(@RequestBody @Validated EndUserRegisterVo vo) {
        return sysEndUserService.register(vo);
    }

    @GetMapping("/forgetPwd")
    public AjaxResult forgetPwd(@RequestParam String email,
                                @RequestParam String password,
                                @RequestParam String code) {
        return sysEndUserService.forgetPassword(email, password, code);
    }

    @GetMapping("/sendRegisterCode/{email}")
    public AjaxResult sendRegisterCode(@PathVariable String email) {
        return sysEndUserService.sendRegisterCode(email);
    }

    @GetMapping("/sendForgetPwdCode/{email}")
    public AjaxResult sendForgetPwdCode(@PathVariable String email) {
        return sysEndUserService.sendForgetPwdCode(email);
    }

    /**
     * 网站用户激活
     *
     * @param vo
     * @return
     */
    @PostMapping("/active")
    public AjaxResult active(@RequestBody @Validated EndUserActiveVo vo) {
        return sysEndUserService.active(vo);
    }

    @PostMapping("/updatePwd")
    public AjaxResult updatePwd(@RequestBody EndUserUpdatePwdVo vo) {
        return sysEndUserService.updatePwd(vo);
    }

    @GetMapping("/resetPwd/{userId}")
    public AjaxResult resetPwd(@PathVariable Long userId,
                               @RequestParam String password) {
        return sysEndUserService.resetPwd(userId, password);
    }

    /**
     *
     * 查詢網站用戶列表
     */
    @PreAuthorize("@ss.hasPermi('system:endUser:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysEndUser sysEndUser) {
        startPage();
        List<SysEndUser> list = sysEndUserService.selectSysEndUserList(sysEndUser);
        return getDataTable(list);
    }

    /**
     * 導出網站用戶列表
     */
    @PreAuthorize("@ss.hasPermi('system:endUser:export')")
    @Log(title = "網站用戶", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysEndUser sysEndUser) {
        List<SysEndUser> list = sysEndUserService.selectSysEndUserList(sysEndUser);
        ExcelUtil<SysEndUser> util = new ExcelUtil<SysEndUser>(SysEndUser.class);
        util.exportExcel(response, list, "網站用戶數據");
    }

    /**
     * 獲取網站用戶詳細信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(sysEndUserService.selectSysEndUserById(id));
    }

    /**
     * 新增網站用戶
     */
    @PreAuthorize("@ss.hasPermi('system:endUser:add')")
    @Log(title = "網站用戶", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysEndUser sysEndUser) {
        return sysEndUserService.insertSysEndUser(sysEndUser);
    }

    /**
     * 修改網站用戶
     */
    @Log(title = "網站用戶", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody SysEndUser sysEndUser) {
        return sysEndUserService.updateSysEndUser(sysEndUser);
    }

    @PostMapping("/updateStatus")
    public AjaxResult updateStatus(@RequestBody SysEndUserAuditCancelVo vo) {
        return sysEndUserService.updateStatus(vo);
    }

    /**
     * 刪除網站用戶
     */
    @PreAuthorize("@ss.hasPermi('system:endUser:remove')")
    @Log(title = "網站用戶", businessType = BusinessType.DELETE)
    @GetMapping("/delete/{id}")
    public AjaxResult remove(@PathVariable Long id) {
        return sysEndUserService.deleteSysEndUserByIds(id);
    }

    @Log(title = "網站用戶解锁", businessType = BusinessType.OTHER)
    @GetMapping("/unlock/{code}/{uuid}")
    public AjaxResult unlock(HttpServletRequest request,@PathVariable String code,@PathVariable String uuid) {
        String ipAddress = request.getRemoteAddr();
        return sysEndUserService.unlock(code,uuid,ipAddress);
    }
}
