package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CallCenterWorkerTest {

    @Test
    void getJobPositionReturnsCallCenterWorker() {
        Worker worker = new CallCenterWorker(null);
        assertEquals("Call Center Worker", worker.getJobPosition());
    }

    @Test
    void ticketLevelsContainsOnlyTicketN1() {
        CallCenterWorker worker = new CallCenterWorker(null);
        ArrayList<TicketLevel> level = new ArrayList<>();
        level.add(TicketN1.getInstance());
        assertEquals(level, worker.getTicketLevels());
    }

    @Test
    void constructorAcceptsNullSuperior() {
        CallCenterWorker worker = new CallCenterWorker(null);
        assertNull(worker.getSuperior());
    }

    @Test
    void constructorAcceptsNonNullSuperior() {
        Worker superior = new TestWorker(null);
        CallCenterWorker worker = new CallCenterWorker(superior);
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
