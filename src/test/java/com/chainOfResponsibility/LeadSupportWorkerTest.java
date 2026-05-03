package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LeadSupportWorkerTest {

    @Test
    void getJobPositionReturnsLeadSupport() {
        Worker worker = new LeadSupportWorker(null);
        assertEquals("Lead Support", worker.getJobPosition());
    }

    @Test
    void ticketLevelsContainsOnlyTicketN3AndN4() {
        LeadSupportWorker worker = new LeadSupportWorker(null);
        assertTrue(worker.getTicketLevels().contains(TicketN3.getInstance()));
        assertTrue(worker.getTicketLevels().contains(TicketN4.getInstance()));
        assertEquals(2, worker.getTicketLevels().size());
    }

    @Test
    void constructorAcceptsNullSuperior() {
        LeadSupportWorker worker = new LeadSupportWorker(null);
        assertNull(worker.getSuperior());
    }

    @Test
    void constructorAcceptsNonNullSuperior() {
        Worker superior = new TestWorker(null);
        LeadSupportWorker worker = new LeadSupportWorker(superior);
        assertEquals(superior, worker.getSuperior());
    }

    static class TestWorker extends Worker {
        TestWorker(Worker superior) {
            super(superior);
        }

        @Override
        public String getJobPosition() {
            return "Test Worker";
        }
    }
}
