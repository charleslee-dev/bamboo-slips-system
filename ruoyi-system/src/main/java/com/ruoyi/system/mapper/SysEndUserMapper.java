package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.SysEndUser;
import org.apache.ibatis.annotations.Param;

/**
 * 網站用戶Mapper接口
 *
 * @author Charles Lee
 * @date 2023-06-26
 */
public interface SysEndUserMapper
{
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
    public int insertSysEndUser(SysEndUser sysEndUser);

    /**
     * 修改網站用戶
     *
     * @param sysEndUser 網站用戶
     * @return 结果
     */
    public int updateSysEndUser(SysEndUser sysEndUser);

    /**
     * 刪除網站用戶
     *
     * @param id 網站用戶主键
     * @return 结果
     */
    public int deleteSysEndUserById(Long id);

    /**
     * 批量刪除網站用戶
     *
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteSysEndUserByIds(Long[] ids);

    SysEndUser getUserByPhone(String phone);

    void login(@Param("id") Long id,@Param("ip") String ip);

    SysEndUser getUserByName(String username);

    int checkUserName(String userName);

    int checkPhone(SysEndUser sysEndUser);

    SysEndUser getUserByEmail(String email);
}
