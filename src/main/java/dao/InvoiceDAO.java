package dao;

import models.Invoice;

import config.DatabaseConnection;

import java.sql.*;

public class InvoiceDAO {

    public void saveInvoice(Invoice invoice){

        String insert = "INSERT INTO invoice_items(invoice_id, customer_id, store_id, invoice_date, " +
                        "total_amount, total_tax) VALUES(?, ?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insert)){

            pstmt.setString(1, invoice.getInvoiceId());
            pstmt.setString(2, invoice.getCustomer().getCustomerId());
            pstmt.setInt(3, invoice.getStore().getStoreId());
            pstmt.setObject(4, invoice.getInvoiceDate());
            pstmt.setBigDecimal(5, invoice.getTotalAmount());
            pstmt.setBigDecimal(6, invoice.getTotalAmount());

            int affectedRows = pstmt.executeUpdate();

            if(affectedRows > 0){
                System.out.println("Invoice successfully saved with Id: " + invoice.getInvoiceId());
            }
        } catch(SQLException e){
            System.out.println("Couldn't save invoice: " + e.getMessage());
        }
    }

    public Invoice getInvoiceById(String invoiceId){

    }
}
