package models;

import java.util.UUID;

public class Customer {
    private String customerId;
    private String customerType;
    private String companyName;
    private String taxOffice;
    private String firstName;
    private String lastName;
    private String taxId;
    private String fullAddress;
    private String email;
    private boolean isInvoiceRegistered;

    public Customer(){
        this.customerId = UUID.randomUUID().toString();
    }

   public Customer(String companyName, String taxOffice, String taxId, String email, boolean isInvoiceRegistered){
        this.customerId = UUID.randomUUID().toString();
        this.companyName = companyName;
        this.taxOffice = taxOffice;
        this.taxId = taxId;
        this.email = email;
        this.isInvoiceRegistered = isInvoiceRegistered;
   }

    public String getCustomerId() {
        return customerId;
    }

    public boolean isInvoiceRegistered() {
        return isInvoiceRegistered;
    }

    public String getEmail() {
        return email;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public String getTaxId() {
        return taxId;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
