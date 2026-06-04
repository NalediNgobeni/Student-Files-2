package za.ac.cput.vehiclesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.vehiclesystem.domain.Vehicle;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, String> {


    List<Vehicle> findByModel(String model);


    List<Vehicle> findByAgentAgentId(String agentId);


    List<Vehicle> findByPriceLessThanEqual(double price);

    List<Vehicle> findByPriceGreaterThanEqual(double price);

}