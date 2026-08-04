package dao;

import models.ProductStock;
import config.DatabaseConnection;

import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;

public class ProductStockDAO {

    public void saveProductStock(ProductStock productStock){
        String insert = "INSERT INTO product_stocks(product_id, store_id, valid_from, valid_to, stock_qty, stock_qty_piece, " +
                       "updated_date) VALUES (?, ?, ?, ?, ?, ?, ?);";
        
        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insert)){
         
            pstmt.setString (1, productStock.getProduct().getProductId());
            pstmt.setInt(2, productStock.getStore().getStoreId());
            pstmt.setObject(3, productStock.getValidFrom());
            pstmt.setObject(4, productStock.getValidTo());
            pstmt.setBigDecimal(5, productStock.getStockQty());
            pstmt.setBigDecimal(6, productStock.getStockQtyPiece());
            pstmt.setObject(7, productStock.getUpdatedDate());

            int affectedRows = pstmt.executeUpdate();

            if(affectedRows > 0){
                System.out.println("Stock info for the product with id: " + productStock.getProduct().getProductId() +
                        " was saved successfully");
            }
        } catch(SQLException e){
            System.out.println("Couldn't save product stock information: " + e.getMessage());
        }
    }
}
