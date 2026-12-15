package com.whatchamacallitwharf.resources.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import com.whatchamacallitwharf.exception.DataAccessException;
import java.sql.Statement;

public final class Database {
    
    private static final String URL = "jdbc:h2:file:./target/h2db/carafe;AUTO_SERVER=TRUE";
    private static final String USER = "sa";
    private static final String PASS = "";

    private Database() {}

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            throw new DataAccessException("Database connection failed", e);
        }
    }

    // whatchamacallitwharf is for learning and demonstrations
    // demo mode: table is recreated on every launch
    public static void initializeDatabase() {
        String dropSQL = "DROP TABLE IF EXISTS vessel";
        String createSQL = ""
                + "CREATE TABLE vessel ("
                + "id INT AUTO_INCREMENT PRIMARY KEY, "
                + "sku VARCHAR(100), "
                + "vessel_name VARCHAR(100) NOT NULL, "
                + "price DOUBLE NOT NULL CHECK (price >= 0), "
                + "vessel_type VARCHAR(100) NOT NULL, "
                + "material VARCHAR(100) NOT NULL, "
                + "primary_color VARCHAR(100) NOT NULL, "
                + "primary_pattern VARCHAR(100) NOT NULL, "
                + "capacity INT NOT NULL CHECK (capacity > 0), "
                + "dish_washer_safe BOOLEAN NOT NULL DEFAULT FALSE"
                + ")";

        try (Connection conn = getConnection();
            Statement st = conn.createStatement()) {
            st.execute(dropSQL);
            st.execute(createSQL);
        } catch (SQLException e) {
            throw new DataAccessException("Database Bootstrap failed", e);
        }
    }
}



// 1. Database Connection
// (or db.js, connection.pool, etc.)