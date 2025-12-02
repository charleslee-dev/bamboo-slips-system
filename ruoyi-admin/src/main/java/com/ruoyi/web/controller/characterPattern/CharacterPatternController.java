package com.ruoyi.web.controller.characterPattern;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.CharacterPattern;
import com.ruoyi.system.domain.vo.CharacterPatternExcelVo;
import com.ruoyi.system.service.ICharacterPatternService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 文字字形信息Controller
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
@RestController
@RequestMapping ("/characterPattern/characterPattern")
public class CharacterPatternController extends BaseController {
    @Autowired
    private ICharacterPatternService characterPatternService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 查詢文字字形信息列表
     */
    @GetMapping ("/list")
    public TableDataInfo list(CharacterPattern characterPattern) {
        startPage();
        List<CharacterPattern> list = characterPatternService.selectCharacterPatternList(characterPattern);
        return getDataTable(list);
    }

    /**
     * 導出文字字形信息列表
     */
    @Log (title = "文字字形信息", businessType = BusinessType.EXPORT)
    @PostMapping ("/export")
    public void export(HttpServletResponse response, CharacterPattern characterPattern) {
        List<CharacterPattern> list = characterPatternService.selectCharacterPatternList(characterPattern);
        ExcelUtil<CharacterPattern> util = new ExcelUtil<CharacterPattern>(CharacterPattern.class);
        util.exportExcel(response, list, "文字字形信息數據");
    }

    /**
     * 獲取文字字形信息詳細信息
     */
    @GetMapping (value = "/{id}")
    public AjaxResult getInfo(@PathVariable ("id") Long id) {
        return success(characterPatternService.selectCharacterPatternById(id));
    }

    /**
     * 新增文字字形信息
     */
    @Log (title = "文字字形信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody CharacterPattern characterPattern) {
        return toAjax(characterPatternService.insertCharacterPattern(characterPattern));
    }

    @PostMapping("/batchAdd")
    public AjaxResult batchAdd(@RequestBody Map<String, List<CharacterPattern>> map) {
        return characterPatternService.batchInsertCharacterPattern(map.get("list"));
    }

    /**
     * 查询简牍影像标注
     * @param bambooSlipsCode
     * @param direction
     * @param type
     * @return
     */
    @GetMapping("/bambooSlipsImageMark/{imgId}")
    public AjaxResult bambooSlipsImageMark(@PathVariable Long imgId) {
        return characterPatternService.bambooSlipsImageMark(imgId);
    }

    /**
     * 修改文字字形信息
     */
    @Log (title = "文字字形信息", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody CharacterPattern characterPattern) {
        return toAjax(characterPatternService.updateCharacterPattern(characterPattern));
    }

    /**
     * 刪除文字字形信息
     */
    @Log (title = "文字字形信息", businessType = BusinessType.DELETE)
    @GetMapping ("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(characterPatternService.deleteCharacterPatternByIds(ids));
    }

    /**
     * 提交文字字形信息
     */
    @Log (title = "文字字形信息", businessType = BusinessType.UPDATE)
    @GetMapping ("/submitAudit/{ids}/{status}")
    public AjaxResult submitAudit(@PathVariable String ids,
                                  @PathVariable Integer status) {
        return toAjax(characterPatternService.submitAudit(ids, status));
    }

    @Log (title = "文字字形信息", businessType = BusinessType.EXPORT)
    @PostMapping ("/importExcelTemplate")
    public void importExcelTemplate(HttpServletResponse response) {
        ExcelUtil<CharacterPatternExcelVo> util = new ExcelUtil<>(CharacterPatternExcelVo.class);
        util.exportExcel(response, new ArrayList<>(), "文字字形信息批量導入模板");
    }

    /**
     * 校驗批量信息
     * @param file
     * @return
     */
    @Log (title = "文字字形信息", businessType = BusinessType.INSERT)
    @GetMapping("/checkBatchData")
    public AjaxResult checkBatchData(@RequestParam String file) {
        file = "http://127.0.0.1:8080" + file;
        return characterPatternService.checkBatchData(file);
    }
}
