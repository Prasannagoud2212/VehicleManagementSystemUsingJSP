package com.codegnan.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.factories.ConnectionFactory;
import com.codegnan.model.Vehicle;

public class VehicleDaoImpl implements VehicleDao {

    @Override
    public List<Vehicle> findAll() {
        List<Vehicle> list = new ArrayList<>();
        String sql = "SELECT * FROM vehicle";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Vehicle(
                        rs.getInt("vehicle_id"),
                        rs.getString("vehicle_number"),
                        rs.getString("vehicle_type"),
                        rs.getString("model"),
                        rs.getString("owner_name"),
                        rs.getDouble("price")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Vehicle findById(int vehicleId) {
        String sql = "SELECT * FROM vehicle WHERE vehicle_id=?";
        Vehicle vehicle = null;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                vehicle = new Vehicle(
                        rs.getInt("vehicle_id"),
                        rs.getString("vehicle_number"),
                        rs.getString("vehicle_type"),
                        rs.getString("model"),
                        rs.getString("owner_name"),
                        rs.getDouble("price")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return vehicle;
    }

    @Override
    public void save(Vehicle vehicle) {
        String sql = "INSERT INTO vehicle(vehicle_number, vehicle_type, model, owner_name, price) VALUES(?,?,?,?,?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicle.getVehicleNumber());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(3, vehicle.getModel());
            ps.setString(4, vehicle.getOwnerName());
            ps.setDouble(5, vehicle.getPrice());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Vehicle vehicle) {
        String sql = "UPDATE vehicle SET vehicle_number=?, vehicle_type=?, model=?, owner_name=?, price=? WHERE vehicle_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehicle.getVehicleNumber());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(3, vehicle.getModel());
            ps.setString(4, vehicle.getOwnerName());
            ps.setDouble(5, vehicle.getPrice());
            ps.setInt(6, vehicle.getVehicleId());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int vehicleId) {
        String sql = "DELETE FROM vehicle WHERE vehicle_id=?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}