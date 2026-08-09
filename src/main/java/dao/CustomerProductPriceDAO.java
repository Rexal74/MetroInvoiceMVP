package dao;
import models.*;


import config.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class CustomerProductPriceDAO{
    ProductDAO productDao = new ProductDAO();
    CustomerDAO customerDao = new CustomerDAO();
    StoreDAO storeDao = new StoreDAO();
    ProductCategoryDAO productCategoryDao = new ProductCategoryDAO();

    public void saveCustomerProductPrice(CustomerProductPrice customerProductPrice){

    String insert = "INSERT INTO cust_product_prices(product_id, customer_id,  store_id, valid_from, valid_to, " +
            "cust_unit_price, product_category, total_selling_price, updated_date) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?)";

    try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(insert)){

        pstmt.setString(1, customerProductPrice.getProduct().getProductId());
        pstmt.setString(2, customerProductPrice.getCustomer().getCustomerId());
        pstmt.setInt(3, customerProductPrice.getStore().getStoreId());
        pstmt.setObject(4, customerProductPrice.getValidFrom());
        pstmt.setObject(5, customerProductPrice.getValidTo());
        pstmt.setBigDecimal(6, customerProductPrice.getCustomerUnitPrice());
        pstmt.setInt(7, customerProductPrice.getProductCategory().getCategoryId());
        pstmt.setBigDecimal(8, customerProductPrice.getTotalSellingPrice());
        pstmt.setObject(9, customerProductPrice.getUpdatedDate());

        int affectedRows = pstmt.executeUpdate();
        if(affectedRows > 0){
            System.out.println("Customer product price for customer with id: "
                    + customerProductPrice.getCustomer().getCustomerId()
                    + " and product with id: "
                    + customerProductPrice.getProduct().getProductId()
                    + " has been saved");
        }
    } catch(SQLException e){
        System.out.println("Couldn't save customer product price: " + e.getMessage());
    }
    }

    public CustomerProductPrice getCustomerProductPriceById(String productId, String customerId, Integer storeId){
        String select = "SELECT * FROM cust_product_prices WHERE product_id = ? AND customer_id = ? AND store_id = ?";
        CustomerProductPrice customerProductPrice = null;

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(select)){
            pstmt.setString(1, productId);
            pstmt.setString(2, customerId);
            pstmt.setInt(3, storeId);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){
                    Product product = productDao.getProductById(productId);
                    Customer customer = customerDao.getCustomerById(customerId);
                    Store store = storeDao.getStoreById(storeId);
                    ProductCategory productCategory = productCategoryDao.getCategoryById(
                                                                         rs.getInt("product_category"));

                    customerProductPrice = new CustomerProductPrice(
                            product,
                            customer,
                            store,
                            rs.getObject("valid_from", java.time.LocalDate.class),
                            rs.getObject("valid_to", java.time.LocalDate.class),
                            rs.getBigDecimal("cust_unit_price"),
                            productCategory,
                            rs.getBigDecimal("total_selling_price"),
                            rs.getTimestamp("updated_date")
                    );
                }
            }

        } catch(SQLException e){
            System.out.println("Couldn't retrieve Customer Product price: " + e.getMessage());
        }

        return customerProductPrice;
    }

}
