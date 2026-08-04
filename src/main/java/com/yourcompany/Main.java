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

        LocalDate today = LocalDate.now();
        java.sql.Timestamp now = java.sql.Timestamp.valueOf(LocalDateTime.now());

        Product product = productDao.getProductById("333adb89-241e-4210-99b5-0bdaa0a786e3");
        Store store = storeDao.getStoreById(1);

        ProductStock productStock = new ProductStock(product, store, today, today.plusMonths(12),
                BigDecimal.valueOf(100), BigDecimal.valueOf(100), now);

        productStockDao.saveProductStock(productStock);
        }
    }
