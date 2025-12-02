package com.ruoyi.web.controller.electronicRecordInfo;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.vo.CharacterPatternExcelVo;
import com.ruoyi.system.domain.vo.ElectronicRecordInfoExcelVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.ElectronicRecordInfo;
import com.ruoyi.system.service.IElectronicRecordInfoService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 电子著作信息录入Controller
 *
 * @author Charles Lee
 * @date 2023-06-12
 */
@RestController
@RequestMapping("/electronicRecordInfo/electronicRecordInfo")
public class ElectronicRecordInfoController extends BaseController
{
    @Autowired
    private IElectronicRecordInfoService electronicRecordInfoService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查询电子著作信息录入列表
     */
    @PreAuthorize("@ss.hasPermi('electronicRecordInfo:electronicRecordInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(ElectronicRecordInfo electronicRecordInfo)
    {
        startPage();
        List<ElectronicRecordInfo> list = electronicRecordInfoService.selectElectronicRecordInfoList(electronicRecordInfo);
        return getDataTable(list);
    }

    /**
     * 導出电子著作信息录入列表
     */
    @PreAuthorize("@ss.hasPermi('electronicRecordInfo:electronicRecordInfo:export')")
    @Log(title = "电子著作信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ElectronicRecordInfo electronicRecordInfo)
    {
        List<ElectronicRecordInfo> list = electronicRecordInfoService.selectElectronicRecordInfoList(electronicRecordInfo);
        list.forEach(l -> {
            l.setElectronicVersion(serverConfig.getUrl() + l.getElectronicVersion());
        });
        ExcelUtil<ElectronicRecordInfo> util = new ExcelUtil<ElectronicRecordInfo>(ElectronicRecordInfo.class);
        util.exportExcel(response, list, "电子著作信息录入数据");
    }

    /**
     * 获取电子著作信息录入详细信息
     */
    @PreAuthorize("@ss.hasPermi('electronicRecordInfo:electronicRecordInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(electronicRecordInfoService.selectElectronicRecordInfoById(id));
    }

    /**
     * 新增电子著作信息录入
     */
    @PreAuthorize("@ss.hasPermi('electronicRecordInfo:electronicRecordInfo:add')")
    @Log(title = "电子著作信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ElectronicRecordInfo electronicRecordInfo)
    {
        return toAjax(electronicRecordInfoService.insertElectronicRecordInfo(electronicRecordInfo));
    }

    /**
     * 修改电子著作信息录入
     */
    @PreAuthorize("@ss.hasPermi('electronicRecordInfo:electronicRecordInfo:edit')")
    @Log(title = "电子著作信息", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody ElectronicRecordInfo electronicRecordInfo)
    {
        return toAjax(electronicRecordInfoService.updateElectronicRecordInfo(electronicRecordInfo));
    }

    /**
     * 刪除电子著作信息录入
     */
    @PreAuthorize("@ss.hasPermi('electronicRecordInfo:electronicRecordInfo:remove')")
    @Log(title = "电子著作信息", businessType = BusinessType.DELETE)
	@GetMapping("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(electronicRecordInfoService.deleteElectronicRecordInfoByIds(ids));
    }

    /**
     * 提交文字字形信息
     */
    @Log (title = "电子著作信息", businessType = BusinessType.UPDATE)
    @GetMapping ("/submitAudit/{ids}/{status}")
    public AjaxResult submitAudit(@PathVariable String ids,
                                  @PathVariable Integer status) {
        return toAjax(electronicRecordInfoService.submitAudit(ids, status));
    }

    @Log (title = "电子著作信息", businessType = BusinessType.EXPORT)
    @PostMapping ("/importExcelTemplate")
    public void importExcelTemplate(HttpServletResponse response) {
        ExcelUtil<ElectronicRecordInfoExcelVo> util = new ExcelUtil<>(ElectronicRecordInfoExcelVo.class);
        util.exportExcel(response, new ArrayList<>(), "电子著作信息批量導入模板");
    }

    /**
     * 校驗批量信息
     * @param file
     * @return
     */
    @Log (title = "电子著作信息", businessType = BusinessType.INSERT)
    @GetMapping("/checkBatchData")
    public AjaxResult checkBatchData(@RequestParam String file) {
        file = "http://127.0.0.1:8080" + file;
        return electronicRecordInfoService.checkBatchData(file);
    }
}
