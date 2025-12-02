package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 簡牘影像對象 bamboo_slips_image
 *
 * @author Charles Lee
 * @date 2023-06-06
 */
public class BambooSlipsImage extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主鍵 */
    private Long id;

    /** 簡牘ID */
    @Excel(name = "簡牘ID")
    private Long bambooSlipsId;

    /** 影像名稱 */
    @Excel(name = "影像名稱")
    private String name;

    /** 影像類型 */
    @Excel(name = "影像類型")
    private String type;

    /** 影像方向 */
    @Excel(name = "影像方向")
    private String direction;

    /** 圖片地址 */
    @Excel(name = "圖片地址")
    private String url;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setBambooSlipsId(Long bambooSlipsId) 
    {
        this.bambooSlipsId = bambooSlipsId;
    }

    public Long getBambooSlipsId() 
    {
        return bambooSlipsId;
    }
    public void setType(String type) 
    {
        this.type = type;
    }

    public String getType() 
    {
        return type;
    }
    public void setDirection(String direction) 
    {
        this.direction = direction;
    }

    public String getDirection() 
    {
        return direction;
    }
    public void setUrl(String url) 
    {
        this.url = url;
    }

    public String getUrl() 
    {
        return url;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "BambooSlipsImage{" +
                "id=" + id +
                ", bambooSlipsId=" + bambooSlipsId +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", direction='" + direction + '\'' +
                ", url='" + url + '\'' +
                '}';
    }
}
