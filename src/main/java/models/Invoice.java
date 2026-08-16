package models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Invoice {

    private String invoiceId;
    private Customer customer;
    private Store store;
    private LocalDateTime invoiceDate;
    private List<InvoiceLineItem> lineItems;
    private BigDecimal totalAmount;
    private BigDecimal totalTax;

    public Invoice(String invoiceId, Customer customer, Store store, LocalDateTime invoiceDate, BigDecimal totalAmount, BigDecimal totalTax) {
        this.invoiceId = invoiceId;
        this.customer = customer;
        this.store = store;
        this.invoiceDate = invoiceDate;
        this.totalAmount = totalAmount;
        this.totalTax = totalTax;
        this.lineItems = new ArrayList<>();
    }

    public Invoice() {
        this(UUID.randomUUID().toString(), null, null, LocalDateTime.now(), BigDecimal.ZERO, BigDecimal.ZERO);
    }

    public Invoice(Customer customer, Store store) {
        this(UUID.randomUUID().toString(), customer, store, LocalDateTime.now(), BigDecimal.ZERO, BigDecimal.ZERO);
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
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

    public List<InvoiceLineItem> getLineItems() {
        return lineItems;
    }

    public void setLineItems(List<InvoiceLineItem> lineItems) {
        this.lineItems = lineItems;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(BigDecimal totalTax) {
        this.totalTax = totalTax;
    }

    public LocalDateTime getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(LocalDateTime invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public void addLineItem(InvoiceLineItem item) {
        this.lineItems.add(item);
    }
}