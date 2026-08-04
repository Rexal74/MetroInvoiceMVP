package dao;

import config.DatabaseConnection;
import models.ProductCategory;

import java.sql.*;

public class ProductCategoryDAO {

    public void saveCategory(ProductCategory productCategory){
        String insert = "INSERT INTO product_categories (tax_rate, category_name, is_active) VALUES (?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)){

            pstmt.setDouble(1, productCategory.getTaxRate());
            pstmt.setString(2, productCategory.getCategoryName());
            pstmt.setBoolean(3, productCategory.isActive());

            int affectedRows = pstmt.executeUpdate();

            if(affectedRows > 0){
                try(ResultSet generatedKeys = pstmt.getGeneratedKeys()){
                    if(generatedKeys.next()){
                        productCategory.setCategoryId(generatedKeys.getInt(1));
                        System.out.println("Category saved successfuly with id:" + productCategory.getCategoryId());
                    }
                }
            }
        } catch(SQLException e){
            System.out.println("Error saving Category: " + e.getMessage());
        }
    }

    public ProductCategory getCategoryById(Integer id){
        String select = "SELECT * FROM product_categories where category_id = ?";
        ProductCategory productCategory = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(select)){

            pstmt.setInt(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    productCategory = new ProductCategory(
                            rs.getInt("category_id"),
                            rs.getString("category_name"),
                            rs.getDouble("tax_rate"),
                            rs.getBoolean("is_active")
                    );
                }
            }
        } catch(SQLException e){
            System.out.println("Error retrieving category: " + e.getMessage());
        }
        return productCategory;
    }
}
