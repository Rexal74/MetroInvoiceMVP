package com.yourcompany;
import dao.CustomerDAO;
import models.CorporateCustomer;
import models.Customer;
import models.Product;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        CorporateCustomer testCorp = new CorporateCustomer(
                "Corporate",
                "Istanbul",
                "b2b@metro.com",
                true,
                "Metro Tech A.S.",
                "Besiktas Vergi Dairesi",
                "1234567890"

        );

        // 2. Execute your DAO
        CustomerDAO dao = new CustomerDAO();
        dao.saveCustomer(testCorp);
    }

}