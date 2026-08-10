package models;

import java.math.BigDecimal;
import java.util.UUID;

public class InvoiceLineItem {
private String invoiceLineItemId;
private String invoiceId;
private Product product;
private BigDecimal quantity;
private BigDecimal unitPrice;
private Double taxRate;
private BigDecimal totalPrice;

    public InvoiceLineItem(String invoiceLineItemId, String invoiceId, Product product, BigDecimal quantity,
                           BigDecimal unitPrice, Double taxRate, BigDecimal totalPrice) {
        this.invoiceLineItemId = invoiceLineItemId;
        this.invoiceId = invoiceId;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.taxRate = taxRate;
        this.totalPrice = totalPrice;
    }

    public InvoiceLineItem(String invoiceId, Product product, BigDecimal quantity, BigDecimal unitPrice,
                           Double taxRate, BigDecimal totalPrice){
        this(UUID.randomUUID().toString(), invoiceId, product, quantity, unitPrice, taxRate, totalPrice);
    }

    public void setInvoiceLineItemId(String invoiceLineItemId) {
        this.invoiceLineItemId = invoiceLineItemId;
    }

    public String getInvoiceLineItemId() {
        return invoiceLineItemId;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(Double taxRate) {
        this.taxRate = taxRate;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
}
