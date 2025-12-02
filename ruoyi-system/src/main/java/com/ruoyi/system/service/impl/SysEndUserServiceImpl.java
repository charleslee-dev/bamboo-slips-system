package com.ruoyi.system.service.impl;

import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.constant.Constants;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.user.CaptchaException;
import com.ruoyi.common.exception.user.CaptchaExpireException;
import com.ruoyi.common.utils.*;
import com.ruoyi.system.domain.SysEndUser;
import com.ruoyi.system.domain.vo.EndUserActiveVo;
import com.ruoyi.system.domain.vo.EndUserRegisterVo;
import com.ruoyi.system.domain.vo.EndUserUpdatePwdVo;
import com.ruoyi.system.domain.vo.SysEndUserAuditCancelVo;
import com.ruoyi.system.mapper.SysEndUserMapper;
import com.ruoyi.system.service.ISysConfigService;
import com.ruoyi.system.service.ISysEndUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
 * 網站用戶Service業務層處理
 *
 * @author Charles Lee
 * @date 2023-06-26
 */
@Service
public class SysEndUserServiceImpl implements ISysEndUserService {

    @Autowired
    private SysEndUserMapper sysEndUserMapper;
    @Autowired
    private ThreadPoolTaskExecutor taskExecutor;
    @Autowired
    private RedisCache redisCache;
    @Autowired
    private EmailUtils emailUtils;
    @Autowired
    private ISysConfigService configService;

    /**
     * 查詢網站用戶
     *
     * @param id 網站用戶主鍵
     * @return 網站用戶
     */
    @Override
    public SysEndUser selectSysEndUserById(Long id) {
        return sysEndUserMapper.selectSysEndUserById(id);
    }

    /**
     * 查詢網站用戶列表
     *
     * @param sysEndUser 網站用戶
     * @return 網站用戶
     */
    @Override
    public List<SysEndUser> selectSysEndUserList(SysEndUser sysEndUser) {
        return sysEndUserMapper.selectSysEndUserList(sysEndUser);
    }

