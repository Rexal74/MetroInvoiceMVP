package dao;

import config.DatabaseConnection;
import models.CorporateCustomer;
import models.Customer;
import models.IndividualCustomer;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class CustomerDAO {

    public void saveCustomer(Customer customer){

    String insertBaseSql = "INSERT INTO customers(customer_id, customer_type, email, full_address, is_invoice_registered) VALUES (?, ?, ?, ?, ?)";
    String insertCorpSql = "INSERT INTO corporate_tax_info(customer_id, company_name, vkn, tax_office) VALUES (?, ?, ?, ?)";
    String insertIndSql = "INSERT INTO individual_tax_info(customer_id, first_name, last_name, tckn) VALUES (?, ?, ?, ?)";

    try(Connection conn = DatabaseConnection.getConnection()){
        conn.setAutoCommit(false);

        try{

            try(PreparedStatement baseStmt = conn.prepareStatement(insertBaseSql)){
                baseStmt.setObject(1, customer.getCustomerId());

                String type = (customer instanceof CorporateCustomer) ? "CORPORATE" : "INDIVIDUAL";
                baseStmt.setString(2,type);
                baseStmt.setString(3, customer.getEmail());
                baseStmt.setString(4, customer.getFullAddress());
                baseStmt.setBoolean(5, customer.isInvoiceRegistered());

                baseStmt.executeUpdate();
            }

            if(customer instanceof CorporateCustomer) {
                CorporateCustomer corp = (CorporateCustomer) customer;
                try(PreparedStatement corpStmt = conn.prepareStatement(insertCorpSql)){

                corpStmt.setObject(1, corp.getCustomerId());
                corpStmt.setString(2, corp.getCompanyName());
                corpStmt.setString(3, corp.getTaxId());
                corpStmt.setString(4, corp.getTaxOffice());

                corpStmt.executeUpdate();
                }
            } else if(customer instanceof IndividualCustomer){
                IndividualCustomer ind = (IndividualCustomer) customer;
                try(PreparedStatement indStmt = conn.prepareStatement(insertIndSql)){

                    indStmt.setObject(1, ind.getCustomerId());
                    indStmt.setString(2, ind.getFirstName());
                    indStmt.setString(3, ind.getLastName());
                    indStmt.setString(4, ind.getTckn());

                    indStmt.executeUpdate();
                }
            }

            conn.commit();
            System.out.println("Customer saved with Zero NULLs! ");
        }catch (SQLException e){
            System.err.println("Transaction failed! Rolling back data... ");
            conn.rollback();
            e.printStackTrace();
        } finally {
            conn.setAutoCommit(true);
        }
    }catch(SQLException e) {
        e.printStackTrace();
    }
    }

    public Customer getCustomerById(String customerId){
        String select = "SELECT c.*, corp.company_name, corp.vkn, corp.tax_office, " +
                "ind.first_name, ind.last_name, ind.tckn " +
                "FROM customers c " +
                "LEFT JOIN corporate_tax_info corp ON c.customer_id = corp.customer_id " +
                "LEFT JOIN individual_tax_info ind ON c.customer_id = ind.customer_id " +
                "WHERE c.customer_id = ?";
        Customer customer = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(select)){

            pstmt.setString(1, customerId);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){

                    String type = rs.getString("customer_type").toLowerCase();

                    if(type.equals("corporate")){
                       customer = new CorporateCustomer(
                               rs.getString("customer_id"),
                               rs.getString("customer_type"),
                               rs.getString("full_address"),
                               rs.getString("email"),
                               rs.getBoolean("is_invoice_registered"),
                               rs.getString("company_name"),
                               rs.getString("tax_office"),
                               rs.getString("vkn")
                       );
                    } else if(type.equals("individual")){
                        customer = new IndividualCustomer(
                                rs.getString("customer_id"),
                                rs.getString("customer_type"),
                                rs.getString("full_address"),
                                rs.getString("email"),
                                rs.getBoolean("is_invoice_registered"),
                                rs.getString("first_name"),
                                rs.getString("last_name"),
                                rs.getString("tckn")
                        );
                    }

                }
            }

        }catch(SQLException e){
            System.out.println("Couldn't retrieve customer product price data: " + e.getMessage());
        }

        return customer;
    }
}
