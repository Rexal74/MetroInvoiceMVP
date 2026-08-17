package dao;

import config.DatabaseConnection;
import models.InvoiceLineItem;
import models.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class
InvoiceLineItemDAO {


    public void saveInvoiceLineItem(Connection conn, InvoiceLineItem item) throws SQLException {
        String insert = "INSERT INTO invoice_items (invoice_id, product_id, quantity, unit_price, tax_rate, line_total, " +
                " tax_amount) VALUES (?, ?, ?, ?, ?, ?, ?)";


        try (PreparedStatement pstmt = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, item.getInvoiceId());
            pstmt.setString(2, item.getProduct().getProductId());
            pstmt.setBigDecimal(3, item.getQuantity());
            pstmt.setBigDecimal(4, item.getUnitPrice());
            pstmt.setDouble(5, item.getTaxRate());
            pstmt.setBigDecimal(6, item.getTotalPrice());
            pstmt.setBigDecimal(7, item.getTaxAmount());

            int affectedRows = pstmt.executeUpdate();

            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int newId = generatedKeys.getInt(1);
                        item.setInvoiceLineItemId(newId);
                        System.out.println("Line item saved successfully! Generated ID: " + newId);
                    }
                }
            }
        }

    }

    public List<InvoiceLineItem> getLineItemsByInvoiceId(String invoiceId) {
        List<InvoiceLineItem> items = new ArrayList<>();
        String query = "SELECT * FROM invoice_items WHERE invoice_id = ?";
        ProductDAO productDao = new ProductDAO();

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, invoiceId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Product product = productDao.getProductById(rs.getString("product_id"));

                InvoiceLineItem item = new InvoiceLineItem(
                        rs.getInt("invoice_item_id"),
                        rs.getString("invoice_id"),
                        product,
                        rs.getBigDecimal("quantity"),
                        rs.getBigDecimal("unit_price"),
                        rs.getDouble("tax_rate"),
                        rs.getBigDecimal("line_total"),
                        rs.getBigDecimal("tax_amount")
                );
                items.add(item);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching line items: " + e.getMessage());
        }
        return items;
    }

    public InvoiceLineItem getInvoiceLineItemById(String invoiceLineItemId) {
        String query = "SELECT * FROM invoice_items WHERE invoice_item_id = ?";
        InvoiceLineItem item = null;
        ProductDAO productDao = new ProductDAO();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, invoiceLineItemId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Product product = productDao.getProductById(rs.getString("product_id"));

                item = new InvoiceLineItem(
                        rs.getInt("invoice_item_id"),
                        rs.getString("invoice_id"),
                        product,
                        rs.getBigDecimal("quantity"),
                        rs.getBigDecimal("unit_price"),
                        rs.getDouble("tax_rate"),
                        rs.getBigDecimal("line_total"),
                        rs.getBigDecimal("tax_amount")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error fetching invoice line item: " + e.getMessage());
        }

        return item;
    }
}