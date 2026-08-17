package com.yourcompany;

import config.DatabaseConnection;
import dao.*;
import dto.CartItem;
import models.*;
import services.*;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // 1. Initialize ALL DAOs
    private static final StoreDAO storeDao = new StoreDAO();
    private static final ProductCategoryDAO categoryDao = new ProductCategoryDAO();
    private static final ProductDAO productDao = new ProductDAO();
    private static final CustomerDAO customerDao = new CustomerDAO();
    private static final ProductStockDAO stockDao = new ProductStockDAO();
    private static final ProductPriceDAO priceDao = new ProductPriceDAO();
    private static final CustomerProductPriceDAO custPriceDao = new CustomerProductPriceDAO();
    private static final InvoiceDAO invoiceDao = new InvoiceDAO();
    private static final InvoiceLineItemDAO lineItemDao = new InvoiceLineItemDAO();

    // 2. Initialize ALL Services
    private static final ValidationService validationService = new ValidationService();
    private static final StandardTaxCalculator taxCalculator = new StandardTaxCalculator();
    private static final PricingService pricingService = new PricingService(custPriceDao, priceDao);
    private static final InventoryService inventoryService = new InventoryService(stockDao, productDao);
    private static final InvoiceService invoiceService = new InvoiceService(
            invoiceDao, lineItemDao, storeDao, customerDao,
            validationService, inventoryService, pricingService, taxCalculator
    );

    // RAM Cache (So we don't have to type UUIDs manually in the console)
    private static Store testStore;
    private static Customer testCustomer;
    private static Product testProduct;
    private static String lastInvoiceId = null;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("🚀 METRO INVOICE MVP - TERMINAL OS");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\n--- SELECT YOUR ROLE ---");
            System.out.println("1. 👷 Warehouse Worker (Manage Data & Stock)");
            System.out.println("2. 🛒 Cashier (Process Checkout)");
            System.out.println("3. 👔 Store Manager (Lookup Invoices)");
            System.out.println("4. ❌ Exit System");
            System.out.print("Login as: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    warehouseMenu(scanner);
                    break;
                case "2":
                    cashierMenu(scanner);
                    break;
                case "3":
                    managerMenu(scanner);
                    break;
                case "4":
                    System.out.println("Shutting down... Great work today, bro!");
                    running = false;
                    break;
                default:
                    System.out.println("❌ Invalid option.");
            }
        }
        scanner.close();
    }

    // ==========================================
    // ROLE 1: WAREHOUSE WORKER
    // ==========================================
    private static void warehouseMenu(Scanner scanner) {
        System.out.println("\n--- 👷 WAREHOUSE TERMINAL ---");
        System.out.println("1. Bootstrap Initial Data (Store, Product, Customer)");
        System.out.println("2. Receive Delivery Truck (Add Stock)");
        System.out.print("Action: ");
        String choice = scanner.nextLine();

        if (choice.equals("1")) {
            seedTestData();
        } else if (choice.equals("2")) {
            if (testProduct == null) {
                System.out.println("⚠️ Please Bootstrap Data first!");
                return;
            }
            System.out.print("How many bundles are on the truck? ");
            String qtyStr = scanner.nextLine();

            // WAREHOUSE ORCHESTRATOR: Handles the transaction for deliveries!
            try (Connection conn = DatabaseConnection.getConnection()) {
                conn.setAutoCommit(false);
                inventoryService.addStock(testProduct.getProductId(), testStore.getStoreId(), new BigDecimal(qtyStr));
                conn.commit();
                System.out.println("✅ Delivery processed safely.");
            } catch (SQLException e) {
                System.out.println("❌ Delivery failed. Truck sent back.");
                e.printStackTrace();
            }
        }
    }

    // ==========================================
    // ROLE 2: CASHIER
    // ==========================================
    private static void cashierMenu(Scanner scanner) {
        if (testStore == null || testCustomer == null || testProduct == null) {
            System.out.println("⚠️ ERROR: No products in the system. Tell Warehouse to Bootstrap Data!");
            return;
        }

        System.out.println("\n--- 🛒 CASHIER TERMINAL ---");
        System.out.println("Customer: " + testCustomer.getEmail());
        System.out.println("Scanning item: " + testProduct.getProductName());
        System.out.print("Enter quantity to purchase: ");
        String qtyStr = scanner.nextLine();

        try {
            List<CartItem> cart = new ArrayList<>();
            cart.add(new CartItem(testProduct, new BigDecimal(qtyStr)));

            Invoice finalizedInvoice = invoiceService.processCheckout(testCustomer.getCustomerId(), testStore.getStoreId(), cart);
            lastInvoiceId = finalizedInvoice.getInvoiceId(); // Cache it for the manager!

            System.out.println("\n================ RECEIPT ================");
            System.out.println("Invoice ID: " + finalizedInvoice.getInvoiceId());
            System.out.println("Total Tax: $" + finalizedInvoice.getTotalTax());
            System.out.println("Grand Total: $" + finalizedInvoice.getTotalAmount());
            System.out.println("=========================================\n");

        } catch (Exception e) {
            System.out.println("❌ Checkout Failed! Database rolled back.");
            System.out.println("Reason: " + e.getMessage());
        }
    }

    // ==========================================
    // ROLE 3: MANAGER
    // ==========================================
    private static void managerMenu(Scanner scanner) {
        System.out.println("\n--- 👔 MANAGER TERMINAL ---");
        if (lastInvoiceId == null) {
            System.out.println("⚠️ No invoices have been generated this session.");
            return;
        }

        System.out.println("Fetching details for last transaction (ID: " + lastInvoiceId + ")");
        Invoice invoice = invoiceDao.getInvoiceById(lastInvoiceId);

        if (invoice != null) {
            System.out.println("🧾 INVOICE FOUND!");
            System.out.println("Date: " + invoice.getInvoiceDate());
            System.out.println("Customer ID: " + invoice.getCustomer().getCustomerId());
            System.out.println("Items purchased: " + invoice.getLineItems().size());
        } else {
            System.out.println("❌ Could not find invoice in database.");
        }
    }

    // ==========================================
    // HELPER: SEED DATA
    // ==========================================

    private static void seedTestData() {
        System.out.println("\n[SYSTEM] Seeding Database...");
        try {
            //testStore = new Store("Merter");
            //storeDao.saveStore(testStore);

            testStore = storeDao.getStoreById(3);

            //ProductCategory can = new ProductCategory("CANNED GOODS", 0.01, true);
            //categoryDao.saveCategory(can);

            ProductCategory toys = categoryDao.getCategoryById(5);

            testProduct = new Product("Lego Batman", toys, "53866338352",
                    BigDecimal.ONE, BigDecimal.ONE, null);
            productDao.saveProduct(testProduct);

            ProductPrice price = new ProductPrice(testProduct, testStore, LocalDate.now(), null,
                    new BigDecimal("1200.00"), toys, new BigDecimal("1200.00"));
            priceDao.saveProductPrice(price);

            ProductStock stock = new ProductStock(testProduct, testStore, LocalDate.now(), null,
                    new BigDecimal("100"), new BigDecimal("100"), null);

            // Use the DAO directly to seed the initial stock without needing a full transaction block
            try(Connection conn = DatabaseConnection.getConnection()) {
                stockDao.saveProductStock(stock); // Note: Make sure saveProductStock doesn't require conn parameter, or update it if it does!
            }

            //testCustomer = new IndividualCustomer("INDIVIDUAL", "123 Akaretler, Besiktas", "taybul@gmail.com",
              //      true, "Taylan", "Bulut", "46231341041");
            //customerDao.saveCustomer(testCustomer);

            testCustomer = customerDao.getCustomerById("a347a6f1-8b70-487e-b639-931da17ede74");

            System.out.println("✅ Data Seeded Successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error seeding data: " + e.getMessage());
        }
    }

}