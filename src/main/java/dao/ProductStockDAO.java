package dao;

import models.Product;
import models.ProductStock;
import dao.ProductDAO;
import dao.StoreDAO;
import config.DatabaseConnection;
import models.Store;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;

public class ProductStockDAO {
    ProductDAO productDao = new ProductDAO();
    StoreDAO storeDao = new StoreDAO();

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

    public ProductStock getProductStockById(String productId, Integer storeId){
        ProductStock productStock = null;
        String sql = "SELECT s.product_id, s.store_id, s.valid_from, s.valid_to, " +
                "s.stock_qty, s.stock_qty_piece, s.updated_date "+
                "FROM product_stocks s " +
                "WHERE s.product_id = ? AND s.store_id = ?";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){
            pstmt.setString(1, productId);
            pstmt.setInt(2, storeId);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    Product product = productDao.getProductById(productId);
                    Store store = storeDao.getStoreById(storeId);

                    productStock = new ProductStock(
                            product,
                            store,
                            rs.getObject("valid_from", java.time.LocalDate.class),
                            rs.getObject("valid_to", java.time.LocalDate.class),
                            rs.getBigDecimal("stock_qty"),
                            rs.getBigDecimal("stock_qty_piece"),
                            rs.getTimestamp("updated_date")
                    );
                }
            }

        }catch(SQLException e){
            System.out.println("Couldn't load product stock information: " + e.getMessage());
        }
        return productStock;
    }

    public ProductStock getProductStockById(String productId, Integer storeId, Connection conn) throws SQLException {
        ProductStock productStock = null;
        String sql = "SELECT s.product_id, s.store_id, s.valid_from, s.valid_to, " +
                "s.stock_qty, s.stock_qty_piece, s.updated_date "+
                "FROM product_stocks s " +
                "WHERE s.product_id = ? AND s.store_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, productId);
            pstmt.setInt(2, storeId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // Pass the shared connection down to product lookup as well!
                    Product product = productDao.getProductById(productId, conn);
                    Store store = storeDao.getStoreById(storeId); // (You can also overload StoreDAO if needed)

                    productStock = new ProductStock(
                            product,
                            store,
                            rs.getObject("valid_from", java.time.LocalDate.class),
                            rs.getObject("valid_to", java.time.LocalDate.class),
                            rs.getBigDecimal("stock_qty"),
                            rs.getBigDecimal("stock_qty_piece"),
                            rs.getTimestamp("updated_date")
                    );
                }
            }
        }
        return productStock;
    }


    public void updateStock(Connection conn, ProductStock productStock) throws SQLException {
        String update = "UPDATE product_stocks " +
                "SET stock_qty = ?, stock_qty_piece = ?, updated_date = CURRENT_TIMESTAMP " +
                "WHERE product_id = ?  AND store_id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(update)) {

            pstmt.setBigDecimal(1, productStock.getStockQty());
            pstmt.setBigDecimal(2, productStock.getStockQtyPiece());
            pstmt.setString(3, productStock.getProduct().getProductId());
            pstmt.setInt(4, productStock.getStore().getStoreId());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                System.out.println("✅ SUCCESS: Stock updated in database for Product ID: "
                        + productStock.getProduct().getProductId());
            } else {
                System.out.println("⚠️ WARNING: Could not find existing stock record to update for Product ID: "
                        + productStock.getProduct().getProductId());
            }
        }

    }
}
