package za.ac.cput.vehiclesystem.factory;

import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.domain.Car;
import za.ac.cput.vehiclesystem.domain.Motorcycle;
import za.ac.cput.vehiclesystem.domain.Truck;

public class VehicleFactory {

    public static Car buildCar(String vehicleId, String model, double price,
                               Agent agent, int numberOfDoors) {
        if (agent == null) return null;

        return new Car.Builder()
                .vehicleId(vehicleId)
                .model(model)
                .price(price)
                .agent(agent)
                .numberOfDoors(numberOfDoors)
                .build();
    }

    public static Truck buildTruck(String vehicleId, String model, double price,
                                   Agent agent, double loadCapacity) {
        if (agent == null) return null;

        return new Truck.Builder()
                .vehicleId(vehicleId)
                .model(model)
                .price(price)
                .agent(agent)
                .loadCapacity(loadCapacity)
                .build();
    }

    public static Motorcycle buildMotorcycle(String vehicleId, String model, double price,
                                             Agent agent, int engineCapacity) {
        if (agent == null) return null;

        return new Motorcycle.Builder()
                .vehicleId(vehicleId)
                .model(model)
                .price(price)
                .agent(agent)
                .engineCapacity(engineCapacity)
                .build();
    }
}