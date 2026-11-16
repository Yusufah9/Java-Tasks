import com.lastma.controllers.DriverController;
import com.lastma.data.models.Driver;
import com.lastma.dtos.requests.RegisterDriverRequest;
import com.lastma.dtos.responses.RegisterDriverResponse;
import com.lastma.services.DriverService;
import com.lastma.services.DriverServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class DriverControllerTest {

    private DriverController driverController;
    private DriverService driverService;

    @BeforeEach
    public void setUp() {
        driverService = new DriverServiceImpl();
        driverService.deleteAll();
        driverController = new DriverController(driverService);
    }

    @Test
    public void testThatDriverControllerRegistersDriverSuccessfully() {
        RegisterDriverRequest request = new RegisterDriverRequest("Babajide Sanwo", "LAG-11223-CC", "08055554444", "babajide@example.com", "Marina, Lagos");
        RegisterDriverResponse response = driverController.registerDriver(request);

        assertNotNull(response);
        assertTrue(response.getId() > 0);
        assertEquals("Babajide Sanwo", response.getName());
        assertEquals("Driver registered successfully", response.getMessage());
    }

    @Test
    public void testThatDriverControllerFailsWhenRequestIsNull() {
        RegisterDriverResponse response = driverController.registerDriver(null);
        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatDriverControllerFailsWhenLicenseNumberIsEmpty() {
        RegisterDriverRequest request = new RegisterDriverRequest("Babajide Sanwo", "", "08055554444", "babajide@example.com", "Marina, Lagos");
        RegisterDriverResponse response = driverController.registerDriver(request);
        assertNotNull(response);
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatDriverControllerFailsWhenDuplicateLicenseRegistered() {
        RegisterDriverRequest firstDriverRequest = new RegisterDriverRequest("Driver One", "LAG-DUP", "08011111111", "one@example.com", "Lagos");
        driverController.registerDriver(firstDriverRequest);

        RegisterDriverRequest duplicateDriverRequest = new RegisterDriverRequest("Driver Two", "LAG-DUP", "08022222222", "two@example.com", "Lagos");
        RegisterDriverResponse response = driverController.registerDriver(duplicateDriverRequest);

        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("already exists"));
    }

    @Test
    public void testThatDriverControllerFindsDriverByIdAndLicenseNumber() {
        RegisterDriverRequest request = new RegisterDriverRequest("Chioma Okonkwo", "LAG-78392-BB", "08098765432", "chioma@example.com", "Surulere, Lagos");
        RegisterDriverResponse savedResponse = driverController.registerDriver(request);

        Driver foundById = driverController.findDriverById(savedResponse.getId());
        assertNotNull(foundById);
        assertEquals("Chioma Okonkwo", foundById.getName());

        Driver foundByLicenseNumber = driverController.findDriverByLicenseNumber("LAG-78392-BB");
        assertNotNull(foundByLicenseNumber);
        assertEquals("Chioma Okonkwo", foundByLicenseNumber.getName());
    }

    @Test
    public void testThatDriverControllerFindsAllDrivers() {
        RegisterDriverRequest firstDriverRequest = new RegisterDriverRequest("Driver Alpha", "LIC-ALPHA", "0801", "alpha@test.com", "Lagos");
        RegisterDriverRequest secondDriverRequest = new RegisterDriverRequest("Driver Beta", "LIC-BETA", "0802", "beta@test.com", "Lagos");
        driverController.registerDriver(firstDriverRequest);
        driverController.registerDriver(secondDriverRequest);

        ArrayList allDrivers = driverController.findAllDrivers();
        assertEquals(2, allDrivers.size());
    }
}


// javac -cp .:junit-platform-console-standalone-1.11.0.jar $(find src test -name "*.java" ! -name "Main.java") -d out && java -jar junit-platform-console-standalone-1.11.0.jar --class-path out --scan-class-path

