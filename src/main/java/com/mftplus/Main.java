package com.mftplus;

import com.mftplus.model.bl.ProductController;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println(ProductController.findAll());
    }

}