package models;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDate;

public class ProductStock {
    private Product product;
    private Store store;
    private LocalDate validFrom;
    private LocalDate validTo;
    private BigDecimal stockQty;
    private Timestamp updatedDate;

    public ProductStock(Product product, Store store, LocalDate validFrom, LocalDate validTo, BigDecimal stockQty,
                         Timestamp updatedDate){
        this.product = product;
        this.store = store;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.stockQty = stockQty;
        this.updatedDate  = new Timestamp(System.currentTimeMillis());
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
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

    public BigDecimal getStockQty() {
        return stockQty;
    }

    public void setStockQty(BigDecimal stockQty) {
        this.stockQty = stockQty;
    }


    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }

}
