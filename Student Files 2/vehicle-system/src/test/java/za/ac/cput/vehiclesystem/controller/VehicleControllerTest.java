package za.ac.cput.vehiclesystem.controller;

import za.ac.cput.vehiclesystem.domain.Agent;
import za.ac.cput.vehiclesystem.domain.Car;
import za.ac.cput.vehiclesystem.domain.Vehicle;
import za.ac.cput.vehiclesystem.factory.AgentFactory;
import za.ac.cput.vehiclesystem.factory.VehicleFactory;
import za.ac.cput.vehiclesystem.service.IVehicleService;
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
@DisplayName("Vehicle Controller Tests - Mockito")
class VehicleControllerTest {

    @Mock
    private IVehicleService vehicleService;

    @InjectMocks
    private VehicleController vehicleController;

    private Car testCar;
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

        testCar = VehicleFactory.buildCar(
                "V001",
                "Toyota Corolla",
                250000.00,
                testAgent,
                4
        );
    }

    @Test
    @DisplayName("Should validate fields using Helper class")
    void testHelperValidation() {
        assertTrue(Helper.isValidEmail("test@example.com"));
        assertTrue(Helper.isValidMobile("0123456789"));
        assertTrue(Helper.isValidString("Toyota Corolla"));
        assertTrue(Helper.isPositiveDouble(250000.00));
        assertTrue(Helper.isPositiveInt(4));
        assertFalse(Helper.isValidEmail("invalid-email"));
        assertFalse(Helper.isValidMobile("012345"));
        assertFalse(Helper.isValidString(""));
        assertFalse(Helper.isPositiveDouble(-1.0));
        assertFalse(Helper.isPositiveInt(0));
    }

    @Test
    @DisplayName("Should create a vehicle and return 201 CREATED")
    void testCreateVehicle_Success() {
        when(vehicleService.create(any())).thenReturn(testCar);

        ResponseEntity<Vehicle> response = vehicleController.create(testCar);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("V001", response.getBody().getVehicleId());
        assertEquals("Toyota Corolla", response.getBody().getModel());
    }

    @Test
    @DisplayName("Should return 400 when vehicle creation fails")
    void testCreateVehicle_InvalidData_ReturnsBadRequest() {
        when(vehicleService.create(any())).thenReturn(null);

        ResponseEntity<Vehicle> response = vehicleController.create(testCar);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("Should retrieve all vehicles and return 200 OK")
    void testGetAllVehicles() {
        when(vehicleService.getAll()).thenReturn(List.of(testCar));

        ResponseEntity<List<Vehicle>> response = vehicleController.getAll();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals("V001", response.getBody().get(0).getVehicleId());
    }

    @Test
    @DisplayName("Should retrieve a vehicle by ID and return 200 OK")
    void testGetVehicleById_Success() {
        when(vehicleService.read("V001")).thenReturn(Optional.of(testCar));

        ResponseEntity<Vehicle> response = vehicleController.read("V001");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("V001", response.getBody().getVehicleId());
        assertEquals("Toyota Corolla", response.getBody().getModel());
    }

    @Test
    @DisplayName("Should return 404 when vehicle not found")
    void testGetVehicleById_NotFound() {
        when(vehicleService.read("V999")).thenReturn(Optional.empty());

        ResponseEntity<Vehicle> response = vehicleController.read("V999");

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }


    @Test
    @DisplayName("Should delete a vehicle and return 204 NO CONTENT")
    void testDeleteVehicle_Success() {
        doNothing().when(vehicleService).delete("V001");

        ResponseEntity<Void> response = vehicleController.delete("V001");

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(vehicleService, times(1)).delete("V001");
    }

    @Test
    @DisplayName("Should find vehicles by model and return 200 OK")
    void testFindByModel_Success() {
        when(vehicleService.findByModel("Toyota Corolla")).thenReturn(List.of(testCar));

        ResponseEntity<List<Vehicle>> response = vehicleController.findByModel("Toyota Corolla");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals("Toyota Corolla", response.getBody().get(0).getModel());
    }

    @Test
    @DisplayName("Should find vehicles by agent ID and return 200 OK")
    void testFindByAgentId_Success() {
        when(vehicleService.findByAgentId("AGT001")).thenReturn(List.of(testCar));

        ResponseEntity<List<Vehicle>> response = vehicleController.findByAgentId("AGT001");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("V001", response.getBody().get(0).getVehicleId());
    }

    @Test
    @DisplayName("Should find vehicles by max price and return 200 OK")
    void testFindByPriceLessThanEqual_Success() {
        when(vehicleService.findByPriceLessThanEqual(300000.00)).thenReturn(List.of(testCar));

        ResponseEntity<List<Vehicle>> response = vehicleController.findByPriceLessThanEqual(300000.0);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        assertEquals(250000.00, response.getBody().get(0).getPrice());
    }
}