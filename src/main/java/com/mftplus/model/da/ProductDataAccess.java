package com.mftplus.model.da;

import com.mftplus.model.entity.Product;
import com.mftplus.model.utils.ConnectionProvider;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDataAccess {
    private ConnectionProvider connectionProvider = new ConnectionProvider();
    private Connection connection;
    private PreparedStatement preparedStatement;

    public void save(Product product) throws SQLException {
        connection = connectionProvider.getConnection();
        preparedStatement = connection.prepareStatement(
                "INSERT INTO PRODUCTS (ID, NAME, BRAND, PRICE) VALUES (PRODUCT_SEQ.NEXTVAL, ?, ?, ?)"
        );
        preparedStatement.setString(1, product.getName());
        preparedStatement.setString(2, product.getBrand());
        preparedStatement.setDouble(3, product.getPrice());
        preparedStatement.execute();
        close();
    }

    public void update(Product product) throws SQLException {
        connection = connectionProvider.getConnection();
        preparedStatement = connection.prepareStatement(
                "UPDATE PRODUCTS SET NAME=?, BRAND=?, PRICE=? WHERE ID=?"
        );
        preparedStatement.setString(1, product.getName());
        preparedStatement.setString(2, product.getBrand());
        preparedStatement.setDouble(3, product.getPrice());
        preparedStatement.setLong(4, product.getId());
        preparedStatement.execute();
        close();
    }

    public void deleteById(Long productId) throws SQLException {
        connection = connectionProvider.getConnection();
        preparedStatement = connection.prepareStatement(
                "DELETE FROM PRODUCTS WHERE ID=?"
        );
        preparedStatement.setLong(1, productId);
        preparedStatement.execute();
        close();
    }

    public Product findById(Long productId) throws SQLException {
        connection = connectionProvider.getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM PRODUCTS WHERE ID=?"
        );
        preparedStatement.setLong(1, productId);
        ResultSet resultSet = preparedStatement.executeQuery();
        Product product = null;
        if (resultSet.next()) {
            product = Product
                    .builder()
                    .id(resultSet.getLong("ID"))
                    .name(resultSet.getString("NAME"))
                    .brand(resultSet.getString("BRAND"))
                    .price(resultSet.getDouble("PRICE"))
                    .build();
        }
        close();
        return product;
    }

    public List<Product> findAll() throws SQLException {
        connection = connectionProvider.getConnection();
        preparedStatement = connection.prepareStatement(
                "SELECT * FROM PRODUCTS"
        );
        ResultSet resultSet = preparedStatement.executeQuery();

        List<Product> productList = new ArrayList<>();
        while (resultSet.next()) {
            Product product = Product
                    .builder()
                    .id(resultSet.getLong("ID"))
                    .name(resultSet.getString("NAME"))
                    .brand(resultSet.getString("BRAND"))
                    .price(resultSet.getDouble("PRICE"))
                    .build();
            productList.add(product);
        }
        close();
        return productList;
    }

    public void close() throws SQLException {
        preparedStatement.close();
        connection.close();
    }
}