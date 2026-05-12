package com.example.shop_db.dao;


import com.example.shop_db.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    private String jdbcURL = "jdbc:mysql://localhost:3306/shop_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "";

    private static final String INSERT_PRODUCTS_SQL =
            "INSERT INTO products (name, price, url_image) VALUES (?, ?, ?)";

    private static final String SELECT_PRODUCT_BY_ID =
            "SELECT * FROM products WHERE id = ?";

    private static final String SELECT_ALL_PRODUCTS =
            "SELECT * FROM products";

    private static final String DELETE_PRODUCTS_SQL =
            "DELETE FROM products WHERE id = ?";

    private static final String UPDATE_PRODUCTS_SQL =
            "UPDATE products SET name = ?, price = ?, url_image = ? WHERE id = ?";

    protected Connection getConnection() {
        Connection connection = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    jdbcURL,
                    jdbcUsername,
                    jdbcPassword
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return connection;
    }

    // SELECT ALL
    public List<Product> selectAllProducts() {

        List<Product> products = new ArrayList<>();

        try (
                Connection connection = getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(SELECT_ALL_PRODUCTS);
        ) {

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                String urlImage = rs.getString("url_image");

                products.add(
                        new Product(id, name, price, urlImage)
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }

    // INSERT
    public void insertProduct(Product product) {

        try (
                Connection connection = getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(INSERT_PRODUCTS_SQL);
        ) {

            preparedStatement.setString(1, product.getName());
            preparedStatement.setDouble(2, product.getPrice());
            preparedStatement.setString(3, product.getUrlImage());

            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT BY ID
    public Product selectProduct(int id) {

        Product product = null;

        try (
                Connection connection = getConnection();

                PreparedStatement preparedStatement =
                        connection.prepareStatement(SELECT_PRODUCT_BY_ID);
        ) {

            preparedStatement.setInt(1, id);

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {

                String name = rs.getString("name");
                double price = rs.getDouble("price");
                String urlImage = rs.getString("url_image");

                product = new Product(id, name, price, urlImage);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return product;
    }

    // UPDATE
    public boolean updateProduct(Product product) {

        boolean rowUpdated = false;

        try (
                Connection connection = getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(UPDATE_PRODUCTS_SQL);
        ) {

            statement.setString(1, product.getName());
            statement.setDouble(2, product.getPrice());
            statement.setString(3, product.getUrlImage());
            statement.setInt(4, product.getId());

            rowUpdated = statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowUpdated;
    }

    // DELETE
    public boolean deleteProduct(int id) {

        boolean rowDeleted = false;

        try (
                Connection connection = getConnection();

                PreparedStatement statement =
                        connection.prepareStatement(DELETE_PRODUCTS_SQL);
        ) {

            statement.setInt(1, id);

            rowDeleted = statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rowDeleted;
    }
}