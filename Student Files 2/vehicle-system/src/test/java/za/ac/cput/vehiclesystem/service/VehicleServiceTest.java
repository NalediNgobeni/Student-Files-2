package za.ac.cput.vehiclesystem.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.domain.Car;
import za.ac.cput.vehiclesystem.domain.Vehicle;
import za.ac.cput.vehiclesystem.factory.AgentFactory;
import za.ac.cput.vehiclesystem.factory.VehicleFactory;
import za.ac.cput.vehiclesystem.repository.VehicleRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VehicleServiceTest {

    @Mock
    private VehicleRepository vehicleRepository;

    @InjectMocks
    private VehicleService vehicleService;

    private Vehicle vehicle;
    private Agent agent;

    @BeforeEach
    void setUp() {
        agent = AgentFactory.buildAgent("A001", "John", "Paul", "Smith",
                "john.smith@automail.com", "0712345678");
        assertNotNull(agent);

        vehicle = VehicleFactory.buildCar("V001", "Toyota Corolla", 250000.00, agent, 4);
        assertNotNull(vehicle);
    }

    @Test
    void testCreate_Success() {
        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);
        Vehicle result = vehicleService.create(vehicle);
        assertNotNull(result);
        assertEquals("V001", result.getVehicleId());
        assertEquals("Toyota Corolla", result.getModel());
        verify(vehicleRepository, times(1)).save(vehicle);
    }

    @Test
    void testCreate_NullVehicle_ReturnsNull() {
        Vehicle result = vehicleService.create(null);
        assertNull(result);
        verify(vehicleRepository, never()).save(any());
    }

    @Test
    void testRead_Success() {
        when(vehicleRepository.findById("V001")).thenReturn(Optional.of(vehicle));
        Optional<Vehicle> result = vehicleService.read("V001");
        assertTrue(result.isPresent());
        assertEquals("V001", result.get().getVehicleId());
    }

    @Test
    void testRead_NotFound_ReturnsEmpty() {
        when(vehicleRepository.findById("V999")).thenReturn(Optional.empty());
        Optional<Vehicle> result = vehicleService.read("V999");
        assertFalse(result.isPresent());
    }

    @Test
    void testRead_NullId_ReturnsEmpty() {
        Optional<Vehicle> result = vehicleService.read(null);
        assertFalse(result.isPresent());
        verify(vehicleRepository, never()).findById(any());
    }

    @Test
    void testUpdate_Success() {
        when(vehicleRepository.existsById("V001")).thenReturn(true);
        when(vehicleRepository.save(vehicle)).thenReturn(vehicle);
        Vehicle result = vehicleService.update(vehicle);
        assertNotNull(result);
        assertEquals("V001", result.getVehicleId());
        verify(vehicleRepository, times(1)).save(vehicle);
    }

    @Test
    void testUpdate_VehicleNotExists_ReturnsNull() {
        when(vehicleRepository.existsById("V001")).thenReturn(false);
        Vehicle result = vehicleService.update(vehicle);
        assertNull(result);
        verify(vehicleRepository, never()).save(any());
    }

    @Test
    void testUpdate_NullVehicle_ReturnsNull() {
        Vehicle result = vehicleService.update(null);
        assertNull(result);
        verify(vehicleRepository, never()).save(any());
    }

    @Test
    void testDelete_Success() {
        doNothing().when(vehicleRepository).deleteById("V001");
        vehicleService.delete("V001");
        verify(vehicleRepository, times(1)).deleteById("V001");
    }

    @Test
    void testDelete_NullId_DoesNothing() {
        vehicleService.delete(null);
        verify(vehicleRepository, never()).deleteById(any());
    }

    @Test
    void testGetAll_Success() {
        when(vehicleRepository.findAll()).thenReturn(List.of(vehicle));
        List<Vehicle> result = vehicleService.getAll();
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("V001", result.get(0).getVehicleId());
    }

    @Test
    void testGetAll_EmptyList() {
        when(vehicleRepository.findAll()).thenReturn(List.of());
        List<Vehicle> result = vehicleService.getAll();
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByModel_Success() {
        when(vehicleRepository.findByModel("Toyota Corolla")).thenReturn(List.of(vehicle));
        List<Vehicle> result = vehicleService.findByModel("Toyota Corolla");
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Toyota Corolla", result.get(0).getModel());
    }

    @Test
    void testFindByModel_EmptyModel_ReturnsEmptyList() {
        List<Vehicle> result = vehicleService.findByModel("");
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(vehicleRepository, never()).findByModel(any());
    }

    @Test
    void testFindByAgentId_Success() {
        when(vehicleRepository.findByAgentAgentId("A001")).thenReturn(List.of(vehicle));
        List<Vehicle> result = vehicleService.findByAgentId("A001");
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("A001", result.get(0).getAgent().getAgentId());
    }

    @Test
    void testFindByAgentId_NullId_ReturnsEmptyList() {
        List<Vehicle> result = vehicleService.findByAgentId(null);
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(vehicleRepository, never()).findByAgentAgentId(any());
    }

    @Test
    void testFindByPriceLessThanEqual_Success() {
        when(vehicleRepository.findByPriceLessThanEqual(300000.00)).thenReturn(List.of(vehicle));
        List<Vehicle> result = vehicleService.findByPriceLessThanEqual(300000.00);
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).getPrice() <= 300000.00);
    }

    @Test
    void testFindByPriceGreaterThanEqual_Success() {
        when(vehicleRepository.findByPriceGreaterThanEqual(200000.00)).thenReturn(List.of(vehicle));
        List<Vehicle> result = vehicleService.findByPriceGreaterThanEqual(200000.00);
        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).getPrice() >= 200000.00);
    }
}