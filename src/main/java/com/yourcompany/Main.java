package com.yourcompany;

import dao.*;
import models.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        // 1. Initialize all your DAOs
        CustomerDAO customerDao = new CustomerDAO();
        StoreDAO storeDao = new StoreDAO();
        ProductCategoryDAO productCategoryDao = new ProductCategoryDAO();
        ProductDAO productDao = new ProductDAO();
        ProductStockDAO productStockDao = new ProductStockDAO();
        ProductPriceDAO productPriceDao = new ProductPriceDAO();
        CustomerProductPriceDAO customerProductPriceDao = new CustomerProductPriceDAO();

        // Bring in our new Invoice DAOs!
        InvoiceDAO invoiceDao = new InvoiceDAO();
        InvoiceLineItemDAO lineItemDao = new InvoiceLineItemDAO();

        System.out.println("--- FETCHING BASE DATA ---");

        // 2. Fetch real data from your DB (Make sure these IDs exist in DBeaver!)
        Product product = productDao.getProductById("333adb89-241e-4210-99b5-0bdaa0a786e3");
        Store store = storeDao.getStoreById(1);
        ProductCategory productCategory = productCategoryDao.getCategoryById(1);
        Customer customer = customerDao.getCustomerById("ca2b720d-b404-47c8-a66c-8103cf2dc698");

        if (product == null || store == null || customer == null) {
            System.out.println("Error: Could not find base data. Check your IDs in DBeaver!");
            return;
        }

        System.out.println("--- SIMULATING CHECKOUT MATH ---");

        // 3. Simulate the Service Layer doing the math
        BigDecimal quantity = BigDecimal.valueOf(2); // Customer is buying 2 of this item
        BigDecimal unitSellingPrice = BigDecimal.valueOf(80);
        double taxRate = productCategory.getTaxRate();

        // Calculate totals for the line item
        BigDecimal taxAmount = unitSellingPrice.multiply(BigDecimal.valueOf(taxRate));
        BigDecimal priceWithTax = unitSellingPrice.add(taxAmount);
        BigDecimal lineTotal = priceWithTax.multiply(quantity);

        System.out.println("--- SAVING TO DATABASE ---");

        // 4. Create and Save the Master Invoice FIRST (The Parent)
        Invoice invoice = new Invoice(customer, store);
        invoice.setTotalAmount(lineTotal); // Total of the whole receipt
        invoice.setTotalTax(taxAmount.multiply(quantity)); // Total tax of the whole receipt

        invoiceDao.saveInvoice(invoice);

        // 5. Create and Save the Line Item SECOND (The Child)
        // Note: We pass "0" or null for the invoiceLineItemId because the database SERIAL will auto-generate it!
        InvoiceLineItem lineItem = new InvoiceLineItem(
                "0",
                invoice.getInvoiceId(),
                product,
                quantity,
                unitSellingPrice,
                taxRate,
                lineTotal
        );

        lineItemDao.saveInvoiceLineItem(lineItem);

        System.out.println("--- TESTING THE FETCH (OBJECT GRAPH REASSEMBLY) ---");

        // 6. Test your getInvoiceById method to see if it correctly pulls everything!
        Invoice fetchedInvoice = invoiceDao.getInvoiceById(invoice.getInvoiceId());

        if(fetchedInvoice != null) {
            System.out.println("✅ SUCCESS! INVOICE REASSEMBLED IN MEMORY:");
            System.out.println("Invoice ID: " + fetchedInvoice.getInvoiceId());
            // Testing Object Composition down the chain:
            System.out.println("Customer Contact: " + fetchedInvoice.getCustomer().getEmail());
            System.out.println("Store ID: " + fetchedInvoice.getStore().getStoreId());
            System.out.println("Total Line Items Attached: " + fetchedInvoice.getLineItems().size());
            System.out.println("Product in Line Item 1: " + fetchedInvoice.getLineItems().get(0).getProduct().getProductName());
            System.out.println("Total Invoice Amount: $" + fetchedInvoice.getTotalAmount());
        }
    }
}