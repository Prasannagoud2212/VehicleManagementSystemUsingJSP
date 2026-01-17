package com.codegnan.dao;

import java.util.List;
import com.codegnan.model.Vehicle;

public interface VehicleDao {

    List<Vehicle> findAll();

    Vehicle findById(int vehicleId);

    void save(Vehicle vehicle);

    void update(Vehicle vehicle);

    void delete(int vehicleId);
}