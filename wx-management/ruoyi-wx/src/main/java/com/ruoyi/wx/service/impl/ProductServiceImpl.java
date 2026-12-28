package com.ruoyi.wx.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.wx.mapper.ProductMapper;
import com.ruoyi.wx.domain.Product;
import com.ruoyi.wx.service.IProductService;

/**
 * productService业务层处理
 * 
 * @author admin
 * @date 2025-04-30
 */
@Service
public class ProductServiceImpl implements IProductService 
{
    @Autowired
    private ProductMapper productMapper;

    /**
     * 查询product
     * 
     * @param ProductID product主键
     * @return product
     */
    @Override
    public Product selectProductByProductID(Long ProductID)
    {
        return productMapper.selectProductByProductID(ProductID);
    }

    /**
     * 查询product列表
     * 
     * @param product product
     * @return product
     */
    @Override
    public List<Product> selectProductList(Product product)
    {
        return productMapper.selectProductList(product);
    }

    /**
     * 新增product
     * 
     * @param product product
     * @return 结果
     */
    @Override
    public int insertProduct(Product product)
    {
        return productMapper.insertProduct(product);
    }

    /**
     * 修改product
     * 
     * @param product product
     * @return 结果
     */
    @Override
    public int updateProduct(Product product)
    {
        return productMapper.updateProduct(product);
    }

    /**
     * 批量删除product
     * 
     * @param ProductIDs 需要删除的product主键
     * @return 结果
     */
    @Override
    public int deleteProductByProductIDs(Long[] ProductIDs)
    {
        return productMapper.deleteProductByProductIDs(ProductIDs);
    }

    /**
     * 删除product信息
     * 
     * @param ProductID product主键
     * @return 结果
     */
    @Override
    public int deleteProductByProductID(Long ProductID)
    {
        return productMapper.deleteProductByProductID(ProductID);
    }
}
