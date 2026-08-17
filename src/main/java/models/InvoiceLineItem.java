package models;

import java.math.BigDecimal;
import java.util.UUID;

public class InvoiceLineItem {

    private Integer invoiceLineItemId;
    private String invoiceId;
    private Product product;
    private BigDecimal quantity;
    private BigDecimal unitPrice;
    private Double taxRate;
    private BigDecimal taxAmount;
    private BigDecimal totalPrice;


    public InvoiceLineItem() {
    }

    public InvoiceLineItem(Integer invoiceLineItemId, String invoiceId, Product product, BigDecimal quantity,
                           BigDecimal unitPrice, Double taxRate, BigDecimal taxAmount, BigDecimal totalPrice) {
        this.invoiceLineItemId = invoiceLineItemId;
        this.invoiceId = invoiceId;
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.taxRate = taxRate;
        this.taxAmount = taxAmount;
        this.totalPrice = totalPrice;
    }


    public InvoiceLineItem(String invoiceId, Product product, BigDecimal quantity, BigDecimal unitPrice,
                           Double taxRate, BigDecimal taxAmount, BigDecimal totalPrice){
        this(null, invoiceId, product, quantity, unitPrice, taxRate, taxAmount, totalPrice);
    }



    public Integer getInvoiceLineItemId() {
        return invoiceLineItemId;
    }

    public void setInvoiceLineItemId(Integer invoiceLineItemId) {
        this.invoiceLineItemId = invoiceLineItemId;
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


    public BigDecimal getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(BigDecimal taxAmount) {
        this.taxAmount = taxAmount;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }
}