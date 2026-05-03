package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketTest {

    @Test
    void constructorSetsLevelAndStatusOnly() {
        TicketLevel level = TicketN1.getInstance();
        Ticket ticket = new Ticket(level);
        assertEquals(level, ticket.getLevel());
        assertEquals("opened", ticket.getStatus());
        assertNull(ticket.getName());
        assertNull(ticket.getDescription());
    }

    @Test
    void setNameAndGetName() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        ticket.setName("Test Ticket");
        assertEquals("Test Ticket", ticket.getName());
    }

    @Test
    void setDescriptionAndGetDescription() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        ticket.setDescription("Test description");
        assertEquals("Test description", ticket.getDescription());
    }

    @Test
    void setLevelAndGetLevel() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        ticket.setLevel(TicketN2.getInstance());
        assertEquals(TicketN2.getInstance(), ticket.getLevel());
    }

    @Test
    void setStatusOpenedUpdatesStatus() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        ticket.setStatus("attended");
        assertTrue(ticket.setStatus("opened"));
        assertEquals("opened", ticket.getStatus());
    }

    @Test
    void setStatusAttendedUpdatesStatus() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        assertTrue(ticket.setStatus("attended"));
        assertEquals("attended", ticket.getStatus());
    }

    @Test
    void setStatusClosedUpdatesStatus() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        assertTrue(ticket.setStatus("closed"));
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void setStatusInvalidDoesNotUpdateStatus() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        assertFalse(ticket.setStatus("invalid"));
        assertEquals("opened", ticket.getStatus());
    }

    @Test
    void getStatusReflectsLastValidSetStatus() {
        Ticket ticket = new Ticket(TicketN1.getInstance());
        ticket.setStatus("attended");
        ticket.setStatus("closed");
        ticket.setStatus("invalid");
        assertEquals("closed", ticket.getStatus());
    }
}
