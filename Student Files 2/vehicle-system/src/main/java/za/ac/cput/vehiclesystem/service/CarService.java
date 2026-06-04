package za.ac.cput.vehiclesystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.vehiclesystem.domain.Car;
import za.ac.cput.vehiclesystem.repository.CarRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CarService implements ICarService {

    private final CarRepository carRepository;

    @Autowired
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car create(Car car) {
        if (car == null) return null;
        return carRepository.save(car);
    }

    @Override
    public Optional<Car> read(String vehicleId) {
        if (vehicleId == null || vehicleId.trim().isEmpty()) return Optional.empty();
        return carRepository.findById(vehicleId);
    }

    @Override
    public Car update(Car car) {
        if (car == null) return null;
        if (!carRepository.existsById(car.getVehicleId())) return null;
        return carRepository.save(car);
    }

    @Override
    public void delete(String vehicleId) {
        if (vehicleId == null || vehicleId.trim().isEmpty()) return;
        carRepository.deleteById(vehicleId);
    }

    @Override
    public List<Car> getAll() {
        return carRepository.findAll();
    }

    @Override
    public List<Car> findByNumberOfDoors(int numberOfDoors) {
        return carRepository.findByNumberOfDoors(numberOfDoors);
    }

    @Override
    public List<Car> findByModel(String model) {
        if (model == null || model.trim().isEmpty()) return List.of();
        return carRepository.findByModel(model);
    }

    @Override
    public List<Car> findByAgentId(String agentId) {
        if (agentId == null || agentId.trim().isEmpty()) return List.of();
        return carRepository.findByAgentAgentId(agentId);
    }

}