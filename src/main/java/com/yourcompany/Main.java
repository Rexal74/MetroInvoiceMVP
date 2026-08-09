package com.yourcompany;
import dao.*;
import models.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.sql.Timestamp;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CustomerDAO customerDao = new CustomerDAO();
        StoreDAO storeDao = new StoreDAO();
        ProductCategoryDAO productCategoryDao = new ProductCategoryDAO();
        ProductDAO productDao = new ProductDAO();
        ProductStockDAO productStockDao = new ProductStockDAO();
        ProductPriceDAO productPriceDao = new ProductPriceDAO();
        CustomerProductPriceDAO customerProductPriceDao = new CustomerProductPriceDAO();

        LocalDate today = LocalDate.now();
        java.sql.Timestamp now = java.sql.Timestamp.valueOf(LocalDateTime.now());

        Product product = productDao.getProductById("333adb89-241e-4210-99b5-0bdaa0a786e3");
        Store store = storeDao.getStoreById(1);
        ProductCategory productCategory = productCategoryDao.getCategoryById(1);
        Customer customer = null;

        BigDecimal unitSellingPrice = BigDecimal.valueOf(80);
        BigDecimal taxRate = BigDecimal.valueOf(productCategory.getTaxRate() + 1);
        BigDecimal totalSellingPrice = unitSellingPrice.multiply(taxRate);

        customer = customerDao.getCustomerById("ca2b720d-b404-47c8-a66c-8103cf2dc698");

        CustomerProductPrice customerProductPrice = customerProductPriceDao.getCustomerProductPriceById(
                "333adb89-241e-4210-99b5-0bdaa0a786e3", "ca2b720d-b404-47c8-a66c-8103cf2dc698", 1);

        if(customer != null) {
            System.out.println(customerProductPrice.getCustomer().getEmail() + " " + customerProductPrice.getProduct().getProductName());
        }
        }
}

