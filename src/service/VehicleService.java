package service;

import config.DbConfig;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehicleService {

   
    // 1. Add vehicle
    public void addVehicle(int customerId, String numberPlate, String model) throws SQLException {

        String sql = "INSERT INTO vehicles (customer_id, number_plate, model) VALUES (?, ?, ?)";

        try(Connection conn = DbConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ps.setString(2, numberPlate);
            ps.setString(3, model);

            ps.executeUpdate();
            System.out.println("Vehicle added successfully!");
        }
    }


    // 2. Get vehicle id using number plate (used while creating invoice)
    public int getVehicleIdByNumber(String numberPlate) throws SQLException {

        String sql = "SELECT id FROM vehicles WHERE number_plate = ?";
        int vehicleId = 0;

        try(Connection conn = DbConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, numberPlate);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                vehicleId = rs.getInt("id");
            }
        }

        return vehicleId;
    }


    // 3. Get all vehicles of a customer (optional but useful)
    public List<String> getVehiclesOfCustomer(int customerId) throws SQLException {

        List<String> vehicles = new ArrayList<>();

        String sql = "SELECT number_plate, model FROM vehicles WHERE customer_id = ?";

        try(Connection conn = DbConfig.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                String vehicle = rs.getString("number_plate") + " (" + rs.getString("model") + ")";
                vehicles.add(vehicle);
            }
        }

        return vehicles;
    }
}
