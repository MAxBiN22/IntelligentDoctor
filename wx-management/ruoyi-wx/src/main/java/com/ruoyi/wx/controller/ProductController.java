package com.ruoyi.wx.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.ruoyi.wx.domain.Product;
import com.ruoyi.wx.service.IProductService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * productController
 * 
 * @author admin
 * @date 2025-04-30
 */
@RestController
@RequestMapping("/wx/product")
public class ProductController extends BaseController
{
    @Autowired
    private IProductService productService;

    /**
     * 查询product列表
     */
    @PreAuthorize("@ss.hasPermi('wx:product:list')")
    @GetMapping("/list")
    public TableDataInfo list(Product product)
    {
        startPage();
        List<Product> list = productService.selectProductList(product);
        return getDataTable(list);
    }

    /**
     * 导出product列表
     */
    @PreAuthorize("@ss.hasPermi('wx:product:export')")
    @Log(title = "product", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Product product)
    {
        List<Product> list = productService.selectProductList(product);
        ExcelUtil<Product> util = new ExcelUtil<Product>(Product.class);
        util.exportExcel(response, list, "product数据");
    }

    /**
     * 获取product详细信息
     */
    @PreAuthorize("@ss.hasPermi('wx:product:query')")
    @GetMapping(value = "/{ProductID}")
    public AjaxResult getInfo(@PathVariable("ProductID") Long ProductID)
    {
        return success(productService.selectProductByProductID(ProductID));
    }

    /**
     * 新增product
     */
    @PreAuthorize("@ss.hasPermi('wx:product:add')")
    @Log(title = "product", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Product product)
    {
        return toAjax(productService.insertProduct(product));
    }

    /**
     * 修改product
     */
    @PreAuthorize("@ss.hasPermi('wx:product:edit')")
    @Log(title = "product", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Product product)
    {
        return toAjax(productService.updateProduct(product));
    }

    /**
     * 删除product
     */
    @PreAuthorize("@ss.hasPermi('wx:product:remove')")
    @Log(title = "product", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ProductIDs}")
    public AjaxResult remove(@PathVariable Long[] ProductIDs)
    {
        return toAjax(productService.deleteProductByProductIDs(ProductIDs));
    }
}
