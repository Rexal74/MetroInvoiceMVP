package models;

import java.util.UUID;

public abstract class Customer {
    private String customerId;
    private String customerType;
    private String email;
    private String fullAddress;
    private boolean isInvoiceRegistered;
    private boolean isActive = true;

    public Customer(String customerId, String customerType, String fullAddress, String email, boolean isInvoiceRegistered){
        this.customerId = customerId;
        this.customerType = customerType;
        this.fullAddress = fullAddress;
        this.email = email;
        this.isInvoiceRegistered = isInvoiceRegistered;
    }

    public Customer(String customerType, String fullAddress, String email, boolean isInvoiceRegistered){
        this(UUID.randomUUID().toString(), customerType, fullAddress, email, isInvoiceRegistered );
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerType() {
        return customerType;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public String getEmail() {
        return email;
    }

    public boolean isInvoiceRegistered() {
        return isInvoiceRegistered;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setInvoiceRegistered(boolean invoiceRegistered) {
        isInvoiceRegistered = invoiceRegistered;
    }
}
