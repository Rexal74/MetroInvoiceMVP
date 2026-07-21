package models;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.UUID;

public class Invoice {

    private String invoiceId;
    private Customer buyer;
    private ArrayList<Product> lineItems;
    private BigDecimal totalAmount;
    private BigDecimal totalTax;

    public Invoice(){
        this.invoiceId = UUID.randomUUID().toString();
        this.lineItems = new ArrayList<>();
    }

    public Invoice(Customer buyer){
        this.invoiceId = UUID.randomUUID().toString();
        this.lineItems = new ArrayList<>();
        this.totalAmount = BigDecimal.ZERO;
        this.totalTax = BigDecimal.ZERO;
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public Customer getBuyer() {
        return buyer;
    }

    public ArrayList<Product> getLineItems() {
        return lineItems;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getTotalTax() {
        return totalTax;
    }

    public void setBuyer(Customer buyer) {
        this.buyer = buyer;
    }

    public void setLineItems(ArrayList<Product> lineItems) {
        this.lineItems = lineItems;
    }

}


