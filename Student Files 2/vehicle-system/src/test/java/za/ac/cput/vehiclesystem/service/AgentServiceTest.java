package za.ac.cput.vehiclesystem.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.factory.AgentFactory;
import za.ac.cput.vehiclesystem.repository.AgentRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgentServiceTest {

    @Mock
    private AgentRepository agentRepository;

    @InjectMocks
    private AgentService agentService;

    private Agent agent;

    @BeforeEach
    void setUp() {
        agent = AgentFactory.buildAgent("A001", "John", "Paul", "Smith",
                "john.smith@automail.com", "0712345678");
        assertNotNull(agent);
    }

    @Test
    void testCreate_Success() {
        when(agentRepository.save(agent)).thenReturn(agent);
        Agent result = agentService.create(agent);
        assertNotNull(result);
        assertEquals("A001", result.getAgentId());
        verify(agentRepository, times(1)).save(agent);
    }

    @Test
    void testCreate_NullAgent_ReturnsNull() {
        Agent result = agentService.create(null);
        assertNull(result);
        verify(agentRepository, never()).save(any());
    }

    @Test
    void testRead_Success() {
        when(agentRepository.findById("A001")).thenReturn(Optional.of(agent));
        Optional<Agent> result = agentService.read("A001");
        assertTrue(result.isPresent());
        assertEquals("A001", result.get().getAgentId());
    }

    @Test
    void testRead_NotFound_ReturnsEmpty() {
        when(agentRepository.findById("A999")).thenReturn(Optional.empty());
        Optional<Agent> result = agentService.read("A999");
        assertFalse(result.isPresent());
    }

    @Test
    void testUpdate_Success() {
        when(agentRepository.existsById("A001")).thenReturn(true);
        when(agentRepository.save(agent)).thenReturn(agent);
        Agent result = agentService.update(agent);
        assertNotNull(result);
        verify(agentRepository, times(1)).save(agent);
    }

    @Test
    void testUpdate_AgentNotExists_ReturnsNull() {
        when(agentRepository.existsById("A001")).thenReturn(false);
        Agent result = agentService.update(agent);
        assertNull(result);
        verify(agentRepository, never()).save(any());
    }

    @Test
    void testDelete_Success() {
        doNothing().when(agentRepository).deleteById("A001");
        agentService.delete("A001");
        verify(agentRepository, times(1)).deleteById("A001");
    }

    @Test
    void testGetAll_Success() {
        when(agentRepository.findAll()).thenReturn(List.of(agent));
        List<Agent> result = agentService.getAll();
        assertEquals(1, result.size());
    }

    @Test
    void testFindByEmail_Success() {
        when(agentRepository.findByEmail("john.smith@automail.com")).thenReturn(agent);
        Agent result = agentService.findByEmail("john.smith@automail.com");
        assertNotNull(result);
        assertEquals("john.smith@automail.com", result.getEmail());
    }

    @Test
    void testFindByMobile_Success() {
        when(agentRepository.findByMobile("0712345678")).thenReturn(agent);
        Agent result = agentService.findByMobile("0712345678");
        assertNotNull(result);
        assertEquals("0712345678", result.getMobile());
    }
}