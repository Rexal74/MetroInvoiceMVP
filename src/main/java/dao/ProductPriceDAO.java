package dao;

import models.Product;
import models.ProductCategory;
import models.ProductPrice;

import config.DatabaseConnection;
import models.Store;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductPriceDAO {

    ProductDAO productDao = new ProductDAO();
    ProductCategoryDAO productCategoryDao = new ProductCategoryDAO();
    StoreDAO storeDao = new StoreDAO();

    public void saveProductPrice(ProductPrice productPrice){
        String insert = "INSERT INTO product_prices(product_id, store_id, valid_from, valid_to, unit_selling_price, " +
                "product_category, total_selling_price, updated_date) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insert)){

            pstmt.setString(1, productPrice.getProduct().getProductId());
            pstmt.setInt(2, productPrice.getStore().getStoreId());
            pstmt.setObject(3, productPrice.getValidFrom());
            pstmt.setObject(4, productPrice.getValidTo());
            pstmt.setBigDecimal(5, productPrice.getUnitSellingPrice());
            pstmt.setInt(6, productPrice.getProductCategory().getCategoryId());
            pstmt.setBigDecimal(7, productPrice.getTotalSellingPrice());
            pstmt.setObject(8, productPrice.getUpdatedDate());

            int affectedRows = pstmt.executeUpdate();
            if(affectedRows > 0){
                System.out.println("Product price for product with id: " + productPrice.getProduct().getProductId() +
                        "has been saved successfully");
            }

        } catch(SQLException e){
            System.out.println("Product price for the related product was not able to be saved: " + e.getMessage());
        }

    }

    public ProductPrice getProductPriceById(String productId, Integer storeId){
        String select = "SELECT * FROM product_prices WHERE product_id = ? AND store_id = ?";
        ProductPrice productPrice = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(select)){

            pstmt.setString(1, productId);
            pstmt.setInt(2, storeId);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    Product product = productDao.getProductById(productId);
                    Store store = storeDao.getStoreById(storeId);
                    ProductCategory productCategory = productCategoryDao.getCategoryById(
                            rs.getInt("product_category"));

                    productPrice = new ProductPrice(
                            product,
                            store,
                            rs.getObject("valid_from", java.time.LocalDate.class),
                            rs.getObject("valid_to", java.time.LocalDate.class),
                            rs.getBigDecimal("unit_selling_price"),
                            productCategory,
                            rs.getBigDecimal("total_selling_price"),
                            rs.getTimestamp("updated_date")
                    );
                }
            }
        } catch(SQLException e){
            System.out.println("Couldn't retrieve product price data: " + e.getMessage());
        }

        return productPrice;
    }
}
