import com.lastma.controllers.OfficerController;
import com.lastma.data.models.Officer;
import com.lastma.dtos.requests.RegisterOfficerRequest;
import com.lastma.dtos.responses.RegisterOfficerResponse;
import com.lastma.services.OfficerService;
import com.lastma.services.OfficerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class OfficerControllerTest {

    private OfficerController officerController;
    private OfficerService officerService;

    @BeforeEach
    public void setUp() {
        officerService = new OfficerServiceImpl();
        officerService.deleteAll();
        officerController = new OfficerController(officerService);
    }

    @Test
    public void testThatOfficerControllerRegistersOfficerSuccessfully() {
        RegisterOfficerRequest request = new RegisterOfficerRequest("Inspector Gadget", "LST-9001", "08011223344", "gadget@lastma.gov.ng");
        RegisterOfficerResponse response = officerController.registerOfficer(request);

        assertNotNull(response);
        assertTrue(response.getId() > 0);
        assertEquals("Inspector Gadget", response.getName());
        assertEquals("LST-9001", response.getBadgeNumber());
        assertEquals("Officer registered successfully", response.getMessage());
    }

    @Test
    public void testThatOfficerControllerFailsWhenRequestIsNull() {
        RegisterOfficerResponse response = officerController.registerOfficer(null);
        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatOfficerControllerFailsWhenBadgeNumberIsEmpty() {
        RegisterOfficerRequest request = new RegisterOfficerRequest("Inspector Gadget", "", "08011223344", "gadget@lastma.gov.ng");
        RegisterOfficerResponse response = officerController.registerOfficer(request);
        assertNotNull(response);
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatOfficerControllerFailsWhenDuplicateBadgeRegistered() {
        RegisterOfficerRequest firstRequest = new RegisterOfficerRequest("Officer One", "BADGE-1", "0801", "officer.one@lastma.gov.ng");
        officerController.registerOfficer(firstRequest);

        RegisterOfficerRequest duplicateRequest = new RegisterOfficerRequest("Officer Two", "BADGE-1", "0802", "officer.two@lastma.gov.ng");
        RegisterOfficerResponse response = officerController.registerOfficer(duplicateRequest);

        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("already exists"));
    }

    @Test
    public void testThatOfficerControllerFindsOfficerByIdAndBadgeNumber() {
        RegisterOfficerRequest request = new RegisterOfficerRequest("Officer David", "LST-2001", "08055556666", "david@lastma.gov.ng");
        RegisterOfficerResponse savedResponse = officerController.registerOfficer(request);

        Officer foundById = officerController.findOfficerById(savedResponse.getId());
        assertNotNull(foundById);
        assertEquals("Officer David", foundById.getName());

        Officer foundByBadge = officerController.findOfficerByBadgeNumber("LST-2001");
        assertNotNull(foundByBadge);
        assertEquals("Officer David", foundByBadge.getName());
    }

    @Test
    public void testThatOfficerControllerFindsAllOfficers() {
        RegisterOfficerRequest firstOfficerRequest = new RegisterOfficerRequest("Officer Alpha", "BADGE-ALPHA", "0801", "alpha@lastma.gov.ng");
        RegisterOfficerRequest secondOfficerRequest = new RegisterOfficerRequest("Officer Beta", "BADGE-BETA", "0802", "beta@lastma.gov.ng");
        officerController.registerOfficer(firstOfficerRequest);
        officerController.registerOfficer(secondOfficerRequest);

        ArrayList allOfficers = officerController.findAllOfficers();
        assertEquals(2, allOfficers.size());
    }
}
