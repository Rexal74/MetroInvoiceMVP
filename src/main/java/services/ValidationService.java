package services;

import models.CorporateCustomer;
import models.Customer;
import models.IndividualCustomer;

public class ValidationService {

    public void validateCustomer(Customer customer){
        if(customer == null){
            throw new IllegalArgumentException("FATAL: Customer cannot be null! ");
        }

        if(customer instanceof CorporateCustomer){
            CorporateCustomer corp = (CorporateCustomer) customer;
            String vkn = corp.getTaxId();

            if(vkn == null || !vkn.matches("\\d{10}")){
                throw new IllegalArgumentException("VALIDATION FAILED VKN must be exactly 10 digits long");
            }
            System.out.println("Corporate VKN validated:  " + vkn);
        }

        else if(customer instanceof IndividualCustomer){
            IndividualCustomer ind = (IndividualCustomer) customer;
            String tckn = ind.getTckn();

            if(tckn == null || !tckn.matches("\\d{11}")){
                throw new IllegalArgumentException("VALIDATION FAILED TCKN must be exactly 11 digits long");
            }
            System.out.println("Individual TCKN validated: " + tckn);
        }
        else{
            throw new IllegalArgumentException("VALIDATION FAILED Customer type unkown! ");
        }
    }
}