    /**
     * 新增網站用戶
     *
     * @param sysEndUser 網站用戶
     * @return 結果
     */
    @Override
    public AjaxResult insertSysEndUser(SysEndUser sysEndUser) {
        SysEndUser userByName = sysEndUserMapper.getUserByName(sysEndUser.getUserName());
        if (!Objects.isNull(userByName)) {
            return AjaxResult.error("該用戶名已存在");
        }
        SysEndUser userByEmail = sysEndUserMapper.getUserByEmail(sysEndUser.getEmail());
        if (!Objects.isNull(userByEmail)) {
            return AjaxResult.error("該郵箱已存在");
        }
        if (StringUtils.isNotEmpty(sysEndUser.getPhone())) {
            SysEndUser userByPhone = sysEndUserMapper.getUserByPhone(sysEndUser.getPhone());
            if (!Objects.isNull(userByPhone)) {
                return AjaxResult.error("該手機號碼已存在");
            }
        }
        sysEndUser.setPassword(SecurityUtils.encryptPassword(sysEndUser.getPassword()));
        sysEndUserMapper.insertSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    /**
     * 修改網站用戶
     *
     * @param sysEndUser 網站用戶
     * @return 結果
     */
    @Override
    public AjaxResult updateSysEndUser(SysEndUser sysEndUser) {
        // 校验手机号
        int count = sysEndUserMapper.checkPhone(sysEndUser);
        if (count > 0) {
            return AjaxResult.error("手機號碼已存在");
        }
        sysEndUser.setUpdateTime(DateUtils.getNowDate());
        sysEndUserMapper.updateSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    /**
     * 批量刪除網站用戶
     *
     * @param ids 需要刪除的網站用戶主鍵
     * @return 結果
     */
    @Override
    public AjaxResult deleteSysEndUserByIds(Long id) {
        SysEndUser sysEndUser = sysEndUserMapper.selectSysEndUserById(id);
        if (Objects.isNull(sysEndUser)) {
            return AjaxResult.error("用戶不存在");
        }
        sysEndUserMapper.deleteSysEndUserById(id);
        return AjaxResult.success();
    }

    /**
     * 刪除網站用戶信息
     *
     * @param id 網站用戶主鍵
     * @return 結果
     */
    @Override
    public int deleteSysEndUserById(Long id) {
        return sysEndUserMapper.deleteSysEndUserById(id);
    }

    @Override
    public AjaxResult register(EndUserRegisterVo vo) {
        if (vo.getCountry().equals("中國") && StringUtils.isEmpty(vo.getAddress())) {
            return AjaxResult.error("地址不能爲空");
        }
        SysEndUser userByName = sysEndUserMapper.getUserByName(vo.getUserName());
        if (!Objects.isNull(userByName)) {
            return AjaxResult.error("該用戶名已存在");
        }
        SysEndUser userByEmail = sysEndUserMapper.getUserByEmail(vo.getEmail());
        if (!Objects.isNull(userByEmail)) {
            return AjaxResult.error("該郵箱已存在");
        } else {
            Object code = redisCache.getCacheObject("sendRegisterCode:" + vo.getEmail());
            if (Objects.isNull(code)) {
                return AjaxResult.error("驗證碼已失效，請重新發送");
            } else {
                if (!code.toString().equals(vo.getValidateCode())) {
                    return AjaxResult.error("驗證碼錯誤，請核實后重試");
                }
            }
        }
        if (StringUtils.isNotEmpty(vo.getPhone())) {
            SysEndUser userByPhone = sysEndUserMapper.getUserByPhone(vo.getPhone());
            if (!Objects.isNull(userByPhone)) {
                return AjaxResult.error("該手機號碼已存在");
            }
        }
        SysEndUser sysEndUser = new SysEndUser();
        BeanUtils.copyProperties(vo, sysEndUser);
        sysEndUser.setPassword(SecurityUtils.encryptPassword(vo.getPassword()));
        sysEndUserMapper.insertSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult active(EndUserActiveVo vo) {
        SysEndUser userByPhone = sysEndUserMapper.getUserByPhone(vo.getPhone());
        if (!Objects.isNull(userByPhone)) {
            return AjaxResult.error("手機號碼已存在");
        }
        SysEndUser userByEmail = sysEndUserMapper.getUserByEmail(vo.getEmail());
        if (!Objects.isNull(userByEmail)) {
            return AjaxResult.error("郵箱已存在");
        }
        SysEndUser sysEndUser = sysEndUserMapper.selectSysEndUserById(vo.getId());
        BeanUtils.copyProperties(vo, sysEndUser);
        sysEndUser.setStatus("3");
        sysEndUserMapper.updateSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult updatePwd(EndUserUpdatePwdVo vo) {
        SysEndUser sysEndUser = sysEndUserMapper.selectSysEndUserById(vo.getUserId());
        if (!SecurityUtils.matchesPassword(vo.getOldPwd(), sysEndUser.getPassword())) {
            return AjaxResult.error("舊密碼錯誤");
        }
        sysEndUser.setPassword(SecurityUtils.encryptPassword(vo.getNewPwd()));
        sysEndUserMapper.updateSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult resetPwd(Long userId, String password) {
        SysEndUser sysEndUser = sysEndUserMapper.selectSysEndUserById(userId);
        sysEndUser.setPassword(SecurityUtils.encryptPassword(password));
        sysEndUserMapper.updateSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult updateStatus(SysEndUserAuditCancelVo vo) {
        SysEndUser sysEndUser = sysEndUserMapper.selectSysEndUserById(vo.getUserId());
        if (vo.getStatus().equals("1")) {
            taskExecutor.submit(() -> {
                emailUtils.sendAuditNotice(sysEndUser.getEmail(), sysEndUser.getRealName());
            });
        }
        if (vo.getStatus().equals("5")) {
            if (StringUtils.isEmpty(vo.getReason())) {
                return AjaxResult.error("請輸入審核不通過原因");
            }
            emailUtils.sendAuditCancelNotice(sysEndUser.getEmail(), sysEndUser.getRealName(), vo.getReason());
        }
        sysEndUser.setStatus(vo.getStatus());
        sysEndUserMapper.updateSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult sendRegisterCode(String email) {
        String code = String.valueOf((int) ((Math.random() * 9 + 1) * Math.pow(10, 5)));
        emailUtils.sendRegisterCode(email, code);
        redisCache.setCacheObject("sendRegisterCode:" + email, code, 10, TimeUnit.MINUTES);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult sendForgetPwdCode(String email) {
        SysEndUser user = sysEndUserMapper.getUserByEmail(email);
        if (Objects.isNull(user)) {
            return AjaxResult.error("未找到您的賬號信息，請核實后重試");
        }
        String code = String.valueOf((int) ((Math.random() * 9 + 1) * Math.pow(10, 5)));
        emailUtils.sendForgetPwdCode(email, user.getRealName(), code);
        redisCache.setCacheObject("sendForgetPwdCode:" + email, code, 10, TimeUnit.MINUTES);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult forgetPassword(String email, String password, String code) {
        Object vcode = redisCache.getCacheObject("sendForgetPwdCode:" + email);
        if (Objects.isNull(vcode)) {
            return AjaxResult.error("驗證碼已失效，請重新發送");
        } else {
            if (!vcode.toString().equals(code)) {
                return AjaxResult.error("驗證碼錯誤，請核實后重試");
            }
        }
        SysEndUser sysEndUser = sysEndUserMapper.getUserByEmail(email);
        if(Objects.isNull(sysEndUser)){
            return AjaxResult.error("郵箱地址輸入錯誤，請核實後重試");
        }
        sysEndUser.setPassword(SecurityUtils.encryptPassword(password));
        sysEndUserMapper.updateSysEndUser(sysEndUser);
        return AjaxResult.success();
    }

    @Override
    public AjaxResult unlock(String code, String uuid, String ipAddress) {
        String verifyKey = CacheConstants.CAPTCHA_CODE_KEY + StringUtils.nvl(uuid, "");
        String captcha = redisCache.getCacheObject(verifyKey);
        if(captcha.isEmpty() || !captcha.equals(code)){
            return AjaxResult.error("驗證碼輸入錯誤！");
        }else{
            redisCache.deleteObject(verifyKey);
            redisCache.deleteObject("request_count_"+ipAddress);
            return AjaxResult.success();
        }
    }
}
