package com.ruoyi.web.controller.bambooSlips;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.BambooSlips;
import com.ruoyi.system.domain.vo.BambooSlipsExcelVo;
import com.ruoyi.system.domain.vo.CharacterPatternExcelVo;
import com.ruoyi.system.service.IBambooSlipsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 簡牘信息錄入Controller
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@RestController
@RequestMapping ("/bambooSlips/bambooSlips")
public class BambooSlipsController extends BaseController {
    @Autowired
    private IBambooSlipsService bambooSlipsService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查詢簡牘信息錄入列表
     */
    @GetMapping ("/list")
    public TableDataInfo list(BambooSlips bambooSlips) {
        startPage();
        List<BambooSlips> list = bambooSlipsService.selectBambooSlipsList(bambooSlips);
        return getDataTable(list);
    }

    /**
     * 導出簡牘信息錄入列表
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.EXPORT)
    @PostMapping ("/export")
    public void export(HttpServletResponse response, BambooSlips bambooSlips) {
        List<BambooSlips> list = bambooSlipsService.selectBambooSlipsList(bambooSlips);
        ExcelUtil<BambooSlips> util = new ExcelUtil<BambooSlips>(BambooSlips.class);
        util.exportExcel(response, list, "簡牘信息錄入數據");
    }

    /**
     * 獲取簡牘信息錄入詳細信息
     */
    @GetMapping (value = "/{id}")
    public AjaxResult getInfo(@PathVariable ("id") Long id) {
        return success(bambooSlipsService.selectBambooSlipsById(id));
    }

    /**
     * 新增簡牘信息錄入
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BambooSlips bambooSlips) {
        return bambooSlipsService.insertBambooSlips(bambooSlips);
    }

    /**
     * 修改簡牘信息錄入
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody BambooSlips bambooSlips) {
        return bambooSlipsService.updateBambooSlips(bambooSlips);
    }

    /**
     * 刪除簡牘信息錄入
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.DELETE)
    @GetMapping ("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return bambooSlipsService.deleteBambooSlipsByIds(ids);
    }

    /**
     * 提交簡牘信息
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.UPDATE)
    @GetMapping ("/submitAudit/{ids}/{status}")
    public AjaxResult submitAudit(@PathVariable String ids,
                                  @PathVariable Integer status) {
        return toAjax(bambooSlipsService.submitAudit(ids, status));
    }

    /**
     * 下載批量導入模板
     * @param response
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.EXPORT)
    @PostMapping ("/importExcelTemplate")
    public void importExcelTemplate(HttpServletResponse response) {
        ExcelUtil<BambooSlipsExcelVo> util = new ExcelUtil<>(BambooSlipsExcelVo.class);
        util.exportExcel(response, new ArrayList<>(), "簡牘信息批量導入模板");
    }

    /**
     * 校驗批量信息
     * @param file
     * @return
     */
    @Log (title = "簡牘信息錄入", businessType = BusinessType.INSERT)
    @GetMapping("/checkBatchData")
    public AjaxResult checkBatchData(@RequestParam String file) {
        file = "http://127.0.0.1:8080" + file;
        return bambooSlipsService.checkBatchData(file);
    }
}
