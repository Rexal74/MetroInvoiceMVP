package models;

public class IndividualCustomer extends Customer{
    private String firstName;
    private String lastName;
    private String tckn;

    public IndividualCustomer(String customerId, String customerType, String fullAddress, String email,
                              boolean isInvoiceRegistered, String firstName, String lastName, String tckn) {
        super(customerId, customerType, fullAddress, email, isInvoiceRegistered);
        this.firstName = firstName;
        this.lastName = lastName;
        if(tckn == null || tckn.trim().isEmpty()){
            this.tckn = "11111111111";
        }else{
            this.tckn = tckn;
        }
    }

    public IndividualCustomer(String customerType, String fullAddress, String email,
                              boolean isInvoiceRegistered, String firstName, String lastName, String tckn) {
        super(customerType, fullAddress, email, isInvoiceRegistered);
        this.firstName = firstName;
        this.lastName = lastName;
        if(tckn == null || tckn.trim().isEmpty()){
            this.tckn = "11111111111";
        }else{
            this.tckn = tckn;
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getTckn() {
        return tckn;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setTckn(String tckn) {
        this.tckn = tckn;
    }
}
