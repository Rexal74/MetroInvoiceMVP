package models;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.UUID;

public class Invoice {

    private String invoiceId;
    private Customer customer;
    private Store store;
    private Timestamp invoiceDate;
    private ArrayList<Product> lineItems;
    private BigDecimal totalAmount;
    private BigDecimal totalTax;

    public Invoice(){
        this.invoiceId = UUID.randomUUID().toString();
        this.lineItems = new ArrayList<>();
    }

    public Invoice(Customer customer){
        this.invoiceId = UUID.randomUUID().toString();
        this.lineItems = new ArrayList<>();
        this.totalAmount = BigDecimal.ZERO;
        this.totalTax = BigDecimal.ZERO;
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

    public ArrayList<Product> getLineItems() {
        return lineItems;
    }

    public void setLineItems(ArrayList<Product> lineItems) {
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

    public Timestamp getInvoiceDate() {
        return invoiceDate;
    }

    public void setInvoiceDate(Timestamp invoiceDate) {
        this.invoiceDate = invoiceDate;
    }

    public void addLineItem(Product product){
        this.lineItems.add(product);
    }
}


