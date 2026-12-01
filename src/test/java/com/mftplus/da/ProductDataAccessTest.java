package com.mftplus.da;

import com.mftplus.ProductDataAccess;
import com.mftplus.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductDataAccessTest {
    ProductDataAccess productDa = new ProductDataAccess();
    Product product;

    @BeforeEach
    public void init() {
        product = Product.builder()
                .name("Laptop")
                .brand("Asus")
                .price(45000.0)
                .build();
    }

    @Test
    public void saveTest() throws SQLException {
        productDa.save(product);
        List<Product> products = productDa.findAll();
        assertFalse(products.isEmpty());
    }

    @Test
    public void updateTest() throws SQLException {
        product.setId(1L);
        product.setName("Mobile");
        product.setBrand("Samsung");
        product.setPrice(30000.0);
        productDa.update(product);

        Product foundProduct = productDa.findById(1L);
        assertNotNull(foundProduct);
        assertEquals("Mobile", foundProduct.getName());
        assertEquals("Samsung", foundProduct.getBrand());
        assertEquals(30000.0, foundProduct.getPrice());
    }

    @Test
    public void deleteTest() throws SQLException {
        productDa.deleteById(1L);

        Product foundProduct = productDa.findById(1L);
        assertNull(foundProduct);
    }

    @Test
    public void findByIdTest() throws SQLException {
        Product foundProduct = productDa.findById(1L);
        assertNotNull(foundProduct);
    }

    @Test
    public void findAllTest() throws SQLException {
        List<Product> foundProducts = productDa.findAll();
        assertNotNull(foundProducts);
    }
}