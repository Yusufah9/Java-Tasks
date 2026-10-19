import com.lastma.data.models.Driver;
import com.lastma.services.DriverService;
import com.lastma.services.DriverServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class DriverServiceImplTest {

    private DriverService driverService;

    @BeforeEach
    public void setUp() {
        driverService = new DriverServiceImpl();
    }

    @Test
    public void testThatISaveDriverResultIsDriverSavedWithGeneratedId() {
        Driver driver = new Driver("Babajide Sanwo", "LAG-11223-CC", "08055554444", "babajide@example.com", "Marina, Lagos");
        Driver savedDriver = driverService.save(driver);

        assertNotNull(savedDriver);
        assertTrue(savedDriver.getId() > 0);
        assertEquals(1, driverService.count());
    }

    @Test
    public void testThatISaveTwoDriversResultIsCountEqualsTwo() {
        Driver firstDriver = new Driver("Adewale Adeleke", "LAG-29402-AA", "08012345678", "adewale@example.com", "Ikeja, Lagos");
        Driver secondDriver = new Driver("Chioma Okonkwo", "LAG-78392-BB", "08098765432", "chioma@example.com", "Surulere, Lagos");

        driverService.save(firstDriver);
        driverService.save(secondDriver);

        long actualCount = driverService.count();
        long expectedCount = 2;
        assertEquals(expectedCount, actualCount);
    }

    @Test
    public void testThatIFindDriverByIdResultIsCorrectDriverReturned() {
        Driver driver = new Driver("Kudirat Abiola", "LAG-44556-DD", "08033332222", "kudirat@example.com", "Yaba, Lagos");
        Driver savedDriver = driverService.save(driver);

        Driver foundDriver = driverService.findById(savedDriver.getId());
        assertNotNull(foundDriver);
        assertEquals("Kudirat Abiola", foundDriver.getName());
        assertEquals("LAG-44556-DD", foundDriver.getLicenseNumber());
    }

    @Test
    public void testThatIFindDriverByLicenseNumberResultIsCorrectDriverReturned() {
        Driver driver = new Driver("Femi Otedola", "LAG-99887-EE", "08077778888", "femi@example.com", "Ikoyi, Lagos");
        driverService.save(driver);

        Driver foundDriver = driverService.findByLicenseNumber("LAG-99887-EE");
        assertNotNull(foundDriver);
        assertEquals("Femi Otedola", foundDriver.getName());
    }

    @Test
    public void testThatIFindDriverByLicenseNumberCaseInsensitiveResultIsCorrectDriverReturned() {
        Driver driver = new Driver("Femi Otedola", "LAG-99887-EE", "08077778888", "femi@example.com", "Ikoyi, Lagos");
        driverService.save(driver);

        Driver foundDriver = driverService.findByLicenseNumber("lag-99887-ee");
        assertNotNull(foundDriver);
        assertEquals("Femi Otedola", foundDriver.getName());
    }

    @Test
    public void testThatIUpdateExistingDriverResultIsDriverDetailsUpdated() {
        Driver driver = new Driver("Tunde Bakare", "LAG-33221-FF", "08066667777", "tunde@example.com", "Ogba, Lagos");
        Driver savedDriver = driverService.save(driver);

        savedDriver.setName("Pastor Tunde Bakare");
        savedDriver.setAddress("Lekki Phase 1, Lagos");
        driverService.save(savedDriver);

        assertEquals(1, driverService.count());
        Driver updatedDriver = driverService.findById(savedDriver.getId());
        assertEquals("Pastor Tunde Bakare", updatedDriver.getName());
        assertEquals("Lekki Phase 1, Lagos", updatedDriver.getAddress());
    }

    @Test
    public void testThatIDeleteDriverByIdResultIsDriverRemovedAndCountDecreased() {
        Driver firstDriver = new Driver("Driver One", "LIC-001", "08011111111", "one@example.com", "Lagos");
        Driver secondDriver = new Driver("Driver Two", "LIC-002", "08022222222", "two@example.com", "Lagos");

        driverService.save(firstDriver);
        driverService.save(secondDriver);
        assertEquals(2, driverService.count());

        driverService.deleteById(firstDriver.getId());
        assertEquals(1, driverService.count());
        assertNull(driverService.findById(firstDriver.getId()));
    }

    @Test
    public void testThatIDeleteDriverResultIsDriverRemovedFromRepository() {
        Driver driver = new Driver("Driver Single", "LIC-SINGLE", "08099999999", "single@example.com", "Lagos");
        Driver savedDriver = driverService.save(driver);
        assertEquals(1, driverService.count());

        driverService.delete(savedDriver);
        assertEquals(0, driverService.count());
        assertNull(driverService.findById(savedDriver.getId()));
    }

    @Test
    public void testThatIDeleteAllDriversResultIsRepositoryIsEmpty() {
        Driver firstDriver = new Driver("Driver A", "LIC-A", "0801", "a@test.com", "Lagos");
        Driver secondDriver = new Driver("Driver B", "LIC-B", "0802", "b@test.com", "Lagos");

        driverService.save(firstDriver);
        driverService.save(secondDriver);
        assertEquals(2, driverService.count());

        driverService.deleteAll();
        assertEquals(0, driverService.count());
        assertTrue(driverService.findAll().isEmpty());
    }

    @Test
    public void testThatIFindAllDriversResultIsAllSavedDriversReturned() {
        Driver firstDriver = new Driver("Driver A", "LIC-A", "0801", "a@test.com", "Lagos");
        Driver secondDriver = new Driver("Driver B", "LIC-B", "0802", "b@test.com", "Lagos");

        driverService.save(firstDriver);
        driverService.save(secondDriver);

        ArrayList allDriversList = driverService.findAll();
        assertEquals(2, allDriversList.size());
    }

    @Test
    public void testThatICheckDriverExistsByIdResultIsTrueWhenDriverExists() {
        Driver driver = new Driver("Driver Exists", "LIC-EXISTS", "08012344321", "exists@test.com", "Lagos");
        Driver savedDriver = driverService.save(driver);

        boolean driverExists = driverService.existsById(savedDriver.getId());
        assertTrue(driverExists);
    }

    @Test
    public void testThatICheckDriverExistsByIdResultIsFalseWhenDriverDoesNotExist() {
        boolean driverExists = driverService.existsById(999);
        assertFalse(driverExists);
    }
}
