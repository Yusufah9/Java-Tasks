import com.lastma.controllers.TicketController;
import com.lastma.data.models.ViolationType;
import com.lastma.dtos.requests.IssueTicketRequest;
import com.lastma.dtos.requests.PayTicketRequest;
import com.lastma.dtos.responses.IssueTicketResponse;
import com.lastma.dtos.responses.PayTicketResponse;
import com.lastma.dtos.responses.TicketResponse;
import com.lastma.services.TicketService;
import com.lastma.services.TicketServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TicketControllerTest {

    private TicketController ticketController;
    private TicketService ticketService;

    @BeforeEach
    public void setUp() {
        ticketService = new TicketServiceImpl();
        ticketService.deleteAll();
        ticketController = new TicketController(ticketService);
    }

    @Test
    public void testThatTicketControllerIssuesTicketSuccessfully() {
        IssueTicketRequest request = new IssueTicketRequest(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketResponse response = ticketController.issueTicket(request);

        assertNotNull(response);
        assertTrue(response.getId() > 0);
        assertEquals("LAG-123-AA", response.getPlateNumber());
        assertEquals(ViolationType.SPEEDING, response.getViolationType());
        assertEquals(10000.0, response.getFineAmount());
        assertEquals("Ticket issued successfully", response.getMessage());
        assertFalse(response.isPaid());
    }

    @Test
    public void testThatTicketControllerFailsWhenRequestIsNull() {
        IssueTicketResponse response = ticketController.issueTicket(null);
        assertNotNull(response);
        assertEquals(0, response.getId());
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatTicketControllerFailsWhenPlateNumberIsEmpty() {
        IssueTicketRequest request = new IssueTicketRequest(1, 1, "", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketResponse response = ticketController.issueTicket(request);
        assertNotNull(response);
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatTicketControllerFailsWhenViolationTypeIsNull() {
        IssueTicketRequest request = new IssueTicketRequest(1, 1, "LAG-123-AA", null, 10000.0, "Ikeja");
        IssueTicketResponse response = ticketController.issueTicket(request);
        assertNotNull(response);
        assertTrue(response.getMessage().contains("Failed"));
    }

    @Test
    public void testThatTicketControllerPaysTicketInFull() {
        IssueTicketRequest request = new IssueTicketRequest(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketResponse issuedTicketResponse = ticketController.issueTicket(request);

        PayTicketResponse payResponse = ticketController.payTicket(issuedTicketResponse.getId(), 10000.0);
        assertNotNull(payResponse);
        assertTrue(payResponse.isPaid());
        assertEquals(10000.0, payResponse.getAmountPaid());
        assertEquals(0.0, payResponse.getBalance());
        assertTrue(payResponse.getMessage().contains("fully paid"));
    }

    @Test
    public void testThatTicketControllerPaysPartialTicketAmount() {
        IssueTicketRequest request = new IssueTicketRequest(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketResponse issuedTicketResponse = ticketController.issueTicket(request);

        PayTicketResponse payResponse = ticketController.payTicket(new PayTicketRequest(issuedTicketResponse.getId(), 4000.0));
        assertNotNull(payResponse);
        assertFalse(payResponse.isPaid());
        assertEquals(4000.0, payResponse.getAmountPaid());
        assertEquals(6000.0, payResponse.getBalance());
        assertTrue(payResponse.getMessage().contains("Partial payment"));
    }

    @Test
    public void testThatTicketControllerFailsPaymentWhenTicketDoesNotExist() {
        PayTicketResponse payResponse = ticketController.payTicket(999, 5000.0);
        assertNotNull(payResponse);
        assertFalse(payResponse.isPaid());
        assertTrue(payResponse.getMessage().contains("not found"));
    }

    @Test
    public void testThatTicketControllerFailsPaymentWhenAmountIsZeroOrNegative() {
        IssueTicketRequest request = new IssueTicketRequest(1, 1, "LAG-123-AA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketResponse issuedTicketResponse = ticketController.issueTicket(request);

        PayTicketResponse payResponse = ticketController.payTicket(issuedTicketResponse.getId(), -500.0);
        assertNotNull(payResponse);
        assertTrue(payResponse.getMessage().contains("Failed"));
    }

    @Test
    public void testThatTicketControllerViewsTicketByIdPlateAndDriverId() {
        IssueTicketRequest firstTicketRequest = new IssueTicketRequest(10, 1, "LAG-111", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketRequest secondTicketRequest = new IssueTicketRequest(10, 2, "LAG-111", ViolationType.ILLEGAL_PARKING, 10000.0, "Marina");
        IssueTicketResponse firstTicketResponse = ticketController.issueTicket(firstTicketRequest);
        IssueTicketResponse secondTicketResponse = ticketController.issueTicket(secondTicketRequest);

        TicketResponse foundById = ticketController.viewTicket(firstTicketResponse.getId());
        assertNotNull(foundById);
        assertEquals("LAG-111", foundById.getPlateNumber());

        ArrayList foundByPlate = ticketController.viewTicketsByPlateNumber("LAG-111");
        assertEquals(2, foundByPlate.size());

        ArrayList foundByDriver = ticketController.viewTicketsByDriverId(10);
        assertEquals(2, foundByDriver.size());
    }

    @Test
    public void testThatTicketControllerViewsPaidAndUnpaidTickets() {
        IssueTicketRequest firstTicketRequest = new IssueTicketRequest(1, 1, "LAG-AAA", ViolationType.SPEEDING, 10000.0, "Ikeja");
        IssueTicketRequest secondTicketRequest = new IssueTicketRequest(2, 2, "LAG-BBB", ViolationType.RUNNING_RED_LIGHT, 15000.0, "Yaba");
        IssueTicketResponse firstTicketResponse = ticketController.issueTicket(firstTicketRequest);
        IssueTicketResponse secondTicketResponse = ticketController.issueTicket(secondTicketRequest);

        ticketController.payTicket(firstTicketResponse.getId(), 10000.0);

        ArrayList unpaidTickets = ticketController.viewUnpaidTickets();
        ArrayList paidTickets = ticketController.viewPaidTickets();

        assertEquals(1, unpaidTickets.size());
        assertEquals(1, paidTickets.size());
        assertEquals(secondTicketResponse.getId(), ((TicketResponse) unpaidTickets.get(0)).getId());
        assertEquals(firstTicketResponse.getId(), ((TicketResponse) paidTickets.get(0)).getId());
    }
}
