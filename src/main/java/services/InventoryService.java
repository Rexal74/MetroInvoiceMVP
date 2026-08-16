package services;

import dao.ProductDAO;
import dao.ProductStockDAO;
import models.Product;
import models.ProductStock;

import java.math.BigDecimal;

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

    public void deductStock(String productId, Integer storeId, BigDecimal purchasedBundles){

        ProductStock currentStock = productStockDao.getProductStockById(productId, storeId);
        Product product = productDao.getProductById(productId);

        if(currentStock != null && product != null){

            BigDecimal totalPiecesToDeduct = purchasedBundles.multiply(product.getBundleQty());

            BigDecimal newStockLevel = currentStock.getStockQty().subtract(totalPiecesToDeduct);

            currentStock.setStockQty(newStockLevel);
            productStockDao.updateStock(currentStock);

            System.out.println("📦 Stock deducted. Deducted " + totalPiecesToDeduct + " pieces. New level for " + productId + " is: " + newStockLevel);
        } else {
            System.out.println("⚠️ ERROR: Could not deduct stock. Product or Stock record missing.");
        }
    }
}