package models;

import java.math.BigDecimal;

public class Product {

    private static int idCounter = 1;

    private int productId;
    private BigDecimal price;
    private String taxCategory;
    private int bundleNo;
    private String baseProductId;
    private int storeId;
    private int stockQuantity;

    public Product(){
        this.productId = idCounter++;
    }

    public Product(BigDecimal price, String taxCategory, int bundleNo, String baseProductId, int storeId, int stockQuantity) {
        this.productId = idCounter++;
        this.price = price;
        this.taxCategory = taxCategory;
        this.bundleNo = bundleNo;
        this.baseProductId = baseProductId;
        this.storeId = storeId;
        this.stockQuantity = stockQuantity;
    }

    public int getProductId() {
        return productId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getTaxCategory() {
        return taxCategory;
    }

    public int getBundleNo() {
        return bundleNo;
    }

    public String getBaseProductId() {
        return baseProductId;
    }

    public int getStoreId() {
        return storeId;
    }

    public int getStockQuantity(){
        return stockQuantity;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setTaxCategory(String taxCategory) {
        this.taxCategory = taxCategory;
    }

    public void setBundleNo(int bundleNo) {
        this.bundleNo = bundleNo;
    }

    public void setBaseProductId(String baseProductId) {
        this.baseProductId = baseProductId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }

    public void setStockQuantity(int stockQuantity){
        this.stockQuantity = stockQuantity;
    }
}
