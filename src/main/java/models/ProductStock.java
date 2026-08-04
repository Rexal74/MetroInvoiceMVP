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
    private BigDecimal stockQtyPiece;
    private Timestamp updatedDate;

    public ProductStock(Product product, Store store, LocalDate validFrom, LocalDate validTo, BigDecimal stockQty,
                        BigDecimal stockQtyPiece, Timestamp updatedDate){
        this.product = product;
        this.store = store;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.stockQty = stockQty;
        this.stockQtyPiece = stockQtyPiece;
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

    public BigDecimal getStockQtyPiece() {
        return stockQtyPiece;
    }

    public void setStockQtyPiece(BigDecimal stockQtyPiece) {
        this.stockQtyPiece = stockQtyPiece;
    }

    public Timestamp getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(Timestamp updatedDate) {
        this.updatedDate = updatedDate;
    }
}
