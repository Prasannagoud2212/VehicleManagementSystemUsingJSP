package com.codegnan.service;

import java.util.List;

import com.codegnan.dao.VehicleDao;
import com.codegnan.dao.VehicleDaoImpl;
import com.codegnan.model.Vehicle;

public class VehicleServiceImpl implements VehicleService {

    private VehicleDao dao = new VehicleDaoImpl();

    @Override
    public void addVehicle(Vehicle vehicle) {
        dao.save(vehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return dao.findAll();
    }

    @Override
    public Vehicle getVehicle(int vehicleId) {
        return dao.findById(vehicleId);
    }

    @Override
    public void updateVehicle(Vehicle vehicle) {
        dao.update(vehicle);
    }

    @Override
    public void deleteVehicle(int vehicleId) {
        dao.delete(vehicleId);
    }
}
