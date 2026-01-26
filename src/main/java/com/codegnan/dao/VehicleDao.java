package com.codegnan.dao;

import java.util.List;
import com.codegnan.model.Vehicle;

public interface VehicleDao {

    void save(Vehicle vehicle);

    List<Vehicle> findAll();

    Vehicle findById(int vehicleId);

    void update(Vehicle vehicle);

    void delete(int vehicleId);
}
