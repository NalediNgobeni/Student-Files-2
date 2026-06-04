package za.ac.cput.vehiclesystem.controller;

import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.factory.AgentFactory;
import za.ac.cput.vehiclesystem.service.IAgentService;
import za.ac.cput.vehiclesystem.util.Helper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Agent Controller Tests - Mockito")
class AgentControllerTest {

    @Mock
    private IAgentService agentService;

    @InjectMocks
    private AgentController agentController;

    private Agent testAgent;

    @BeforeEach
    void setUp() {
        testAgent = AgentFactory.buildAgent(
                "AGT001",
                "John",
                null,
                "Doe",
                "john@example.com",
                "0123456789"
        );
    }

    @Test
    @DisplayName("Should validate email and mobile using Helper")
    void testHelperValidation() {
        assertTrue(Helper.isValidEmail("test@example.com"));
        assertTrue(Helper.isValidMobile("0123456789"));
        assertTrue(Helper.isValidString("test"));
        assertFalse(Helper.isValidEmail("invalid"));
        assertFalse(Helper.isValidMobile("012345"));
        assertFalse(Helper.isValidString(""));
    }

    @Test
    @DisplayName("Should create an agent and return 201 CREATED")
    void testCreateAgent_Success() {
        when(agentService.create(any())).thenReturn(testAgent);

        ResponseEntity<Agent> response = agentController.create(testAgent);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("AGT001", response.getBody().getAgentId());
        verify(agentService, times(1)).create(any());
    }

    @Test
    @DisplayName("Should return 400 when agent creation fails")
    void testCreateAgent_InvalidData_ReturnsBadRequest() {
        when(agentService.create(any())).thenReturn(null);

        ResponseEntity<Agent> response = agentController.create(testAgent);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    @DisplayName("Should retrieve all agents and return 200 OK")
    void testGetAllAgents() {
        when(agentService.getAll()).thenReturn(List.of(testAgent));

        ResponseEntity<List<Agent>> response = agentController.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals("AGT001", response.getBody().get(0).getAgentId());
    }

    @Test
    @DisplayName("Should retrieve an agent by ID and return 200 OK")
    void testGetAgentById_Success() {
        when(agentService.read("AGT001")).thenReturn(Optional.of(testAgent));

        ResponseEntity<Agent> response = agentController.read("AGT001");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("john@example.com", response.getBody().getEmail());
    }

    @Test
    @DisplayName("Should return 404 when agent not found")
    void testGetAgentById_NotFound() {
        when(agentService.read("AGT999")).thenReturn(Optional.empty());

        ResponseEntity<Agent> response = agentController.read("AGT999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }




    @Test
    @DisplayName("Should delete an agent and return 204 NO CONTENT")
    void testDeleteAgent_Success() {
        doNothing().when(agentService).delete("AGT001");

        ResponseEntity<Void> response = agentController.delete("AGT001");

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(agentService, times(1)).delete("AGT001");
    }

    @Test
    @DisplayName("Should find agent by email and return 200 OK")
    void testFindByEmail_Success() {
        when(agentService.findByEmail("john@example.com")).thenReturn(testAgent);

        ResponseEntity<Agent> response = agentController.findByEmail("john@example.com");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("john@example.com", response.getBody().getEmail());
    }

    @Test
    @DisplayName("Should return 404 when email not found")
    void testFindByEmail_NotFound() {
        when(agentService.findByEmail("unknown@example.com")).thenReturn(null);

        ResponseEntity<Agent> response = agentController.findByEmail("unknown@example.com");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}