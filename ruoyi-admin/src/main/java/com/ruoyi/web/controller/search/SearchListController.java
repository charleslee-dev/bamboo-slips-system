package com.ruoyi.web.controller.search;

import com.ruoyi.common.config.RuoYiConfig;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictData;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.file.FileUploadUtils;
import com.ruoyi.common.utils.file.FileUtils;
import com.ruoyi.framework.config.ServerConfig;
import com.ruoyi.system.domain.vo.search.*;
import com.ruoyi.system.service.ISysDictTypeService;
import com.ruoyi.system.service.IndexService;
import com.ruoyi.system.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/search/list")
public class SearchListController extends BaseController {

    @Autowired
    private SearchService searchService;
    @Autowired
    private ISysDictTypeService dictTypeService;
    @Autowired
    private ServerConfig serverConfig;

    /**
     * 获取字典数据
     *
     * @param dictType
     * @return
     */
    @GetMapping(value = "/type/{dictType}")
    public AjaxResult dictType(@PathVariable String dictType) {
        List<SysDictData> data = dictTypeService.selectDictDataByType(dictType);
        if (StringUtils.isNull(data)) {
            data = new ArrayList<SysDictData>();
        }
        return AjaxResult.success(data);
    }

    /**
     * 查询简牍通称信息
     *
     * @return
     */
    @GetMapping("/bambooSlipsGeneralCalledInfo")
    public AjaxResult getBambooSlipsGeneralCalledInfo() {
        return searchService.getBambooSlipsGeneralCalledInfo();
    }

    /**
     * 简牍搜索
     *
     * @param vo
     * @return
     */
    @PostMapping("/bambooSlips")
    public TableDataInfo bambooSlipsQuery(@RequestBody BambooSlipsQueryVo vo) {
        startPage(vo.getPageNum(), vo.getPageSize());
        List<BambooSlipsResVo> list = searchService.bambooSlips(vo, serverConfig.getUrl());
        list.forEach(l -> {
            l.setAnnotations(searchService.getAnnotations(l.getId()));
        });
        return getDataTable(list);
    }

    /**
     * 文字字形搜索
     *
     * @param vo
     * @return
     */
    @PostMapping("/characterPattern")
    public TableDataInfo characterPatternQuery(@RequestBody CharacterPatternQueryVo vo) {
        startPage(vo.getPageNum(), vo.getPageSize());
        List<CharacterPatternResVo> list = searchService.characterPatternQuery(vo, serverConfig.getUrl());
        return getDataTable(list);
    }



    /**
     * 电子著录搜索
     *
     * @param vo
     * @return
     */
    @PostMapping("/electronicRecordInfo")
    public TableDataInfo electronicRecordInfoQuery(@RequestBody ElectronicRecordInfoQueryVo vo) {
        startPage(vo.getPageNum(), vo.getPageSize());
        List<ElectronicRecordInfoResVo> list = searchService.electronicRecordInfoQuery(vo, serverConfig.getUrl());
        return getDataTable(list);
    }



    /**
     * 文献资源搜索
     *
     * @param vo
     * @return
     */
    @PostMapping("/literatureResource")
    public TableDataInfo literatureResourceQuery(@RequestBody LiteratureResourceQueryVo vo) {
        startPage(vo.getPageNum(), vo.getPageSize());
        List<LiteratureResourceResVo> list = searchService.literatureResourceQuery(vo, serverConfig.getUrl());
        return getDataTable(list);
    }



    /**
     * 文献资源搜索
     *
     * @param vo
     * @return
     */
    @PostMapping("/expertInfo")
    public TableDataInfo expertInfoQuery(@RequestBody ExpertInfoQueryVo vo) {
        startPage(vo.getPageNum(), vo.getPageSize());
        List<ExpertInfoResVo> list = searchService.expertInfoQuery(vo, serverConfig.getUrl());
        return getDataTable(list);
    }



    /**
     * 上传
     *
     * @param file
     * @return
     */
    @PostMapping("/upload")
    public AjaxResult upload(MultipartFile file) {
        try {
            // 上傳文件路徑
            String filePath = RuoYiConfig.getUploadPath();
            // 上傳並返回新文件名稱
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        } catch (Exception e) {
            return AjaxResult.error(e.getMessage());
        }
    }

}
