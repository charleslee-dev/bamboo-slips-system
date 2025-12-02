package com.ruoyi.framework.web.service;

import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.domain.model.LoginUser;
import com.ruoyi.common.utils.MessageUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.ip.IpUtils;
import com.ruoyi.framework.manager.AsyncManager;
import com.ruoyi.framework.manager.factory.AsyncFactory;
import com.ruoyi.system.domain.SysEndUser;
import com.ruoyi.system.domain.vo.LoginEndUser;
import com.ruoyi.system.domain.vo.search.EndUserLoginVo;
import com.ruoyi.system.mapper.SysEndUserMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
public class SysEndUserService {

    @Autowired
    private SysEndUserMapper sysEndUserMapper;
    @Autowired
    private TokenService tokenService;

    public AjaxResult login(EndUserLoginVo vo) {
        if (StringUtils.isEmpty(vo.getPhone())) {
            return AjaxResult.error("請輸入用戶名、電子郵箱或手機號碼");
        }
        if (StringUtils.isEmpty(vo.getPassword())) {
            return AjaxResult.error("請輸入密碼");
        }
        SysEndUser sysEndUser = sysEndUserMapper.getUserByName(vo.getPhone());
        if (Objects.isNull(sysEndUser)) {
            sysEndUser = sysEndUserMapper.getUserByPhone(vo.getPhone());
            if (Objects.isNull(sysEndUser)) {
                sysEndUser = sysEndUserMapper.getUserByEmail(vo.getPhone());
                if (Objects.isNull(sysEndUser)){
                    return AjaxResult.error("賬號不存在或賬號密碼錯誤");
                }
            }
        }
        if (sysEndUser.getStatus().equals("0")) {
            return AjaxResult.error("您的賬號正在審核中，請聯係管理員");
        }
        if (!SecurityUtils.matchesPassword(vo.getPassword(), sysEndUser.getPassword())) {
            return AjaxResult.error("用戶不存在或賬號密碼錯誤");
        }
        sysEndUserMapper.login(sysEndUser.getId(), IpUtils.getIpAddr());
        LoginEndUser loginEndUser = new LoginEndUser();
        BeanUtils.copyProperties(sysEndUser, loginEndUser);
        Map<String, Object> res = new HashMap<>(2);
        res.put("user", sysEndUser);
        LoginUser loginUser = new LoginUser();
        SysUser sysUser = new SysUser();
        sysUser.setUserId(sysEndUser.getId());
        sysUser.setUserName(sysEndUser.getUserName());
        sysUser.setPhonenumber(sysEndUser.getPhone());
        loginUser.setUserId(sysEndUser.getId());
        loginUser.setUser(sysUser);
        String token = tokenService.createToken(loginUser);
        AsyncManager.me().execute(AsyncFactory.recordLogininfor(sysEndUser.getUserName(), Constants.LOGIN_SUCCESS, MessageUtils.message("user.login.success")));
        res.put("token", token);
        return AjaxResult.success(res);
    }
}
