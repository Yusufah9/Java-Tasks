import com.lastma.data.models.Vehicle;
import com.lastma.data.models.VehicleType;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.services.VehicleService;
import com.lastma.services.VehicleServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleServiceImplTest {

    private VehicleService vehicleService;

    @BeforeEach
    public void setUp() {
        vehicleService = new VehicleServiceImpl();
    }

    @Test
    public void testThatISaveVehicleResultIsVehicleSavedWithGeneratedId() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle savedVehicle = vehicleService.save(vehicle);

        assertNotNull(savedVehicle);
        assertTrue(savedVehicle.getId() > 0);
        assertEquals(1, vehicleService.count());
    }

    @Test
    public void testThatISaveTwoVehiclesResultIsCountEqualsTwo() {
        Vehicle firstVehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle secondVehicle = new Vehicle("APP-456BB", "Honda", "Civic", "Blue", VehicleType.CAR, 2);

        vehicleService.save(firstVehicle);
        vehicleService.save(secondVehicle);

        assertEquals(2, vehicleService.count());
    }

    @Test
    public void testThatIFindVehicleByIdResultIsCorrectVehicleReturned() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle savedVehicle = vehicleService.save(vehicle);

        Vehicle foundVehicle = vehicleService.findById(savedVehicle.getId());
        assertNotNull(foundVehicle);
        assertEquals("KJA-123AA", foundVehicle.getPlateNumber());
        assertEquals("Toyota", foundVehicle.getMake());
    }

    @Test
    public void testThatIFindVehicleByPlateNumberResultIsCorrectVehicleReturned() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        vehicleService.save(vehicle);

        Vehicle foundVehicle = vehicleService.findByPlateNumber("KJA-123AA");
        assertNotNull(foundVehicle);
        assertEquals("Toyota", foundVehicle.getMake());
    }

    @Test
    public void testThatIFindVehicleByPlateNumberCaseInsensitiveResultIsCorrectVehicleReturned() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        vehicleService.save(vehicle);

        Vehicle foundVehicle = vehicleService.findByPlateNumber("kja-123aa");
        assertNotNull(foundVehicle);
        assertEquals("Toyota", foundVehicle.getMake());
    }

    @Test
    public void testThatIFindVehiclesByDriverIdResultIsAllVehiclesForDriverReturned() {
        Vehicle firstVehicle = new Vehicle("KJA-111AA", "Toyota", "Corolla", "Black", VehicleType.CAR, 5);
        Vehicle secondVehicle = new Vehicle("KJA-222BB", "Honda", "Accord", "White", VehicleType.CAR, 5);
        Vehicle thirdVehicle = new Vehicle("KJA-333CC", "Mercedes", "C300", "Red", VehicleType.CAR, 8);

        vehicleService.save(firstVehicle);
        vehicleService.save(secondVehicle);
        vehicleService.save(thirdVehicle);

        ArrayList driverVehicles = vehicleService.findByDriverId(5);
        assertEquals(2, driverVehicles.size());
    }

    @Test
    public void testThatIUpdateExistingVehicleResultIsVehicleDetailsUpdated() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle savedVehicle = vehicleService.save(vehicle);

        savedVehicle.setColor("Black");
        savedVehicle.setModel("Camry");
        vehicleService.save(savedVehicle);

        assertEquals(1, vehicleService.count());
        Vehicle updatedVehicle = vehicleService.findById(savedVehicle.getId());
        assertEquals("Black", updatedVehicle.getColor());
        assertEquals("Camry", updatedVehicle.getModel());
    }

    @Test
    public void testThatIDeleteVehicleByIdResultIsVehicleRemovedAndCountDecreased() {
        Vehicle firstVehicle = new Vehicle("KJA-001AA", "Toyota", "Yaris", "Red", VehicleType.CAR, 1);
        Vehicle secondVehicle = new Vehicle("KJA-002BB", "Honda", "Fit", "Blue", VehicleType.CAR, 2);

        vehicleService.save(firstVehicle);
        vehicleService.save(secondVehicle);
        assertEquals(2, vehicleService.count());

        vehicleService.deleteById(firstVehicle.getId());
        assertEquals(1, vehicleService.count());
        assertNull(vehicleService.findById(firstVehicle.getId()));
    }

    @Test
    public void testThatIDeleteVehicleResultIsVehicleRemovedFromRepository() {
        Vehicle vehicle = new Vehicle("KJA-999ZZ", "Toyota", "Hilux", "White", VehicleType.TRUCK, 1);
        Vehicle savedVehicle = vehicleService.save(vehicle);
        assertEquals(1, vehicleService.count());

        vehicleService.delete(savedVehicle);
        assertEquals(0, vehicleService.count());
        assertNull(vehicleService.findById(savedVehicle.getId()));
    }

    @Test
    public void testThatIDeleteAllVehiclesResultIsRepositoryIsEmpty() {
        Vehicle firstVehicle = new Vehicle("KJA-111AA", "Toyota", "Corolla", "Black", VehicleType.CAR, 1);
        Vehicle secondVehicle = new Vehicle("KJA-222BB", "Honda", "Accord", "White", VehicleType.CAR, 2);

        vehicleService.save(firstVehicle);
        vehicleService.save(secondVehicle);
        assertEquals(2, vehicleService.count());

        vehicleService.deleteAll();
        assertEquals(0, vehicleService.count());
        assertTrue(vehicleService.findAll().isEmpty());
    }

    @Test
    public void testThatIFindAllVehiclesResultIsAllSavedVehiclesReturned() {
        Vehicle firstVehicle = new Vehicle("KJA-111AA", "Toyota", "Corolla", "Black", VehicleType.CAR, 1);
        Vehicle secondVehicle = new Vehicle("KJA-222BB", "Honda", "Accord", "White", VehicleType.CAR, 2);

        vehicleService.save(firstVehicle);
        vehicleService.save(secondVehicle);

        ArrayList allVehicles = vehicleService.findAll();
        assertEquals(2, allVehicles.size());
    }

    @Test
    public void testThatICheckVehicleExistsByIdResultIsTrueWhenVehicleExists() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle savedVehicle = vehicleService.save(vehicle);

        boolean vehicleExists = vehicleService.existsById(savedVehicle.getId());
        assertTrue(vehicleExists);
    }

    @Test
    public void testThatICheckVehicleExistsByIdResultIsFalseWhenVehicleDoesNotExist() {
        boolean vehicleExists = vehicleService.existsById(999);
        assertFalse(vehicleExists);
    }

    @Test
    public void testThatIRegisterVehicleResultIsVehicleSavedWithGeneratedId() {
        RegisterVehicleRequest request = new RegisterVehicleRequest("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle registeredVehicle = vehicleService.registerVehicle(request);

        assertNotNull(registeredVehicle);
        assertTrue(registeredVehicle.getId() > 0);
        assertEquals("KJA-123AA", registeredVehicle.getPlateNumber());
        assertEquals("Toyota", registeredVehicle.getMake());
        assertEquals("Corolla", registeredVehicle.getModel());
        assertEquals("Silver", registeredVehicle.getColor());
        assertEquals(VehicleType.CAR, registeredVehicle.getVehicleType());
        assertEquals(1, registeredVehicle.getDriverId());
        assertEquals(1, vehicleService.count());
    }

    @Test
    public void testThatIRegisterVehicleWithExistingPlateNumberResultIsNull() {
        RegisterVehicleRequest firstRequest = new RegisterVehicleRequest("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        vehicleService.registerVehicle(firstRequest);

        RegisterVehicleRequest duplicateRequest = new RegisterVehicleRequest("KJA-123AA", "Honda", "Civic", "Black", VehicleType.CAR, 2);
        Vehicle registeredVehicle = vehicleService.registerVehicle(duplicateRequest);

        assertNull(registeredVehicle);
        assertEquals(1, vehicleService.count());
    }

    @Test
    public void testThatIRegisterVehicleWithNullRequestResultIsNull() {
        RegisterVehicleRequest request = null;
        Vehicle registeredVehicle = vehicleService.registerVehicle(request);

        assertNull(registeredVehicle);
        assertEquals(0, vehicleService.count());
    }

    @Test
    public void testThatIRegisterVehicleWithVehicleModelResultIsVehicleSavedWithGeneratedId() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle registeredVehicle = vehicleService.registerVehicle(vehicle);

        assertNotNull(registeredVehicle);
        assertTrue(registeredVehicle.getId() > 0);
        assertEquals(1, vehicleService.count());
    }
}
