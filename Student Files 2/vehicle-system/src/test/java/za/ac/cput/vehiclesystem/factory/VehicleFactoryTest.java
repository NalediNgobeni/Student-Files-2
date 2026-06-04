package za.ac.cput.vehiclesystem.factory;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.domain.Car;
import za.ac.cput.vehiclesystem.domain.Motorcycle;
import za.ac.cput.vehiclesystem.domain.Truck;

import static org.junit.jupiter.api.Assertions.*;

class VehicleFactoryTest {

    private Agent agent;

    @BeforeEach
    void setUp() {
        agent = AgentFactory.buildAgent("A001", "John", "Paul", "Smith",
                "john.smith@automail.com", "0712345678");
        assertNotNull(agent);
    }

    @Test
    void testBuildCar_Success() {
        Car car = VehicleFactory.buildCar("V001", "Toyota Corolla", 250000.00, agent, 4);
        assertNotNull(car);
        assertEquals("V001", car.getVehicleId());
        assertEquals("Toyota Corolla", car.getModel());
        assertEquals(250000.00, car.getPrice());
        assertEquals(4, car.getNumberOfDoors());
        assertEquals(agent, car.getAgent());
    }

    @Test
    void testBuildCar_NullAgent_ReturnsNull() {
        Car car = VehicleFactory.buildCar("V001", "Toyota Corolla", 250000.00, null, 4);
        assertNull(car);
    }

    @Test
    void testBuildCar_InvalidDoors_ReturnsNull() {
        Car car = VehicleFactory.buildCar("V001", "Toyota Corolla", 250000.00, agent, 0);
        assertNull(car);
    }

    @Test
    void testBuildCar_EmptyModel_ReturnsNull() {
        Car car = VehicleFactory.buildCar("V001", "", 250000.00, agent, 4);
        assertNull(car);
    }

    @Test
    void testBuildCar_NegativePrice_ReturnsNull() {
        Car car = VehicleFactory.buildCar("V001", "Toyota Corolla", -1000.00, agent, 4);
        assertNull(car);
    }



    @Test
    void testBuildTruck_Success() {
        Truck truck = VehicleFactory.buildTruck("V002", "Mercedes Actros", 1500000.00, agent, 20.5);
        assertNotNull(truck);
        assertEquals("V002", truck.getVehicleId());
        assertEquals(20.5, truck.getLoadCapacity());
    }

    @Test
    void testBuildTruck_NullAgent_ReturnsNull() {
        Truck truck = VehicleFactory.buildTruck("V002", "Mercedes Actros", 1500000.00, null, 20.5);
        assertNull(truck);
    }

    @Test
    void testBuildTruck_InvalidLoadCapacity_ReturnsNull() {
        Truck truck = VehicleFactory.buildTruck("V002", "Mercedes Actros", 1500000.00, agent, 0);
        assertNull(truck);
    }



    @Test
    void testBuildMotorcycle_Success() {
        Motorcycle motorcycle = VehicleFactory.buildMotorcycle("V003", "Honda CBR", 85000.00, agent, 600);
        assertNotNull(motorcycle);
        assertEquals("V003", motorcycle.getVehicleId());
        assertEquals(600, motorcycle.getEngineCapacity());
    }

    @Test
    void testBuildMotorcycle_NullAgent_ReturnsNull() {
        Motorcycle motorcycle = VehicleFactory.buildMotorcycle("V003", "Honda CBR", 85000.00, null, 600);
        assertNull(motorcycle);
    }

    @Test
    void testBuildMotorcycle_InvalidEngineCapacity_ReturnsNull() {
        Motorcycle motorcycle = VehicleFactory.buildMotorcycle("V003", "Honda CBR", 85000.00, agent, -1);
        assertNull(motorcycle);
    }
}