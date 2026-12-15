package com.whatchamacallitwharf.dao;

import com.whatchamacallitwharf.model.Vessel;
import com.whatchamacallitwharf.resources.config.Database;
import com.whatchamacallitwharf.exception.DataAccessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.Objects;

public class VesselDaoImpl implements VesselDao {

    @Override 
    public void addVessel(Vessel vessel) {
        Objects.requireNonNull(vessel, "vessel cannot be null");  // second guard, DAO layer still protects itself with a null guard as a safety net.
        String insertSQL = "INSERT INTO vessel (sku, vessel_name, price, vessel_type, material, primary_color, primary_pattern, capacity, dish_washer_safe) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(insertSQL);) {
            String sku = nullIfBlank(vessel.getSku());
            if (sku == null) {
                ps.setNull(1, Types.VARCHAR);
            } else {
                ps.setString(1, sku);
            }
             ps.setString(2, vessel.getName());  
             ps.setDouble(3, vessel.getPrice());  
             ps.setString(4, vessel.getType());
             ps.setString(5, vessel.getMaterial());
             ps.setString(6, vessel.getColor());
             ps.setString(7, vessel.getPattern());
             ps.setInt(8, vessel.getCapacity());
             ps.setBoolean(9, vessel.getDishwasherSafe());
             ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("addVessel failed for " + vessel.getName(), e);
        }
    }

    @Override 
    public List<Vessel> getAllVessels() {
        List<Vessel> vessels = new ArrayList<>();
        try(Connection conn = Database.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT id, sku, vessel_name, price, vessel_type, material, primary_color, primary_pattern, capacity, dish_washer_safe FROM vessel");) {
            while (rs.next()) {
                Vessel vessel = new Vessel( rs.getInt("id"),
                                            rs.getString("sku"),
                                            rs.getString("vessel_name"),
                                            rs.getDouble("price"),
                                            rs.getString("vessel_type"),
                                            rs.getString("material"),
                                            rs.getString("primary_color"),
                                            rs.getString("primary_pattern"),
                                            rs.getInt("capacity"),
                                            rs.getBoolean("dish_washer_safe"));
                vessels.add(vessel);
            }
        } catch (SQLException e) {
            throw new DataAccessException("getAllVessels failed", e);
        }
        return vessels;
    }

    @Override
    public Optional<Vessel> getVesselById(int id) {

        String selectSQL = "SELECT id, sku, vessel_name, price, vessel_type, material, primary_color, primary_pattern, capacity, dish_washer_safe FROM vessel WHERE id = ?";
        try(Connection conn = Database.getConnection();
            PreparedStatement ps = conn.prepareStatement(selectSQL);) {
                ps.setInt(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        Vessel vessel = new Vessel( rs.getInt("id"),
                                            rs.getString("sku"),
                                            rs.getString("vessel_name"),
                                            rs.getDouble("price"),
                                            rs.getString("vessel_type"),
                                            rs.getString("material"),
                                            rs.getString("primary_color"),
                                            rs.getString("primary_pattern"),
                                            rs.getInt("capacity"),
                                            rs.getBoolean("dish_washer_safe"));
                        return Optional.of(vessel);
                    }
                }
        } catch (SQLException e) {
            throw new DataAccessException("getVesselById failed for " + id, e);
        }
        return Optional.empty();
    }

    private String nullIfBlank(String value) {
        if (value == null) return null;
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
