import com.lastma.controllers.VehicleController;
import com.lastma.data.models.Vehicle;
import com.lastma.data.models.VehicleType;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.dtos.responses.RegisterVehicleResponse;
import com.lastma.services.VehicleService;
import com.lastma.services.VehicleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleControllerTest {

    private VehicleController vehicleController;
    private VehicleService vehicleService;

    @BeforeEach
    public void setUp() {
        vehicleService = new VehicleServiceImpl();
        vehicleService.deleteAll();
        vehicleController = new VehicleController(vehicleService);
    }

    @Test
    public void testThatVehicleControllerRegistersVehicleSuccessfully() {
        RegisterVehicleRequest request = new RegisterVehicleRequest("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        RegisterVehicleResponse response = vehicleController.registerVehicle(request);

        assertNotNull(response);
        assertTrue(response.getId() > 0);
        assertEquals("KJA-123AA", response.getPlateNumber());
        assertEquals("Vehicle registered successfully", response.getMessage());
    }

    @Test
    public void testThatVehicleControllerFailsWhenRequestIsNull() {
        RegisterVehicleResponse response = vehicleController.registerVehicle((RegisterVehicleRequest) null);
        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatVehicleControllerFailsWhenPlateNumberIsEmpty() {
        RegisterVehicleRequest request = new RegisterVehicleRequest("", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        RegisterVehicleResponse response = vehicleController.registerVehicle(request);
        assertNotNull(response);
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatVehicleControllerFailsWhenDuplicatePlateRegistered() {
        RegisterVehicleRequest firstVehicleRequest = new RegisterVehicleRequest("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        vehicleController.registerVehicle(firstVehicleRequest);

        RegisterVehicleRequest duplicateVehicleRequest = new RegisterVehicleRequest("KJA-123AA", "Honda", "Civic", "Red", VehicleType.CAR, 2);
        RegisterVehicleResponse response = vehicleController.registerVehicle(duplicateVehicleRequest);

        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("already exists"));
    }

    @Test
    public void testThatVehicleControllerFindsVehicleByIdAndPlate() {
        RegisterVehicleRequest request = new RegisterVehicleRequest("APP-999ZZ", "Toyota", "Camry", "Black", VehicleType.CAR, 1);
        RegisterVehicleResponse savedResponse = vehicleController.registerVehicle(request);

        Vehicle foundById = vehicleController.findVehicleById(savedResponse.getId());
        assertNotNull(foundById);
        assertEquals("APP-999ZZ", foundById.getPlateNumber());

        Vehicle foundByPlate = vehicleController.findVehicleByPlateNumber("APP-999ZZ");
        assertNotNull(foundByPlate);
        assertEquals("Toyota", foundByPlate.getMake());
    }

    @Test
    public void testThatVehicleControllerFindsAllAndByDriverId() {
        RegisterVehicleRequest firstVehicleRequest = new RegisterVehicleRequest("AAA-111", "Toyota", "Corolla", "Red", VehicleType.CAR, 5);
        RegisterVehicleRequest secondVehicleRequest = new RegisterVehicleRequest("BBB-222", "Honda", "Accord", "Blue", VehicleType.CAR, 5);
        vehicleController.registerVehicle(firstVehicleRequest);
        vehicleController.registerVehicle(secondVehicleRequest);

        ArrayList allVehicles = vehicleController.findAllVehicles();
        assertEquals(2, allVehicles.size());

        ArrayList driverVehicles = vehicleController.findVehiclesByDriverId(5);
        assertEquals(2, driverVehicles.size());
    }
}
