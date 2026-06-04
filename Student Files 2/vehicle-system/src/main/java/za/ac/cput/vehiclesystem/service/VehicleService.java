package za.ac.cput.vehiclesystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.vehiclesystem.domain.Vehicle;
import za.ac.cput.vehiclesystem.repository.VehicleRepository;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService implements IVehicleService {

    private final VehicleRepository vehicleRepository;

    @Autowired
    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public Vehicle create(Vehicle vehicle) {
        if (vehicle == null) return null;
        return vehicleRepository.save(vehicle);
    }

    @Override
    public Optional<Vehicle> read(String vehicleId) {
        if (vehicleId == null || vehicleId.trim().isEmpty()) return Optional.empty();
        return vehicleRepository.findById(vehicleId);
    }

    @Override
    public Vehicle update(Vehicle vehicle) {
        if (vehicle == null) return null;
        if (!vehicleRepository.existsById(vehicle.getVehicleId())) return null;
        return vehicleRepository.save(vehicle);
    }

    @Override
    public void delete(String vehicleId) {
        if (vehicleId == null || vehicleId.trim().isEmpty()) return;
        vehicleRepository.deleteById(vehicleId);
    }

    @Override
    public List<Vehicle> getAll() {
        return vehicleRepository.findAll();
    }

    @Override
    public List<Vehicle> findByModel(String model) {
        if (model == null || model.trim().isEmpty()) return List.of();
        return vehicleRepository.findByModel(model);
    }

    @Override
    public List<Vehicle> findByAgentId(String agentId) {
        if (agentId == null || agentId.trim().isEmpty()) return List.of();
        return vehicleRepository.findByAgentAgentId(agentId);
    }

    @Override
    public List<Vehicle> findByPriceLessThanEqual(double price) {
        return vehicleRepository.findByPriceLessThanEqual(price);
    }

    @Override
    public List<Vehicle> findByPriceGreaterThanEqual(double price) {
        return vehicleRepository.findByPriceGreaterThanEqual(price);
    }

}