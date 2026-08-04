package models;

import java.math.BigDecimal;
import java.util.UUID;

public class Product {

    private String productId;
    private String productName;
    private ProductCategory taxCategory;
    private BigDecimal bundleQty;
    private BigDecimal bundleContent;
    private String barcodeNo;
    private String baseProductId;
    private Boolean isActive;

    // 1. MASTER CONSTRUCTOR (Used when reading existing rows from PostgreSQL)
    public Product(String productId, String productName, ProductCategory taxCategory,
                   BigDecimal bundleQty, BigDecimal bundleContent, String barcodeNo,
                   String baseProductId, Boolean isActive) {
        this.productId = productId;
        this.productName = productName;
        this.taxCategory = taxCategory;
        this.bundleQty = bundleQty;
        this.bundleContent = bundleContent;
        this.barcodeNo = barcodeNo;
        this.baseProductId = baseProductId;
        this.isActive = isActive;
    }

    // 2. CONSTRUCTOR FOR NEW BUNDLE / MULTI-PACK (Auto-generates new UUID, defaults isActive to true)
    public Product(String productName, ProductCategory taxCategory, String barcodeNo,
                   BigDecimal bundleQty, BigDecimal bundleContent, String baseProductId) {
        this(UUID.randomUUID().toString(), productName, taxCategory, bundleQty,
                bundleContent, barcodeNo, baseProductId, true);
    }

    // 3. CONSTRUCTOR FOR NEW BASE PRODUCT (baseProductId = null, bundleContent = null)
    public Product(String productName, ProductCategory taxCategory, String barcodeNo, BigDecimal bundleQty) {
        this(productName, taxCategory, barcodeNo, bundleQty, null, null);
    }

    // 4. CONSTRUCTOR FOR SIMPLE BASE PRODUCT (Default bundleQty = 1)
    public Product(String productName, ProductCategory taxCategory, String barcodeNo) {
        this(productName, taxCategory, barcodeNo, BigDecimal.ONE, null, null);
    }


    // --- GETTERS & SETTERS ---

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public ProductCategory getTaxCategory() {
        return taxCategory;
    }

    public void setTaxCategory(ProductCategory taxCategory) {
        this.taxCategory = taxCategory;
    }

    public BigDecimal getBundleQty() {
        return bundleQty;
    }

    public void setBundleQty(BigDecimal bundleQty) {
        this.bundleQty = bundleQty;
    }

    public BigDecimal getBundleContent() {
        return bundleContent;
    }

    public void setBundleContent(BigDecimal bundleContent) {
        this.bundleContent = bundleContent;
    }

    public String getBarcodeNo() {
        return barcodeNo;
    }

    public void setBarcodeNo(String barcodeNo) {
        this.barcodeNo = barcodeNo;
    }

    public String getBaseProductId() {
        return baseProductId;
    }

    public void setBaseProductId(String baseProductId) {
        this.baseProductId = baseProductId;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }
}