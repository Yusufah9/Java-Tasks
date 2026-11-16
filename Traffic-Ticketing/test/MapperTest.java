import com.lastma.data.models.Driver;
import com.lastma.data.models.Officer;
import com.lastma.data.models.Ticket;
import com.lastma.data.models.Vehicle;
import com.lastma.data.models.VehicleType;
import com.lastma.data.models.ViolationType;
import com.lastma.dtos.requests.RegisterVehicleRequest;
import com.lastma.dtos.requests.IssueTicketRequest;
import com.lastma.dtos.requests.RegisterDriverRequest;
import com.lastma.dtos.requests.RegisterOfficerRequest;
import com.lastma.dtos.responses.IssueTicketResponse;
import com.lastma.dtos.responses.PayTicketResponse;
import com.lastma.dtos.responses.RegisterDriverResponse;
import com.lastma.dtos.responses.RegisterOfficerResponse;
import com.lastma.dtos.responses.RegisterVehicleResponse;
import com.lastma.dtos.responses.TicketResponse;
import com.lastma.utils.Mapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MapperTest {

    @Test
    public void testThatMapperMapsRegisterVehicleRequestToVehicleCorrectly() {
        RegisterVehicleRequest request = new RegisterVehicleRequest("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        Vehicle vehicle = Mapper.map(request);

        assertNotNull(vehicle);
        assertEquals("KJA-123AA", vehicle.getPlateNumber());
        assertEquals("Toyota", vehicle.getMake());
        assertEquals("Corolla", vehicle.getModel());
        assertEquals("Silver", vehicle.getColor());
        assertEquals(VehicleType.CAR, vehicle.getVehicleType());
        assertEquals(1, vehicle.getDriverId());
    }

    @Test
    public void testThatMapperReturnsNullWhenRequestIsNull() {
        Vehicle vehicle = Mapper.map((RegisterVehicleRequest) null);
        assertNull(vehicle);
    }

    @Test
    public void testThatMapperMapsRequestToExistingVehicleCorrectly() {
        RegisterVehicleRequest request = new RegisterVehicleRequest("APP-456BB", "Honda", "Civic", "Blue", VehicleType.SUV, 2);
        Vehicle vehicle = new Vehicle();
        Mapper.map(request, vehicle);

        assertEquals("APP-456BB", vehicle.getPlateNumber());
        assertEquals("Honda", vehicle.getMake());
        assertEquals("Civic", vehicle.getModel());
        assertEquals("Blue", vehicle.getColor());
        assertEquals(VehicleType.SUV, vehicle.getVehicleType());
        assertEquals(2, vehicle.getDriverId());
    }

    @Test
    public void testThatMapperMapsVehicleToRegisterVehicleResponseCorrectly() {
        Vehicle vehicle = new Vehicle("KJA-123AA", "Toyota", "Corolla", "Silver", VehicleType.CAR, 1);
        vehicle.setId(10);
        RegisterVehicleResponse response = Mapper.map(vehicle);

        assertNotNull(response);
        assertEquals(10, response.getId());
        assertEquals("KJA-123AA", response.getPlateNumber());
        assertEquals("Toyota", response.getMake());
        assertEquals("Corolla", response.getModel());
        assertEquals("Silver", response.getColor());
        assertEquals(VehicleType.CAR, response.getVehicleType());
        assertEquals(1, response.getDriverId());
    }

    @Test
    public void testThatMapperMapsRegisterDriverRequestToDriverCorrectly() {
        RegisterDriverRequest request = new RegisterDriverRequest("Babajide Sanwo", "LAG-11223-CC", "08055554444", "babajide@example.com", "Marina, Lagos");
        Driver driver = Mapper.map(request);

        assertNotNull(driver);
        assertEquals("Babajide Sanwo", driver.getName());
        assertEquals("LAG-11223-CC", driver.getLicenseNumber());
        assertEquals("08055554444", driver.getPhoneNumber());
        assertEquals("babajide@example.com", driver.getEmail());
        assertEquals("Marina, Lagos", driver.getAddress());
    }

    @Test
    public void testThatMapperMapsDriverToRegisterDriverResponseCorrectly() {
        Driver driver = new Driver("Babajide Sanwo", "LAG-11223-CC", "08055554444", "babajide@example.com", "Marina, Lagos");
        driver.setId(5);
        RegisterDriverResponse response = Mapper.map(driver);

        assertNotNull(response);
        assertEquals(5, response.getId());
        assertEquals("Babajide Sanwo", response.getName());
        assertEquals("LAG-11223-CC", response.getLicenseNumber());
    }

    @Test
    public void testThatMapperMapsRegisterOfficerRequestToOfficerCorrectly() {
        RegisterOfficerRequest request = new RegisterOfficerRequest("Inspector Gadget", "LST-9001", "08011223344", "gadget@lastma.gov.ng");
        Officer officer = Mapper.map(request);

        assertNotNull(officer);
        assertEquals("Inspector Gadget", officer.getName());
        assertEquals("LST-9001", officer.getBadgeNumber());
        assertEquals("08011223344", officer.getPhoneNumber());
        assertEquals("gadget@lastma.gov.ng", officer.getEmail());
    }

    @Test
    public void testThatMapperMapsOfficerToRegisterOfficerResponseCorrectly() {
        Officer officer = new Officer("Inspector Gadget", "LST-9001", "08011223344", "gadget@lastma.gov.ng");
        officer.setId(8);
        RegisterOfficerResponse response = Mapper.map(officer);

        assertNotNull(response);
        assertEquals(8, response.getId());
        assertEquals("Inspector Gadget", response.getName());
        assertEquals("LST-9001", response.getBadgeNumber());
    }

    @Test
    public void testThatMapperMapsIssueTicketRequestToTicketCorrectly() {
        IssueTicketRequest request = new IssueTicketRequest(1, 2, "KJA-123AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket ticket = Mapper.map(request);

        assertNotNull(ticket);
        assertEquals(1, ticket.getDriverId());
        assertEquals(2, ticket.getOfficerId());
        assertEquals("KJA-123AA", ticket.getPlateNumber());
        assertEquals(ViolationType.SPEEDING, ticket.getViolationType());
        assertEquals(10000.0, ticket.getFineAmount());
        assertEquals("Ikeja", ticket.getLocation());
    }

    @Test
    public void testThatMapperMapsTicketToTicketResponseCorrectly() {
        Ticket ticket = new Ticket(1, 1, 2, "KJA-123AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        TicketResponse response = Mapper.map(ticket);

        assertNotNull(response);
        assertEquals(1, response.getId());
        assertEquals("KJA-123AA", response.getPlateNumber());
        assertEquals(ViolationType.SPEEDING, response.getViolationType());
        assertEquals(10000.0, response.getFineAmount());
    }

    @Test
    public void testThatMapperMapsTicketToIssueTicketResponseCorrectly() {
        Ticket ticket = new Ticket(1, 1, 2, "KJA-123AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketResponse response = Mapper.mapToIssueTicketResponse(ticket, "Custom message");

        assertNotNull(response);
        assertEquals(1, response.getId());
        assertEquals("Custom message", response.getMessage());
    }

    @Test
    public void testThatMapperMapsTicketToPayTicketResponseCorrectly() {
        Ticket ticket = new Ticket(1, 1, 2, "KJA-123AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        ticket.setAmountPaid(6000.0);
        PayTicketResponse response = Mapper.mapToPayTicketResponse(ticket, "Partial");

        assertNotNull(response);
        assertEquals(1, response.getTicketId());
        assertEquals(10000.0, response.getFineAmount());
        assertEquals(6000.0, response.getAmountPaid());
        assertEquals(4000.0, response.getBalance());
        assertFalse(response.isPaid());
    }
}
