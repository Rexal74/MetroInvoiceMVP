package dao;

import config.DatabaseConnection;
import models.Store;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;

public class StoreDAO {

    public void saveStore(Store store){
        String insert = "INSERT INTO stores (store_name) VALUES (?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insert, Statement.RETURN_GENERATED_KEYS)){
            pstmt.setString(1,store.getStoreName());

            int affectedRows = pstmt.executeUpdate();

            if(affectedRows > 0 ) {
                try(ResultSet generatedKeys = pstmt.getGeneratedKeys()){
                    if(generatedKeys.next()){
                        store.setStoreId(generatedKeys.getInt(1));
                        System.out.println("Store saved successfully with DB with id " + store.getStoreId());
                    }
                }
            }
        } catch(SQLException e){
            System.out.println("Error saving store: " + e.getMessage());
        }

    }

    public Store getStoreById( int id ){
        String select = "SELECT * FROM stores WHERE store_id = ?";
        Store store = null;

        try(Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(select)){

            pstmt.setInt(1, id);

            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){

                    store = new Store(
                            rs.getInt("store_id"),
                            rs.getString("store_name")
                    );
                }
            }
        } catch(SQLException e){
            System.out.println("Error retrieving store: " + e.getMessage());
        }
        return store;
    }
}
