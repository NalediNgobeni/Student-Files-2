package za.ac.cput.vehiclesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.vehiclesystem.domain.Car;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, String> {


    List<Car> findByNumberOfDoors(int numberOfDoors);


    List<Car> findByModel(String model);


    List<Car> findByAgentAgentId(String agentId);

}