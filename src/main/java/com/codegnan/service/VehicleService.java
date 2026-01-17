package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Vehicle;

public interface VehicleService {

    List<Vehicle> getAllVehicles();

    Vehicle getVehicle(int vehicleId);

    void addVehicle(Vehicle vehicle);

    void updateVehicle(Vehicle vehicle);

    void deleteVehicle(int vehicleId);
}