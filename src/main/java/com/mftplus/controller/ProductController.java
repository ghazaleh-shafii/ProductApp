package com.mftplus.controller;

import com.mftplus.model.bl.ProductBl;
import com.mftplus.model.entity.Product;

import java.util.List;

public class ProductController {
    public static String save(String name, String brand, double price) {
        try {
            Product product = Product.builder()
                    .name(name)
                    .brand(brand)
                    .price(price)
                    .build();
            ProductBl productBl = new ProductBl();
            productBl.save(product);
            return "Product Saved Successfully";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static String update(Long id, String name, String brand, double price) {
        try {
            Product product = Product.builder()
                    .id(id)
                    .name(name)
                    .brand(brand)
                    .price(price)
                    .build();
            ProductBl productBl = new ProductBl();
            productBl.update(product);
            return "Product Updated Successfully";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static String deleteById(Long id) {
        try {
            ProductBl productBl = new ProductBl();
            productBl.deleteById(id);
            return "Product Deleted Successfully";
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    public static Product findById(Long id) {
        try {
            ProductBl productBl = new ProductBl();
            return productBl.findById(id);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public static List<Product> findAll() {
        try {
            ProductBl productBl = new ProductBl();
            return productBl.findAll();
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}