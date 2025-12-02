package com.ruoyi.web.controller.literatureResource;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.LiteratureResource;
import com.ruoyi.system.domain.vo.LiteratureResourceExcelVo;
import com.ruoyi.system.domain.vo.LiteratureResourceMyContributeVo;
import com.ruoyi.system.service.ILiteratureResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 文献资源Controller
 *
 * @author Charles Lee
 * @date 2023-06-13
 */
@RestController
@RequestMapping("/literatureResource/literatureResource")
public class LiteratureResourceController extends BaseController {
    @Autowired
    private ILiteratureResourceService literatureResourceService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查询文献资源列表
     */
    @PreAuthorize("@ss.hasPermi('literatureResource:literatureResource:list')")
    @GetMapping("/list")
    public TableDataInfo list(LiteratureResource literatureResource) {
        startPage();
        List<LiteratureResource> list = literatureResourceService.selectLiteratureResourceList(literatureResource);
        return getDataTable(list);
    }

    /**
     * 我的投稿
     *
     * @return
     */
    @GetMapping("/myContribute")
    public TableDataInfo myContribute() {
        startPage();
        List<LiteratureResourceMyContributeVo> list = literatureResourceService.myContribute();
        list.forEach(l -> {
            l.setAnnex(serverConfig.getUrl() + l.getAnnex());
        });
        return getDataTable(list);
    }

    /**
     * 導出文献资源列表
     */
    @PreAuthorize("@ss.hasPermi('literatureResource:literatureResource:export')")
    @Log(title = "文献资源", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, LiteratureResource literatureResource) {
        List<LiteratureResource> list = literatureResourceService.selectLiteratureResourceList(literatureResource);
        list.forEach(l -> {
            l.setAnnex(serverConfig.getUrl() + l.getAnnex());
        });
        ExcelUtil<LiteratureResource> util = new ExcelUtil<LiteratureResource>(LiteratureResource.class);
        util.exportExcel(response, list, "文献资源数据");
    }

    /**
     * 获取文献资源详细信息
     */
    @PreAuthorize("@ss.hasPermi('literatureResource:literatureResource:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(literatureResourceService.selectLiteratureResourceById(id));
    }

    /**
     * 新增文献资源
     */
    @PreAuthorize("@ss.hasPermi('literatureResource:literatureResource:add')")
    @Log(title = "文献资源", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody LiteratureResource literatureResource) {
        return toAjax(literatureResourceService.insertLiteratureResource(literatureResource));
    }

    /**
     * description 投稿
     * date 2024-06-26
     *
     * @author lichengfeng
     */
    @PostMapping("/contribute")
    public AjaxResult contribute(@RequestBody LiteratureResource literatureResource) {
        literatureResource.setContributeFlag("1");
        return toAjax(literatureResourceService.insertLiteratureResource(literatureResource));
    }

    /**
     * 修改文献资源
     */
    @PreAuthorize("@ss.hasPermi('literatureResource:literatureResource:edit')")
    @Log(title = "文献资源", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody LiteratureResource literatureResource) {
        return toAjax(literatureResourceService.updateLiteratureResource(literatureResource));
    }

    /**
     * 刪除文献资源
     */
    @PreAuthorize("@ss.hasPermi('literatureResource:literatureResource:remove')")
    @Log(title = "文献资源", businessType = BusinessType.DELETE)
    @GetMapping("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(literatureResourceService.deleteLiteratureResourceByIds(ids));
    }

    @Log(title = "文献资源", businessType = BusinessType.UPDATE)
    @GetMapping("/submitAudit/{ids}/{status}")
    public AjaxResult submitAudit(@PathVariable String ids,
                                  @PathVariable Integer status) {
        return toAjax(literatureResourceService.submitAudit(ids, status));
    }

    @Log(title = "文献资源", businessType = BusinessType.EXPORT)
    @PostMapping("/importExcelTemplate")
    public void importExcelTemplate(HttpServletResponse response) {
        ExcelUtil<LiteratureResourceExcelVo> util = new ExcelUtil<>(LiteratureResourceExcelVo.class);
        util.exportExcel(response, new ArrayList<>(), "文献资源批量導入模板");
    }

    /**
     * 校驗批量信息
     *
     * @param file
     * @return
     */
    @Log(title = "文献资源", businessType = BusinessType.INSERT)
    @GetMapping("/checkBatchData")
    public AjaxResult checkBatchData(@RequestParam String file) {
        file = "http://127.0.0.1:8080" + file;
        return literatureResourceService.checkBatchData(file);
    }
}
