package models;

public class CorporateCustomer extends Customer {

    private String companyName;
    private String taxOffice;
    private String taxId;

    public CorporateCustomer(String customerId, String customerType, String fullAddress, String email,
                             boolean isInvoiceRegistered, String companyName, String taxOffice, String taxId){
        super(customerId, customerType, fullAddress, email, isInvoiceRegistered);
        this.companyName = companyName;
        this.taxOffice = taxOffice;
        this.taxId = taxId;
    }

    public CorporateCustomer(String customerType, String fullAddress, String email, boolean isInvoiceRegistered,
                             String companyName, String taxOffice, String taxId){
        super(customerType, fullAddress, email, isInvoiceRegistered);
        this.companyName = companyName;
        this.taxOffice = taxOffice;
        this.taxId = taxId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getTaxOffice() {
        return taxOffice;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public void setTaxOffice(String taxOffice) {
        this.taxOffice = taxOffice;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
