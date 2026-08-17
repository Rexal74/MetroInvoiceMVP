package dao;

import config.DatabaseConnection;
import models.Product;
import models.ProductCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductDAO {
    public void saveProduct(Product product){
        String insert = "INSERT INTO products(product_id, product_name, category_id, bundle_qty, bundle_content, " +
                        "barcode_no, is_active, base_product_id) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insert)){

            pstmt.setString(1, product.getProductId());
            pstmt.setString(2, product.getProductName());
            pstmt.setInt(3, product.getTaxCategory().getCategoryId());
            pstmt.setBigDecimal(4, product.getBundleQty());
            pstmt.setBigDecimal(5, product.getBundleContent());
            pstmt.setString(6, product.getBarcodeNo());
            pstmt.setBoolean(7, product.getIsActive());
            pstmt.setString(8, product.getBaseProductId());


            int affectedRows = pstmt.executeUpdate();

            if(affectedRows > 0){
                System.out.println("Product is saved with id " + product.getProductId());
            }
        } catch(SQLException e){
            System.out.println("Error saving product " + e.getMessage());
        }
    }

    public Product getProductById(String id){
        String select = "SELECT p.product_id, p.product_name, p.category_id, p.bundle_qty, p.bundle_content, " +
                "p.barcode_no, p.is_active AS product_is_active, p.base_product_id, " +
                "t.category_id, t.tax_rate, t.is_active AS cat_is_active, t.category_name " +
                "FROM products p " +
                "JOIN product_categories t ON p.category_id = t.category_id " +
                "WHERE p.product_id = ?";

        Product product = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(select)){
            pstmt.setString(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    ProductCategory productCategory = new ProductCategory(
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getDouble("tax_rate"),
                            rs.getBoolean("cat_is_active")
                    );

                return product = new Product(
                        rs.getString("product_id"),
                        rs.getString("product_name"),
                        productCategory,
                        rs.getBigDecimal("bundle_qty"),
                        rs.getBigDecimal("bundle_content"),
                        rs.getString("barcode_no"),
                        rs.getString("base_product_id"),
                        rs.getBoolean("product_is_active")
                );
                }
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }



}
