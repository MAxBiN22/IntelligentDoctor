package com.ruoyi.wx.service;

import java.util.List;
import com.ruoyi.wx.domain.Product;

/**
 * productService接口
 * 
 * @author admin
 * @date 2025-04-30
 */
public interface IProductService 
{
    /**
     * 查询product
     * 
     * @param ProductID product主键
     * @return product
     */
    public Product selectProductByProductID(Long ProductID);

    /**
     * 查询product列表
     * 
     * @param product product
     * @return product集合
     */
    public List<Product> selectProductList(Product product);

    /**
     * 新增product
     * 
     * @param product product
     * @return 结果
     */
    public int insertProduct(Product product);

    /**
     * 修改product
     * 
     * @param product product
     * @return 结果
     */
    public int updateProduct(Product product);

    /**
     * 批量删除product
     * 
     * @param ProductIDs 需要删除的product主键集合
     * @return 结果
     */
    public int deleteProductByProductIDs(Long[] ProductIDs);

    /**
     * 删除product信息
     * 
     * @param ProductID product主键
     * @return 结果
     */
    public int deleteProductByProductID(Long ProductID);
}
