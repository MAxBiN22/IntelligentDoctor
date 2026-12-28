package com.fw.springboot.service.impl.Product;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fw.springboot.mapper.ProductMapper;
import com.fw.springboot.pojo.product.Product;
import com.fw.springboot.service.ProductService;
import com.fw.springboot.utils.Base64ToFileConverter;
import com.google.gson.Gson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {

    @Autowired
    ProductMapper productMapper;

    @Autowired
    Base64ToFileConverter base64ToFileConverter;

    @Override
    public List<Product> getNameAndStockByTypeName(String typeName) {
        List<Product> nameAndStockByTypeName = productMapper.getNameAndStockByTypeName(typeName);
        return nameAndStockByTypeName;
    }

    @Override
    public List<Product> getAllProduct() {
        List<Product> allProduct = productMapper.getAllProduct();
        return allProduct;
    }

    @Value("${server.port}")//端口
    private String port;

    @Value("${server.PublicAddress}")//ip
    private String address;

    @Override
    public void updateProduct(String product) {
        Gson gson = new Gson();
        Product resultProduct = gson.fromJson(product, Product.class);

        String picture = resultProduct.getPicture();
        String productname = resultProduct.getProductname();
        Integer productid = resultProduct.getProductid();
        Integer typeid = resultProduct.getTypeid();
        Integer stock = resultProduct.getStock();
        Float price = resultProduct.getPrice();
        String intro = resultProduct.getIntro();

        String fileName = base64ToFileConverter.convertBase64ToFile(picture);
        String imageUrl = "http://" + address + "/uploadImage/" + fileName + ".jpg";

        productMapper.updateProductById(productid,productname,typeid,stock,price,imageUrl,intro);
    }

    @Override
    public void updateProductWithoutPicture(String product) {
        Gson gson = new Gson();
        Product resultProduct = gson.fromJson(product, Product.class);

        String productname = resultProduct.getProductname();
        Integer productid = resultProduct.getProductid();
        Integer typeid = resultProduct.getTypeid();
        Integer stock = resultProduct.getStock();
        Float price = resultProduct.getPrice();
        String intro = resultProduct.getIntro();

        productMapper.updateProductByIdWithoutPicture(productid,productname,typeid,stock,price,intro);
    }

    @Override
    public int deleteById(Integer id) {
        int i = productMapper.deleteById(id);
        return i;
    }

    @Override
    public int insertProduct(String product) {
        Gson gson = new Gson();
        Product resultProduct = gson.fromJson(product, Product.class);
        Integer typeid = resultProduct.getTypeid();
        String productname = resultProduct.getProductname();
        String intro = resultProduct.getIntro();
        Integer stock = resultProduct.getStock();
        Float price = resultProduct.getPrice();
        String picture = resultProduct.getPicture();
        String fileName = base64ToFileConverter.convertBase64ToFile(picture);
        String imageUrl = "http://" + address + "/uploadImage/" + fileName + ".jpg";
        int i = productMapper.insertProduct(null, productname, typeid, stock, price, imageUrl, intro,null);
        return i;
    }
}
