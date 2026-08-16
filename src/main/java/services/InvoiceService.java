package services;

// Database Configuration
import config.DatabaseConnection;

// DAOs
import dao.CustomerDAO;
import dao.InvoiceDAO;
import dao.InvoiceLineItemDAO;
import dao.StoreDAO;

// DTOs
import dto.CartItem;

// Models
import models.Customer;
import models.Invoice;
import models.InvoiceLineItem;
import models.Product;
import models.Store;

// Standard Java Libraries
import java.math.BigDecimal;
import java.sql.Connection;
import java.util.List;
import java.util.UUID;

public class InvoiceService {

    private final InvoiceDAO invoiceDao;
    private final InvoiceLineItemDAO invoiceLineItemDao;
    private final CustomerDAO customerDao;
    private final StoreDAO storeDao;
    private final ValidationService validationService;
    private final InventoryService inventoryService;
    private final PricingService pricingService;
    private final StandardTaxCalculator taxCalculator;

    public InvoiceService(InvoiceDAO invoiceDao, InvoiceLineItemDAO invoiceLineItemDao, StoreDAO storeDao,
                          CustomerDAO customerDao, ValidationService validationService,
                          InventoryService inventoryService, PricingService pricingService,
                          StandardTaxCalculator taxCalculator) {

        this.invoiceDao = invoiceDao;
        this.invoiceLineItemDao = invoiceLineItemDao;
        this.customerDao = customerDao;
        this.storeDao = storeDao;
        this.validationService = validationService;
        this.inventoryService = inventoryService;
        this.pricingService = pricingService;
        this.taxCalculator = taxCalculator;
    }


    public Invoice processCheckout(String customerId, Integer storeId, List<CartItem> items) throws Exception {

        System.out.println("🛒 Starting checkout for Customer ID: " + customerId);

        Customer customer = customerDao.getCustomerById(customerId);
        Store store = storeDao.getStoreById(storeId);

        if(customer == null) {
            throw new IllegalArgumentException("❌ CHECKOUT FAILED: Customer " + customerId + " does not exist.");
        }
        if(store == null) {
            throw new IllegalArgumentException("❌ CHECKOUT FAILED: Store " + storeId + " does not exist.");
        }

        Connection conn = null;

        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            Invoice masterInvoice = new Invoice();
            masterInvoice.setInvoiceId(UUID.randomUUID().toString());
            masterInvoice.setCustomer(customer);
            masterInvoice.setStore(store);

            BigDecimal grandTotal = BigDecimal.ZERO;
            BigDecimal totalTax = BigDecimal.ZERO;

            for(CartItem item : items) {
                Product product = item.getProduct();
                BigDecimal quantity = item.getQuantity();

                inventoryService.verifyStock(product.getProductId(), store.getStoreId(), quantity);

                BigDecimal unitPrice = pricingService.ResolveProductPrice(product.getProductId(),
                        customer.getCustomerId(), store.getStoreId());

                BigDecimal unitTax = taxCalculator.calculateTax(unitPrice, product.getTaxCategory().getTaxRate());

                BigDecimal totalLineTax = unitTax.multiply(quantity);
                BigDecimal lineTotal = unitPrice.add(unitTax).multiply(quantity);

                InvoiceLineItem finishedItem = new InvoiceLineItem();
                finishedItem.setInvoiceId(masterInvoice.getInvoiceId());
                finishedItem.setProduct(product);
                finishedItem.setQuantity(quantity);
                finishedItem.setUnitPrice(unitPrice);
                finishedItem.setTaxRate(product.getTaxCategory().getTaxRate());

                finishedItem.setTaxAmount(totalLineTax);
                finishedItem.setTotalPrice(lineTotal);

                masterInvoice.addLineItem(finishedItem);

                grandTotal = grandTotal.add(lineTotal);
                totalTax = totalTax.add(totalLineTax);
            }

            masterInvoice.setTotalAmount(grandTotal);
            masterInvoice.setTotalTax(totalTax);

            System.out.println("💾 Saving Master Invoice to Database...");
            invoiceDao.saveInvoice(masterInvoice, conn);

            for (InvoiceLineItem item : masterInvoice.getLineItems()) {
                invoiceLineItemDao.saveInvoiceLineItem(item, conn);
            }

            System.out.println("📦 Deducting physical stock...");
            for (CartItem item : items) {
                inventoryService.deductStock(item.getProduct().getProductId(), storeId, item.getQuantity(), conn);
            }

            conn.commit();
            System.out.println("✅ CHECKOUT COMPLETE! Master Invoice Generated: " + masterInvoice.getInvoiceId());

            return masterInvoice;

        } catch (Exception e) {
            if (conn != null) {
                System.out.println("⚠️ ERROR during checkout! Rolling back database to prevent corruption...");
                conn.rollback();
            }
            throw e;

        } finally {
            if (conn != null) {
                conn.setAutoCommit(true); // Reset default behavior
                conn.close();
            }
        }
    }
}