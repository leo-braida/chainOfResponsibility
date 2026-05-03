package com.chainOfResponsibility;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChainIntegrationTest {

    private CallCenterWorker callCenterWorker;
    private TechSupportWorker techSupportWorker;
    private LeadSupportWorker leadSupportWorker;

    @BeforeEach
    void setUp() {
        leadSupportWorker = new LeadSupportWorker(null);
        techSupportWorker = new TechSupportWorker(leadSupportWorker);
        callCenterWorker = new CallCenterWorker(techSupportWorker);
    }

    @Test
    void n1TicketHandledByCallCenterWorker() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        String result = callCenterWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Call Center Worker", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n2TicketForwardedToTechSupportWorker() {
        Ticket ticket = new Ticket(TicketN2.getInstance());
        String result = callCenterWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Tech Support", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n3TicketForwardedToLeadSupportWorker() {
        Ticket ticket = new Ticket(TicketN3.getInstance());
        String result = callCenterWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Lead Support", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n4TicketForwardedToLeadSupportWorker() {
        Ticket ticket = new Ticket(TicketN4.getInstance());
        String result = callCenterWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Lead Support", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n2TicketHandledDirectlyByTechSupportWorker() {
        Ticket ticket = new Ticket(TicketN2.getInstance());
        String result = techSupportWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Tech Support", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n3TicketHandledDirectlyByLeadSupportWorker() {
        Ticket ticket = new Ticket(TicketN3.getInstance());
        String result = leadSupportWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Lead Support", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n4TicketHandledDirectlyByLeadSupportWorker() {
        Ticket ticket = new Ticket(TicketN4.getInstance());
        String result = leadSupportWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Lead Support", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void n1TicketNotAssignedWhenLeadSupportWorkerIsStartOfChain() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        String result = leadSupportWorker.attendTicket(ticket);

        assertEquals("Ticket not assigned", result);
        assertEquals("opened", ticket.getStatus());
    }

    @Test
    void n1TicketNotAssignedWhenTechSupportWorkerIsStartOfChain() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        String result = techSupportWorker.attendTicket(ticket);

        assertEquals("Ticket not assigned", result);
        assertEquals("opened", ticket.getStatus());
    }

    @Test
    void n2TicketNotAssignedWhenLeadSupportWorkerIsStartOfChain() {
        Ticket ticket = new Ticket(TicketN2.getInstance());
        String result = leadSupportWorker.attendTicket(ticket);

        assertEquals("Ticket not assigned", result);
        assertEquals("opened", ticket.getStatus());
    }
}
