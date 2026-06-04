package za.ac.cput.vehiclesystem.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.service.IAgentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/agents")
public class AgentController {

    private final IAgentService service;

    public AgentController(IAgentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Agent> create(@RequestBody Agent agent) {

        Agent created = service.create(agent);

        if (created == null) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Agent>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Agent> read(@PathVariable String id) {

        Optional<Agent> agent = service.read(id);

        return agent.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Agent> update(@PathVariable String id,
                                        @RequestBody Agent agent) {

        Agent updated = service.update(agent);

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

    @GetMapping("/email/{email}")
    public ResponseEntity<Agent> findByEmail(@PathVariable String email) {

        Agent agent = service.findByEmail(email);

        if (agent == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(agent);
    }
}