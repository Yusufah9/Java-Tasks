import com.lastma.data.models.Ticket;
import com.lastma.data.models.ViolationType;
import com.lastma.services.TicketService;
import com.lastma.services.TicketServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TicketServiceImplTest {

    private TicketService ticketService;

    @BeforeEach
    public void setUp() {
        ticketService = new TicketServiceImpl();
    }

    @Test
    public void testThatISaveTicketResultIsTicketSavedWithGeneratedIdAndCountIncreases() {
        Ticket ticket = new Ticket(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja, Lagos");
        Ticket savedTicket = ticketService.save(ticket);

        assertNotNull(savedTicket);
        assertTrue(savedTicket.getId() > 0);
        assertEquals(1, ticketService.count());
    }

    @Test
    public void testThatISaveTwoTicketsResultIsCountEqualsTwo() {
        Ticket firstTicket = new Ticket(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja, Lagos");
        Ticket secondTicket = new Ticket(2, 2, "LAG-456-BB", ViolationType.RUNNING_RED_LIGHT, 15000.0, "Yaba, Lagos");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);

        assertEquals(2, ticketService.count());
    }

    @Test
    public void testThatIFindTicketByIdResultIsCorrectTicketReturned() {
        Ticket ticket = new Ticket(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja, Lagos");
        Ticket savedTicket = ticketService.save(ticket);

        Ticket foundTicket = ticketService.findById(savedTicket.getId());
        assertNotNull(foundTicket);
        assertEquals(savedTicket.getId(), foundTicket.getId());
        assertEquals("LAG-123-AA", foundTicket.getPlateNumber());
        assertEquals(ViolationType.SPEEDING, foundTicket.getViolationType());
    }

    @Test
    public void testThatIFindTicketsByDriverIdResultIsAllTicketsForDriverReturned() {
        Ticket firstTicket = new Ticket(10, 1, "LAG-111-AA", ViolationType.SPEEDING, 10000.0, "Marina");
        Ticket secondTicket = new Ticket(10, 2, "LAG-222-BB", ViolationType.SEATBELT_VIOLATION, 5000.0, "Ikoyi");
        Ticket thirdTicket = new Ticket(20, 1, "LAG-333-CC", ViolationType.ONE_WAY_VIOLATION, 50000.0, "Oshodi");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);
        ticketService.save(thirdTicket);

        ArrayList driverTickets = ticketService.findByDriverId(10);
        assertEquals(2, driverTickets.size());
    }

    @Test
    public void testThatIFindTicketsByPlateNumberResultIsAllTicketsForPlateReturned() {
        Ticket firstTicket = new Ticket(1, 1, "LAG-555-ZZ", ViolationType.SPEEDING, 10000.0, "Marina");
        Ticket secondTicket = new Ticket(2, 2, "LAG-555-ZZ", ViolationType.ILLEGAL_PARKING, 10000.0, "Lekki");
        Ticket thirdTicket = new Ticket(3, 1, "LAG-777-YY", ViolationType.OVERLOADING, 20000.0, "Ikorodu");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);
        ticketService.save(thirdTicket);

        ArrayList plateTickets = ticketService.findByPlateNumber("LAG-555-ZZ");
        assertEquals(2, plateTickets.size());
    }

    @Test
    public void testThatIFindTicketsByPlateNumberCaseInsensitiveResultIsCorrectTicketsReturned() {
        Ticket ticket = new Ticket(1, 1, "LAG-999-AA", ViolationType.SPEEDING, 10000.0, "Marina");
        ticketService.save(ticket);

        ArrayList foundTickets = ticketService.findByPlateNumber("lag-999-aa");
        assertEquals(1, foundTickets.size());
    }

    @Test
    public void testThatIUpdateExistingTicketResultAndTicketDetailsUpdated() {
        Ticket ticket = new Ticket(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket savedTicket = ticketService.save(ticket);

        savedTicket.setPaid(true);
        savedTicket.setAmountPaid(10000.0);
        ticketService.save(savedTicket);

        assertEquals(1, ticketService.count());
        Ticket updatedTicket = ticketService.findById(savedTicket.getId());
        assertTrue(updatedTicket.isPaid());
        assertEquals(10000.0, updatedTicket.getAmountPaid());
    }

    @Test
    public void testThatIPayTicketResultIsAmountPaidUpdatedAndTicketMarkedPaid() {
        Ticket ticket = new Ticket(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket savedTicket = ticketService.save(ticket);

        Ticket paidTicket = ticketService.payTicket(savedTicket.getId(), 10000.0);
        assertNotNull(paidTicket);
        assertTrue(paidTicket.isPaid());
        assertEquals(10000.0, paidTicket.getAmountPaid());
    }

    @Test
    public void testThatIPayPartialTicketAmountResultIsTicketRemainingUnpaid() {
        Ticket ticket = new Ticket(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket savedTicket = ticketService.save(ticket);

        Ticket paidTicket = ticketService.payTicket(savedTicket.getId(), 4000.0);
        assertNotNull(paidTicket);
        assertFalse(paidTicket.isPaid());
        assertEquals(4000.0, paidTicket.getAmountPaid());
    }

    @Test
    public void testThatIFindUnpaidAndPaidTicketsResultIsCorrectTicketsReturned() {
        Ticket firstTicket = new Ticket(1, 1, "LAG-111-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket secondTicket = new Ticket(2, 2, "LAG-222-BB", ViolationType.ILLEGAL_PARKING, 10000.0, "Marina");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);
        ticketService.payTicket(firstTicket.getId(), 10000.0);

        ArrayList unpaid = ticketService.findUnpaidTickets();
        ArrayList paid = ticketService.findPaidTickets();

        assertEquals(1, unpaid.size());
        assertEquals(1, paid.size());
        assertEquals(secondTicket.getId(), ((Ticket) unpaid.get(0)).getId());
        assertEquals(firstTicket.getId(), ((Ticket) paid.get(0)).getId());
    }

    @Test
    public void testThatIDeleteTicketByIdResultIsTicketRemovedAndCountDecreased() {
        Ticket firstTicket = new Ticket(1, 1, "LAG-101-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket secondTicket = new Ticket(2, 2, "LAG-102-BB", ViolationType.SPEEDING, 10000.0, "Yaba");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);
        assertEquals(2, ticketService.count());

        ticketService.deleteById(firstTicket.getId());
        assertEquals(1, ticketService.count());
        assertNull(ticketService.findById(firstTicket.getId()));
    }

    @Test
    public void testThatIDeleteTicketResultIsTicketRemovedFromRepository() {
        Ticket ticket = new Ticket(1, 1, "LAG-SINGLE", ViolationType.SPEEDING, 10000.0, "Marina");
        Ticket savedTicket = ticketService.save(ticket);
        assertEquals(1, ticketService.count());

        ticketService.delete(savedTicket);
        assertEquals(0, ticketService.count());
        assertNull(ticketService.findById(savedTicket.getId()));
    }

    @Test
    public void testThatIDeleteAllTicketsResultIsRepositoryIsEmpty() {
        Ticket firstTicket = new Ticket(1, 1, "LAG-201-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket secondTicket = new Ticket(2, 2, "LAG-202-BB", ViolationType.SPEEDING, 10000.0, "Yaba");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);
        assertEquals(2, ticketService.count());

        ticketService.deleteAll();
        assertEquals(0, ticketService.count());
        assertTrue(ticketService.findAll().isEmpty());
    }

    @Test
    public void testThatIFindAllTicketsResultIsAllSavedTicketsReturned() {
        Ticket firstTicket = new Ticket(1, 1, "LAG-301-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        Ticket secondTicket = new Ticket(2, 2, "LAG-302-BB", ViolationType.SPEEDING, 10000.0, "Yaba");

        ticketService.save(firstTicket);
        ticketService.save(secondTicket);

        ArrayList allTickets = ticketService.findAll();
        assertEquals(2, allTickets.size());
    }

    @Test
    public void testThatICheckTicketExistsByIdResultIsTrueWhenTicketExists() {
        Ticket ticket = new Ticket(1, 1, "LAG-EXISTS", ViolationType.SPEEDING, 10000.0, "Marina");
        Ticket savedTicket = ticketService.save(ticket);

        boolean ticketExists = ticketService.existsById(savedTicket.getId());
        assertTrue(ticketExists);
    }

    @Test
    public void testThatICheckTicketExistsByIdResultIsFalseWhenTicketDoesNotExist() {
        boolean ticketExists = ticketService.existsById(999);
        assertFalse(ticketExists);
    }
}
