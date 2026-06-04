package za.ac.cput.vehiclesystem.service;

import za.ac.cput.vehiclesystem.domain.Car;

import java.util.List;
import java.util.Optional;

public interface ICarService {

    Car create(Car car);
    Optional<Car> read(String vehicleId);
    Car update(Car car);
    void delete(String vehicleId);
    List<Car> getAll();


    List<Car> findByNumberOfDoors(int numberOfDoors);
    List<Car> findByModel(String model);
    List<Car> findByAgentId(String agentId);

}