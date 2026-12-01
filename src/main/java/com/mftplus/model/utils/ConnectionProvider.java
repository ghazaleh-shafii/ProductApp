package com.mftplus.model.utils;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class ConnectionProvider {
    private final static BasicDataSource dataSource = new BasicDataSource();

    static {
        dataSource.setDriverClassName("oracle.jdbc.OracleDriver");
        dataSource.setUrl("jdbc:oracle:thin:@localhost:1521:xe");
        dataSource.setUsername("java");
        dataSource.setPassword("java123");
        dataSource.setMinIdle(5);
        dataSource.setMaxTotal(20);
    }

    public Connection getConnection() throws SQLException {
        System.out.println("Get New Connection");
        return dataSource.getConnection();
    }
}
