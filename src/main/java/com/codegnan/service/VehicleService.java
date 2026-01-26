package com.codegnan.service;

import java.util.List;
import com.codegnan.model.Vehicle;

public interface VehicleService {

    void addVehicle(Vehicle vehicle);

    List<Vehicle> getAllVehicles();

    Vehicle getVehicle(int vehicleId);

    void updateVehicle(Vehicle vehicle);

    void deleteVehicle(int vehicleId);
}
