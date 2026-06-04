package za.ac.cput.vehiclesystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.repository.AgentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AgentService implements IAgentService {

    private final AgentRepository agentRepository;

    @Autowired
    public AgentService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    @Override
    public Agent create(Agent agent) {
        if (agent == null) return null;
        return agentRepository.save(agent);
    }

    @Override
    public Optional<Agent> read(String agentId) {
        if (agentId == null || agentId.trim().isEmpty()) return Optional.empty();
        return agentRepository.findById(agentId);
    }

    @Override
    public Agent update(Agent agent) {
        if (agent == null) return null;
        if (!agentRepository.existsById(agent.getAgentId())) return null;
        return agentRepository.save(agent);
    }

    @Override
    public void delete(String agentId) {
        if (agentId == null || agentId.trim().isEmpty()) return;
        agentRepository.deleteById(agentId);
    }

    @Override
    public List<Agent> getAll() {
        return agentRepository.findAll();
    }

    @Override
    public Agent findByEmail(String email) {
        if (email == null || email.trim().isEmpty()) return null;
        return agentRepository.findByEmail(email);
    }

    @Override
    public Agent findByMobile(String mobile) {
        if (mobile == null || mobile.trim().isEmpty()) return null;
        return agentRepository.findByMobile(mobile);
    }

    @Override
    public List<Agent> findByLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) return List.of();
        return agentRepository.findByNameLastName(lastName);
    }

}