package za.ac.cput.vehiclesystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.vehiclesystem.domain.Vehicle;
import za.ac.cput.vehiclesystem.service.IVehicleService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final IVehicleService service;

    public VehicleController(IVehicleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Vehicle> create(@RequestBody Vehicle vehicle) {

        Vehicle created = service.create(vehicle);

        if (created == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicle> read(@PathVariable String id) {

        Optional<Vehicle> vehicle = service.read(id);

        return vehicle.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicle> update(@PathVariable String id,
                                          @RequestBody Vehicle vehicle) {

        Vehicle updated = service.update(vehicle);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/model/{model}")
    public ResponseEntity<List<Vehicle>> findByModel(@PathVariable String model) {

        return ResponseEntity.ok(service.findByModel(model));
    }

    @GetMapping("/agent/{agentId}")
    public ResponseEntity<List<Vehicle>> findByAgentId(@PathVariable String agentId) {

        return ResponseEntity.ok(service.findByAgentId(agentId));
    }

    @GetMapping("/price/max/{price}")
    public ResponseEntity<List<Vehicle>> findByPriceLessThanEqual(@PathVariable Double price) {

        return ResponseEntity.ok(service.findByPriceLessThanEqual(price));
    }
}