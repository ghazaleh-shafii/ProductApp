package com.mftplus;

import com.mftplus.controller.ProductController;

public class Main {
    public static void main(String[] args) {
        System.out.println(ProductController.save("Laptop", "Asus", 45000.0));
        System.out.println(ProductController.findAll());
    }
}