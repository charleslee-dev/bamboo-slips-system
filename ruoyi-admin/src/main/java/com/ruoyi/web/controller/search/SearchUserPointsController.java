package com.ruoyi.web.controller.search;

import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.system.domain.SysEndUserPointsRecord;
import com.ruoyi.system.domain.vo.search.SearchBaseVo;
import com.ruoyi.system.service.SearchPointsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/search/points")
public class SearchUserPointsController extends BaseController {

    @Autowired
    private SearchPointsService service;

    /**
     * description 签到
     * date 2024-07-17
     *
     * @author lichengfeng
     */
    @GetMapping("/sign")
    public AjaxResult sign() {
        return service.sign();
    }

    /**
     * description 列表
     * date 2024-07-17
     *
     * @author lichengfeng
     */
    @GetMapping("/list")
    public TableDataInfo list(SearchBaseVo vo) {
        startPage(vo.getPageNum(), vo.getPageSize());
        List<SysEndUserPointsRecord> list = service.list();
        return getDataTable(list);
    }

}
