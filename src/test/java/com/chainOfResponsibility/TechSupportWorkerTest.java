package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TechSupportWorkerTest {

    @Test
    void getJobPositionReturnsTechSupport() {
        Worker worker = new TechSupportWorker(null);
        assertEquals("Tech Support", worker.getJobPosition());
    }

    @Test
    void ticketLevelsContainsOnlyTicketN2() {
        TechSupportWorker worker = new TechSupportWorker(null);
        ArrayList<TicketLevel> level = new ArrayList<>();
        level.add(TicketN2.getInstance());
        assertEquals(level, worker.getTicketLevels());
    }

    @Test
    void constructorAcceptsNullSuperior() {
        TechSupportWorker worker = new TechSupportWorker(null);
        assertNull(worker.getSuperior());
    }

    @Test
    void constructorAcceptsNonNullSuperior() {
        Worker superior = new TestWorker(null);
        TechSupportWorker worker = new TechSupportWorker(superior);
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
