package com.mftplus.model.bl;

import com.mftplus.model.da.ProductDa;
import com.mftplus.model.entity.Product;

public class ProductBl {
    public void save(Product product) throws Exception {
        try (ProductDa productda = new ProductDa();) {}
    }
}
