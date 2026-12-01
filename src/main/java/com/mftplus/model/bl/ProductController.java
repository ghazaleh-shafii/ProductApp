package com.mftplus.model.bl;

import com.mftplus.model.da.ProductDataAccess;
import com.mftplus.model.entity.Product;

import java.util.List;

public class ProductController {
    public void save(Product product) throws Exception {
        try (ProductDataAccess productDa = new ProductDataAccess()) {
            productDa.save(product);
        }
    }

    public static List<Product> findAll() throws Exception {
        try (ProductDataAccess productDa = new ProductDataAccess()) {
            return productDa.findAll();
        }
    }
}
