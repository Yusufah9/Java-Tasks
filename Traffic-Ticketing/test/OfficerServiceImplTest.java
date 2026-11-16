import com.lastma.data.models.Officer;
import com.lastma.services.OfficerService;
import com.lastma.services.OfficerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class OfficerServiceImplTest {

    private OfficerService officerService;

    @BeforeEach
    public void setUp() {
        officerService = new OfficerServiceImpl();
    }

    @Test
    public void testThatISaveOfficerResultIsOfficerSavedWithGeneratedId() {
        Officer officer = new Officer("Inspector Gadget", "LST-9001", "08011223344", "gadget@lastma.gov.ng");
        Officer savedOfficer = officerService.save(officer);

        assertNotNull(savedOfficer);
        assertTrue(savedOfficer.getId() > 0);
        assertEquals(1, officerService.count());
    }

    @Test
    public void testThatISaveTwoOfficersResultIsCountEqualsTwo() {
        Officer firstOfficer = new Officer("Officer James", "LST-1001", "08011112222", "james@lastma.gov.ng");
        Officer secondOfficer = new Officer("Officer John", "LST-1002", "08033334444", "john@lastma.gov.ng");

        officerService.save(firstOfficer);
        officerService.save(secondOfficer);

        assertEquals(2, officerService.count());
    }

    @Test
    public void testThatIFindOfficerByIdResultIsCorrectOfficerReturned() {
        Officer officer = new Officer("Officer David", "LST-2001", "08055556666", "david@lastma.gov.ng");
        Officer savedOfficer = officerService.save(officer);

        Officer foundOfficer = officerService.findById(savedOfficer.getId());
        assertNotNull(foundOfficer);
        assertEquals("Officer David", foundOfficer.getName());
        assertEquals("LST-2001", foundOfficer.getBadgeNumber());
    }

    @Test
    public void testThatIFindOfficerByBadgeNumberResultIsCorrectOfficerReturned() {
        Officer officer = new Officer("Officer Peter", "LST-3001", "08077778888", "peter@lastma.gov.ng");
        officerService.save(officer);

        Officer foundOfficer = officerService.findByBadgeNumber("LST-3001");
        assertNotNull(foundOfficer);
        assertEquals("Officer Peter", foundOfficer.getName());
    }

    @Test
    public void testThatIFindOfficerByBadgeNumberCaseInsensitiveResultIsCorrectOfficerReturned() {
        Officer officer = new Officer("Officer Peter", "LST-3001", "08077778888", "peter@lastma.gov.ng");
        officerService.save(officer);

        Officer foundOfficer = officerService.findByBadgeNumber("lst-3001");
        assertNotNull(foundOfficer);
        assertEquals("Officer Peter", foundOfficer.getName());
    }

    @Test
    public void testThatIUpdateExistingOfficerResultIsOfficerDetailsUpdated() {
        Officer officer = new Officer("Officer Daniel", "LST-4001", "08012344321", "daniel@lastma.gov.ng");
        Officer savedOfficer = officerService.save(officer);

        savedOfficer.setName("Sergeant Daniel");
        savedOfficer.setPhoneNumber("08098766789");
        officerService.save(savedOfficer);

        assertEquals(1, officerService.count());
        Officer updatedOfficer = officerService.findById(savedOfficer.getId());
        assertEquals("Sergeant Daniel", updatedOfficer.getName());
        assertEquals("08098766789", updatedOfficer.getPhoneNumber());
    }

    @Test
    public void testThatIDeleteOfficerByIdResultIsOfficerRemovedAndCountDecreased() {
        Officer firstOfficer = new Officer("Officer One", "LST-001", "0801", "one@lastma.gov.ng");
        Officer secondOfficer = new Officer("Officer Two", "LST-002", "0802", "two@lastma.gov.ng");

        officerService.save(firstOfficer);
        officerService.save(secondOfficer);
        assertEquals(2, officerService.count());

        officerService.deleteById(firstOfficer.getId());
        assertEquals(1, officerService.count());
        assertNull(officerService.findById(firstOfficer.getId()));
    }

    @Test
    public void testThatIDeleteOfficerResultIsOfficerRemovedFromRepository() {
        Officer officer = new Officer("Officer Single", "LST-SINGLE", "0809", "single@lastma.gov.ng");
        Officer savedOfficer = officerService.save(officer);
        assertEquals(1, officerService.count());

        officerService.delete(savedOfficer);
        assertEquals(0, officerService.count());
        assertNull(officerService.findById(savedOfficer.getId()));
    }

    @Test
    public void testThatIDeleteAllOfficersResultIsRepositoryIsEmpty() {
        Officer firstOfficer = new Officer("Officer Alpha", "LST-501", "0801111", "alpha@lastma.gov.ng");
        Officer secondOfficer = new Officer("Officer Beta", "LST-502", "0802222", "beta@lastma.gov.ng");

        officerService.save(firstOfficer);
        officerService.save(secondOfficer);
        assertEquals(2, officerService.count());

        officerService.deleteAll();
        assertEquals(0, officerService.count());
        assertTrue(officerService.findAll().isEmpty());
    }

    @Test
    public void testThatIFindAllOfficersResultIsAllSavedOfficersReturned() {
        Officer firstOfficer = new Officer("Officer Alpha", "LST-501", "0801111", "alpha@lastma.gov.ng");
        Officer secondOfficer = new Officer("Officer Beta", "LST-502", "0802222", "beta@lastma.gov.ng");

        officerService.save(firstOfficer);
        officerService.save(secondOfficer);

        ArrayList allOfficers = officerService.findAll();
        assertEquals(2, allOfficers.size());
    }

    @Test
    public void testThatICheckOfficerExistsByIdResultIsTrueWhenOfficerExists() {
        Officer officer = new Officer("Officer Exists", "LST-EXISTS", "08012344321", "exists@lastma.gov.ng");
        Officer savedOfficer = officerService.save(officer);

        boolean officerExists = officerService.existsById(savedOfficer.getId());
        assertTrue(officerExists);
    }

    @Test
    public void testThatICheckOfficerExistsByIdResultIsFalseWhenOfficerDoesNotExist() {
        boolean officerExists = officerService.existsById(999);
        assertFalse(officerExists);
    }
}
