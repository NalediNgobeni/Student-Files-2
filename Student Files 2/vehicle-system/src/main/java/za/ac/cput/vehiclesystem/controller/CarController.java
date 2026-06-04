package za.ac.cput.vehiclesystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.vehiclesystem.domain.Car;
import za.ac.cput.vehiclesystem.service.CarService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }


    @PostMapping
    public ResponseEntity<Car> create(@RequestBody Car car) {
        Car created = carService.create(car);
        if (created == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @GetMapping("/{vehicleId}")
    public ResponseEntity<Car> read(@PathVariable String vehicleId) {
        Optional<Car> car = carService.read(vehicleId);
        return car.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PutMapping("/{vehicleId}")
    public ResponseEntity<Car> update(@PathVariable String vehicleId, @RequestBody Car car) {
        Car updated = carService.update(car);
        if (updated == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{vehicleId}")
    public ResponseEntity<Void> delete(@PathVariable String vehicleId) {
        carService.delete(vehicleId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping
    public ResponseEntity<List<Car>> getAll() {
        List<Car> cars = carService.getAll();
        return ResponseEntity.ok(cars);
    }


    @GetMapping("/doors/{numberOfDoors}")
    public ResponseEntity<List<Car>> findByNumberOfDoors(@PathVariable int numberOfDoors) {
        List<Car> cars = carService.findByNumberOfDoors(numberOfDoors);
        return ResponseEntity.ok(cars);
    }


    @GetMapping("/model/{model}")
    public ResponseEntity<List<Car>> findByModel(@PathVariable String model) {
        List<Car> cars = carService.findByModel(model);
        return ResponseEntity.ok(cars);
    }
}