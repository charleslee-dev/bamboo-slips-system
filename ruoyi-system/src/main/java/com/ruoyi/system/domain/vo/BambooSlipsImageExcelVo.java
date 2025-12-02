package com.ruoyi.system.domain.vo;

import com.ruoyi.common.annotation.Excel;

public class BambooSlipsImageExcelVo {

    /** 簡牘ID */
    @Excel (name = "簡號")
    private Long bambooSlipsCode;


    /** 影像類型 */
    @Excel(name = "影像類型", dictCombo = "bamboo_slips_image_type")
    private String type;

    /** 影像方向 */
    @Excel(name = "影像方向", dictCombo = "bamboo_slips_image_direction")
    private String direction;

    /** 圖片地址 */
    @Excel(name = "影像-1", prompt = "上傳至少一張影像且大小不超過1MB")
    private String url1;

    @Excel(name = "影像-2", prompt = "上傳至少一張影像且大小不超過1MB")
    private String url2;

    @Excel(name = "影像-3", prompt = "上傳至少一張影像且大小不超過1MB")
    private String url3;

    public Long getBambooSlipsCode() {
        return bambooSlipsCode;
    }

    public void setBambooSlipsCode(Long bambooSlipsCode) {
        this.bambooSlipsCode = bambooSlipsCode;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getUrl1() {
        return url1;
    }

    public void setUrl1(String url1) {
        this.url1 = url1;
    }

    public String getUrl2() {
        return url2;
    }

    public void setUrl2(String url2) {
        this.url2 = url2;
    }

    public String getUrl3() {
        return url3;
    }

    public void setUrl3(String url3) {
        this.url3 = url3;
    }
}
