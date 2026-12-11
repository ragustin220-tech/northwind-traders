package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Program {
    public static void main(String[] args) throws SQLException {

        String sqlAllProducts = """
                SELECT 
                ProductID,
                ProductName
                
                From products
               
                """;

        BasicDataSource basicDataSource = new BasicDataSource();

        basicDataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        basicDataSource.setUsername("root");
        basicDataSource.setPassword("yearup26");


        Connection connection = basicDataSource.getConnection();

        PreparedStatement statement = connection.prepareStatement(sqlAllProducts);

        ResultSet resultSet = statement.executeQuery();

        while(resultSet.next()){

            int productId = resultSet.getInt(1);
            String productName = resultSet.getString(2);

            Product product = new Product(productId, productName);

            System.out.println(product);
        }

        resultSet.close();

        statement.close();

        connection.close();

    }
}