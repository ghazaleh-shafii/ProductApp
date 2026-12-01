package com.mftplus.controller;

import com.mftplus.model.da.ProductDa;
import com.mftplus.model.entity.Product;

import java.util.List;

public class ProductController {
    public void save(Product product) throws Exception {
        try (ProductDa productDa = new ProductDa()) {
            productDa.save(product);
        }
    }

    public static List<Product> findAll() throws Exception {
        try (ProductDa productDa = new ProductDa()) {
            return productDa.findAll();
        }
    }
}
