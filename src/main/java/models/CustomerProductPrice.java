package models;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

public class CustomerProductPrice {
    private Product product;
    private Customer customer;
    private Store store;
    private LocalDate validFrom;
    private LocalDate validTo;
    private BigDecimal customerUnitPrice;
    private ProductCategory productCategory;
    private BigDecimal totalSellingPrice;
    private Timestamp updatedDate;

    public CustomerProductPrice(Product product, Customer customer, Store store, LocalDate validFrom, LocalDate validTo,
                                BigDecimal unitSellingPrice, ProductCategory productCategory,
                                BigDecimal totalSellingPrice, Timestamp updatedDate) {
        this.product = product;
        this.customer = customer;
        this.store = store;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.customerUnitPrice = unitSellingPrice;
        this.productCategory = productCategory;
        this.totalSellingPrice = totalSellingPrice;
        this.updatedDate = updatedDate;
    }

    public CustomerProductPrice(Product product, Customer customer, Store store, LocalDate validFrom, LocalDate validTo,
                                BigDecimal unitSellingPrice, ProductCategory productCategory, BigDecimal totalSellingPrice){
        this(product, customer, store, validFrom, validTo, unitSellingPrice,
                productCategory, totalSellingPrice, new Timestamp(System.currentTimeMillis()));
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }

    public LocalDate getValidFrom() {
        return validFrom;
    }

    public void setValidFrom(LocalDate validFrom) {
        this.validFrom = validFrom;
    }

    public LocalDate getValidTo() {
        return validTo;
    }

    public void setValidTo(LocalDate validTo) {
        this.validTo = validTo;
    }

    public BigDecimal getCustomerUnitPrice() {
        return customerUnitPrice;
    }

    public void setCustomerUnitPrice(BigDecimal unitSellingPrice) {
        this.customerUnitPrice = unitSellingPrice;
    }

    public ProductCategory getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(ProductCategory productCategory) {
        this.productCategory = productCategory;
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
