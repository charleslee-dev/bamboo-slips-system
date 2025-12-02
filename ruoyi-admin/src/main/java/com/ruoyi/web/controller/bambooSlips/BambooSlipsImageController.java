package com.ruoyi.web.controller.bambooSlips;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.BambooSlipsImage;
import com.ruoyi.system.domain.vo.BambooSlipsImageExcelVo;
import com.ruoyi.system.service.IBambooSlipsImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * 簡牘影像Controller
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@RestController
@RequestMapping ("/bambooSlipsImage/bambooSlipsImage")
public class BambooSlipsImageController extends BaseController {
    @Autowired
    private IBambooSlipsImageService bambooSlipsImageService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查詢簡牘影像列表
     */
    @GetMapping ("/list")
    public TableDataInfo list(BambooSlipsImage bambooSlipsImage) {
        startPage();
        List<BambooSlipsImage> list = bambooSlipsImageService.selectBambooSlipsImageList(bambooSlipsImage);
        return getDataTable(list);
    }

    /**
     * 導出簡牘影像列表
     */
    @Log (title = "簡牘影像", businessType = BusinessType.EXPORT)
    @PostMapping ("/export")
    public void export(HttpServletResponse response, BambooSlipsImage bambooSlipsImage) {
        List<BambooSlipsImage> list = bambooSlipsImageService.selectBambooSlipsImageList(bambooSlipsImage);
        ExcelUtil<BambooSlipsImage> util = new ExcelUtil<BambooSlipsImage>(BambooSlipsImage.class);
        util.exportExcel(response, list, "簡牘影像數據");
    }

    /**
     * 獲取簡牘影像詳細信息
     */
    @GetMapping (value = "/{id}")
    public AjaxResult getInfo(@PathVariable ("id") Long id) {
        return success(bambooSlipsImageService.selectBambooSlipsImageById(id));
    }

    /**
     * 新增簡牘影像
     */
    @Log (title = "簡牘影像", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BambooSlipsImage bambooSlipsImage) {
        return toAjax(bambooSlipsImageService.insertBambooSlipsImage(bambooSlipsImage));
    }

    /**
     * 修改簡牘影像
     */
    @Log (title = "簡牘影像", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody BambooSlipsImage bambooSlipsImage) {
        return toAjax(bambooSlipsImageService.updateBambooSlipsImage(bambooSlipsImage));
    }

    /**
     * 刪除簡牘影像
     */
    @Log (title = "簡牘影像", businessType = BusinessType.DELETE)
    @GetMapping ("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(bambooSlipsImageService.deleteBambooSlipsImageByIds(ids));
    }

    /**
     * 下載批量導入模板
     *
     * @param response
     */
    @Log (title = "簡牘影像", businessType = BusinessType.EXPORT)
    @PostMapping ("/importExcelTemplate")
    public void importExcelTemplate(HttpServletResponse response) {
        ExcelUtil<BambooSlipsImageExcelVo> util = new ExcelUtil<>(BambooSlipsImageExcelVo.class);
        util.exportExcel(response, new ArrayList<>(), "簡牘影像批量導入模板");
    }

    /**
     * 校驗批量信息
     * @param file
     * @return
     */
    @Log (title = "簡牘影像", businessType = BusinessType.INSERT)
    @GetMapping("/checkBatchData")
    public AjaxResult checkBatchData(@RequestParam String file) {
        file = "http://127.0.0.1:8080" + file;
        return bambooSlipsImageService.checkBatchData(file);
    }
}
