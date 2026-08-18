package services;

import dao.ProductDAO;
import dao.ProductStockDAO;
import models.Product;
import models.ProductStock;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

public class InventoryService {

    private ProductStockDAO productStockDao;
    private ProductDAO productDao;

    public InventoryService(ProductStockDAO productStockDao, ProductDAO productDao){
        this.productStockDao = productStockDao;
        this.productDao = productDao;
    }

    public void verifyStock(String productId, Integer storeId, BigDecimal requestedBundles){
        if(requestedBundles == null || requestedBundles.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("VALIDATION FAILED: Requested quantity must be greater than zero.");
        }

        ProductStock currentStock = productStockDao.getProductStockById(productId, storeId);
        Product product = productDao.getProductById(productId);

        if(currentStock == null || product == null){
            throw new IllegalArgumentException("VALIDATION FAILED: Product or Stock does not exist for Product: " + productId +
                    " in Store: " + storeId);
        }

        BigDecimal totalPiecesRequested = requestedBundles.multiply(product.getBundleQty());

        if(currentStock.getStockQty().compareTo(totalPiecesRequested) < 0){
            throw new IllegalArgumentException("INSUFFICIENT STOCK: Tried to buy " + totalPiecesRequested +
                    " items, but Store: " + storeId +
                    " only has " + currentStock.getStockQty() + " left.");
        }

        System.out.println("✅ Stock verified for Product: " + productId + " (Needed: " + totalPiecesRequested + " pieces)");
    }


    public void deductStock(String productId, Integer storeId, BigDecimal purchasedBundles, Connection conn) throws SQLException {

        ProductStock currentStock = productStockDao.getProductStockById(productId, storeId);
        Product product = productDao.getProductById(productId);

        if(currentStock != null && product != null){

            BigDecimal totalPiecesToDeduct = purchasedBundles.multiply(product.getBundleQty());

            BigDecimal newStockLevel = currentStock.getStockQty().subtract(totalPiecesToDeduct);

            currentStock.setStockQty(newStockLevel);


            productStockDao.updateStock(conn, currentStock);

            System.out.println("📦 Stock deducted. Deducted " + totalPiecesToDeduct
                               + " pieces. New level for " + productId + " is: " + newStockLevel);
        } else {

            throw new SQLException("⚠️ ERROR: Could not deduct stock. Product or Stock record missing.");
        }
    }

    public void addStock(String productId, Integer storeId, BigDecimal incomingBundles) {

        ProductStock currentStock = productStockDao.getProductStockById(productId, storeId);
        Product product = productDao.getProductById(productId);

        if(currentStock != null && product != null){


            BigDecimal totalPiecesToAdd = incomingBundles.multiply(product.getBundleQty());


            BigDecimal newStockLevel = currentStock.getStockQty().add(totalPiecesToAdd);


            currentStock.setStockQty(newStockLevel);


            try (Connection conn = config.DatabaseConnection.getConnection()) {
                productStockDao.updateStock(conn, currentStock);
                System.out.println("🚛 Stock added. Added " + totalPiecesToAdd + " pieces. New level for " + productId + " is: " + newStockLevel);
            } catch (SQLException e) {
                System.out.println("❌ ERROR: Database failed to save the new stock level.");
                e.printStackTrace();
            }

        } else {
            System.out.println("⚠️ ERROR: Could not add stock. Product or Stock record missing for ID: " + productId);
        }
    }
}