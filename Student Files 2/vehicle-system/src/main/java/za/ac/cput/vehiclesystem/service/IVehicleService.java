package za.ac.cput.vehiclesystem.service;

import za.ac.cput.vehiclesystem.domain.Vehicle;

import java.util.List;
import java.util.Optional;

public interface IVehicleService {

    Vehicle create(Vehicle vehicle);
    Optional<Vehicle> read(String vehicleId);
    Vehicle update(Vehicle vehicle);
    void delete(String vehicleId);
    List<Vehicle> getAll();


    List<Vehicle> findByModel(String model);
    List<Vehicle> findByAgentId(String agentId);
    List<Vehicle> findByPriceLessThanEqual(double price);
    List<Vehicle> findByPriceGreaterThanEqual(double price);

}