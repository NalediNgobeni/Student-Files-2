package za.ac.cput.vehiclesystem.service;

import za.ac.cput.vehiclesystem.domain.Agent;

import java.util.List;
import java.util.Optional;

public interface IAgentService {

    Agent create(Agent agent);
    Optional<Agent> read(String agentId);
    Agent update(Agent agent);
    void delete(String agentId);
    List<Agent> getAll();


    Agent findByEmail(String email);
    Agent findByMobile(String mobile);
    List<Agent> findByLastName(String lastName);

}