package models;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

public class ProductPrice {
    private Product product;
    private Store store;
    private LocalDate validFrom;
    private LocalDate validTo;
    private BigDecimal unitSellingPrice;
    private ProductCategory productCategory;
    private BigDecimal totalSellingPrice;
    private Timestamp updatedDate;

    public ProductPrice(Product product, Store store, LocalDate validFrom, LocalDate validTo, BigDecimal unitSellingPrice,
                        ProductCategory productCategory, BigDecimal totalSelllingPrice, Timestamp updatedDate){
        this.product = product;
        this.store = store;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.unitSellingPrice = unitSellingPrice;
        this.productCategory = productCategory;
        this.totalSellingPrice = totalSelllingPrice;
        this.updatedDate  = updatedDate;
    }

    public ProductPrice(Product product, Store store, LocalDate validFrom, LocalDate validTo, BigDecimal unitSellingPrice,
                        ProductCategory productCategory, BigDecimal totalSellingPrice){
        this(product, store, validFrom, validTo, unitSellingPrice, productCategory, totalSellingPrice
                ,new Timestamp(System.currentTimeMillis()));
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public ProductCategory getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(ProductCategory productCategory) {
        this.productCategory = productCategory;
    }

    public BigDecimal getUnitSellingPrice() {
        return unitSellingPrice;
    }

    public void setUnitSellingPrice(BigDecimal unitSellingPrice) {
        this.unitSellingPrice = unitSellingPrice;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }

    public BigDecimal getTotalSellingPrice() {
        return totalSellingPrice;
    }
}
