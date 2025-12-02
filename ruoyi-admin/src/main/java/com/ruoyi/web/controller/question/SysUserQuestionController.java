package com.ruoyi.web.controller.question;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.vo.SysUserQuestionVo;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.SysUserQuestion;
import com.ruoyi.system.service.ISysUserQuestionService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * questionController
 *
 * @author lichengfeng
 * @date 2024-07-15
 */
@RestController
@RequestMapping("/question/question")
public class SysUserQuestionController extends BaseController
{
    @Autowired
    private ISysUserQuestionService sysUserQuestionService;

    /**
     * 查询question列表
     */
    @PreAuthorize("@ss.hasPermi('question:question:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysUserQuestion sysUserQuestion)
    {
        startPage();
        List<SysUserQuestionVo> list = sysUserQuestionService.selectSysUserQuestionList(sysUserQuestion);
        return getDataTable(list);
    }

    /**
     * 導出question列表
     */
    @PreAuthorize("@ss.hasPermi('question:question:export')")
    @Log(title = "question", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysUserQuestion sysUserQuestion)
    {
        List<SysUserQuestionVo> list = sysUserQuestionService.selectSysUserQuestionList(sysUserQuestion);
        ExcelUtil<SysUserQuestionVo> util = new ExcelUtil<SysUserQuestionVo>(SysUserQuestionVo.class);
        util.exportExcel(response, list, "question数据");
    }

    /**
     * 获取question详细信息
     */
    @PreAuthorize("@ss.hasPermi('question:question:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(sysUserQuestionService.selectSysUserQuestionById(id));
    }

    /**
     * 新增question
     */
    @PreAuthorize("@ss.hasPermi('question:question:add')")
    @Log(title = "question", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysUserQuestion sysUserQuestion)
    {
        return toAjax(sysUserQuestionService.insertSysUserQuestion(sysUserQuestion));
    }

    /**
     * 修改question
     */
    @PreAuthorize("@ss.hasPermi('question:question:edit')")
    @Log(title = "question", businessType = BusinessType.UPDATE)
    @PostMapping("/put")
    public AjaxResult edit(@RequestBody SysUserQuestion sysUserQuestion)
    {
        return toAjax(sysUserQuestionService.updateSysUserQuestion(sysUserQuestion));
    }

    /**
     * 刪除question
     */
    @PreAuthorize("@ss.hasPermi('question:question:remove')")
    @Log(title = "question", businessType = BusinessType.DELETE)
	@GetMapping("/{ids}/delete")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(sysUserQuestionService.deleteSysUserQuestionByIds(ids));
    }
}
