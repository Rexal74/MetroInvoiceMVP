package dao;

import models.Customer;
import models.Invoice;

import config.DatabaseConnection;
import models.InvoiceLineItem;
import models.Store;

import java.sql.*;
import java.util.List;

public class InvoiceDAO {

    private CustomerDAO customerDao = new CustomerDAO();
    private StoreDAO storeDao = new StoreDAO();
    private InvoiceLineItemDAO lineItemDao = new InvoiceLineItemDAO();


    public void saveInvoice(Connection conn, Invoice invoice) throws SQLException {

        if (conn == null || conn.isClosed()) {
            System.out.println("🚨 CRITICAL: Connection is ALREADY CLOSED before executing saveInvoice!");
        } else {
            System.out.println("✅ Connection is open and active right before statement creation.");
        }

        String insert = "INSERT INTO invoices(invoice_id, customer_id, store_id, invoice_date, " +
                "total_amount, total_tax) VALUES(?, ?, ?, ?, ?, ?)";

        try(PreparedStatement pstmt = conn.prepareStatement(insert)){

            pstmt.setString(1, invoice.getInvoiceId());
            pstmt.setString(2, invoice.getCustomer().getCustomerId());
            pstmt.setInt(3, invoice.getStore().getStoreId());
            pstmt.setObject(4, invoice.getInvoiceDate());
            pstmt.setBigDecimal(5, invoice.getTotalAmount());
            pstmt.setBigDecimal(6, invoice.getTotalTax());

            int affectedRows = pstmt.executeUpdate();

            if(affectedRows > 0){
                System.out.println("Invoice successfully saved with Id: " + invoice.getInvoiceId());
            }
        }

    }

    public Invoice getInvoiceById(String invoiceId) {
        String query = "SELECT * FROM invoices WHERE invoice_id = ?";
        Invoice invoice = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, invoiceId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                // 1. Fetch the nested parent objects (Customer and Store)
                Customer customer = customerDao.getCustomerById(rs.getString("customer_id"));
                Store store = storeDao.getStoreById(rs.getInt("store_id"));

                // 2. Build the master Invoice object
                invoice = new Invoice(
                        rs.getString("invoice_id"),
                        customer,
                        store,
                        rs.getTimestamp("invoice_date").toLocalDateTime(),
                        rs.getBigDecimal("total_amount"),
                        rs.getBigDecimal("total_tax")
                );

                // 3. Fetch all the line items and attach them to the invoice list
                List<InvoiceLineItem> items = lineItemDao.getLineItemsByInvoiceId(invoiceId);
                invoice.setLineItems(items);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching invoice: " + e.getMessage());
        }

        return invoice;
    }
}
