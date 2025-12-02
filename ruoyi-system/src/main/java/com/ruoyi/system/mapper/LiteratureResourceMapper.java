package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.LiteratureResource;
import com.ruoyi.system.domain.vo.LiteratureResourceMyContributeVo;
import org.apache.ibatis.annotations.Param;

/**
 * 文献资源Mapper接口
 *
 * @author Charles Lee
 * @date 2023-06-13
 */
public interface LiteratureResourceMapper
{
    /**
     * 查询文献资源
     *
     * @param id 文献资源主键
     * @return 文献资源
     */
    public LiteratureResource selectLiteratureResourceById(Long id);

    /**
     * 查询文献资源列表
     *
     * @param literatureResource 文献资源
     * @return 文献资源集合
     */
    public List<LiteratureResource> selectLiteratureResourceList(LiteratureResource literatureResource);

    /**
     * 新增文献资源
     *
     * @param literatureResource 文献资源
     * @return 结果
     */
    public int insertLiteratureResource(LiteratureResource literatureResource);

    /**
     * 修改文献资源
     *
     * @param literatureResource 文献资源
     * @return 结果
     */
    public int updateLiteratureResource(LiteratureResource literatureResource);

    /**
     * 刪除文献资源
     *
     * @param id 文献资源主键
     * @return 结果
     */
    public int deleteLiteratureResourceById(Long id);

    /**
     * 批量刪除文献资源
     *
     * @param ids 需要刪除的数据主键集合
     * @return 结果
     */
    public int deleteLiteratureResourceByIds(Long[] ids);

    int batchUpdateStatus(@Param ("ids") String ids, @Param("status") Integer status, @Param("auditBy") String auditBy, @Param("releaseBy") String releaseBy);

    List<LiteratureResourceMyContributeVo> myContribute(@Param("contributeBy") Long contributeBy);
}
