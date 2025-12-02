package com.ruoyi.web.controller.expertInfo;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.ExpertInfo;
import com.ruoyi.system.domain.vo.ElectronicRecordInfoExcelVo;
import com.ruoyi.system.domain.vo.ExpertInfoExcelVo;
import com.ruoyi.system.service.IExpertInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 專家信息錄入Controller
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@RestController
@RequestMapping ("/expertInfo/expertInfo")
public class ExpertInfoController extends BaseController {
    @Autowired
    private IExpertInfoService expertInfoService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查詢專家信息錄入列表
     */
    @GetMapping ("/list")
    public TableDataInfo list(ExpertInfo expertInfo) {
        startPage();
        List<ExpertInfo> list = expertInfoService.selectExpertInfoList(expertInfo);
        return getDataTable(list);
    }

    /**
     * 導出專家信息錄入列表
     */
    @Log (title = "專家信息", businessType = BusinessType.EXPORT)
    @PostMapping ("/export")
    public void export(HttpServletResponse response, ExpertInfo expertInfo) {
        List<ExpertInfo> list = expertInfoService.selectExpertInfoList(expertInfo);
        ExcelUtil<ExpertInfo> util = new ExcelUtil<ExpertInfo>(ExpertInfo.class);
        util.exportExcel(response, list, "專家信息錄入數據");
    }

    /**
     * 獲取專家信息錄入詳細信息
     */
    @GetMapping (value = "/{id}")
    public AjaxResult getInfo(@PathVariable ("id") Long id) {
        return success(expertInfoService.selectExpertInfoById(id));
    }

    /**
     * 新增專家信息錄入
     */
    @Log (title = "專家信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ExpertInfo expertInfo) {
        return toAjax(expertInfoService.insertExpertInfo(expertInfo));
    }

    /**
     * 修改專家信息錄入
     */
    @Log (title = "專家信息", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody ExpertInfo expertInfo) {
        return toAjax(expertInfoService.updateExpertInfo(expertInfo));
    }

    /**
     * 刪除專家信息錄入
     */
    @Log (title = "專家信息", businessType = BusinessType.DELETE)
    @GetMapping ("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(expertInfoService.deleteExpertInfoByIds(ids));
    }

    @Log (title = "專家信息", businessType = BusinessType.UPDATE)
    @GetMapping ("/submitAudit/{ids}/{status}")
    public AjaxResult submitAudit(@PathVariable String ids,
                                  @PathVariable Integer status) {
        return toAjax(expertInfoService.submitAudit(ids, status));
    }

    @Log (title = "專家信息", businessType = BusinessType.EXPORT)
    @PostMapping ("/importExcelTemplate")
    public void importExcelTemplate(HttpServletResponse response) {
        ExcelUtil<ExpertInfoExcelVo> util = new ExcelUtil<>(ExpertInfoExcelVo.class);
        util.exportExcel(response, new ArrayList<>(), "專家信息批量導入模板");
    }

    @Log (title = "專家信息", businessType = BusinessType.INSERT)
    @GetMapping("/checkBatchData")
    public AjaxResult checkBatchData(@RequestParam String file) {
        file = "http://127.0.0.1:8080" + file;
        return expertInfoService.checkBatchData(file);
    }
}
