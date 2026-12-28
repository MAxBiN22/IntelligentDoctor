package com.ruoyi.wx.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.time.LocalDateTime;

/**
 * product对象 product
 * 
 * @author admin
 * @date 2025-04-30
 */
public class Product extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long ProductID;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String ProductName;

    private LocalDateTime CreateTime;
    private LocalDateTime UpdateTime;

 

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long TypeID;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String Picture;

    /** 商品解释 */
    @Excel(name = "商品解释")
    private String intro;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Integer Stock;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long price;

    public void setProductID(Long ProductID)
    {
        this.ProductID = ProductID;
    }

    public Long getProductID()
    {
        return ProductID;
    }
    public void setProductName(String ProductName)
    {
        this.ProductName = ProductName;
    }

    public String getProductName()
    {
        return ProductName;
    }
    public void setTypeID(Long TypeID)
    {
        this.TypeID = TypeID;
    }

    public Long getTypeID()
    {
        return TypeID;
    }
    public void setPicture(String Picture)
    {
        this.Picture = Picture;
    }

    public String getPicture()
    {
        return Picture;
    }
    public void setIntro(String intro)
    {
        this.intro = intro;
    }

    public String getIntro()
    {
        return intro;
    }
    public void setStock(Integer Stock)
    {
        this.Stock = Stock;
    }

    public Integer getStock()
    {
        return Stock;
    }
    public void setPrice(Long price)
    {
        this.price = price;
    }

    public Long getPrice() 
    {
        return price;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("ProductID", getProductID())
            .append("ProductName", getProductName())
            .append("TypeID", getTypeID())
            .append("CreateTime", getCreateTime())
            .append("UpdateTime", getUpdateTime())
            .append("Picture", getPicture())
            .append("intro", getIntro())
            .append("Stock", getStock())
            .append("price", getPrice())
            .toString();
    }
}
