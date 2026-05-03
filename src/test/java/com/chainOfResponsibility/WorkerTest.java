package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class WorkerTest {

    private Worker concreteWorker;

    @BeforeEach
    void setUp() {
        concreteWorker = new ConcreteTestWorker(null);
    }

    @Test
    void constructorWithNullSuperior() {
        Worker worker = new ConcreteTestWorker(null);
        assertNull(worker.getSuperior());
        assertNull(worker.getTicketLevels());
    }

    @Test
    void constructorWithNonNullSuperior() {
        Worker superior = new ConcreteTestWorker(null);
        Worker worker = new ConcreteTestWorker(superior);
        assertEquals(superior, worker.getSuperior());
        assertNull(worker.getTicketLevels());
    }

    @Test
    void setSuperiorAndGetSuperior() {
        Worker superior = new ConcreteTestWorker(null);
        Worker worker = new ConcreteTestWorker(null);
        worker.setSuperior(superior);
        assertEquals(superior, worker.getSuperior());
    }

    @Test
    void setTicketLevelsAndGetTicketLevels() {
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN1.getInstance());
        Worker worker = new ConcreteTestWorker(null);
        worker.setTicketLevels(levels);
        assertEquals(levels, worker.getTicketLevels());
    }

    @Test
    void getJobPositionReturnsConcreteValue() {
        Worker worker = new ConcreteTestWorker(null);
        assertEquals("Test Worker", worker.getJobPosition());
    }

    @Test
    void attendTicketWhenLevelMatches() {
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN1.getInstance());
        concreteWorker.setTicketLevels(levels);

        Ticket ticket = new Ticket(TicketN1.getInstance());
        String result = concreteWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Test Worker", result);
        assertEquals("closed", ticket.getStatus());
    }

    @Test
    void attendTicketWhenLevelDoesNotMatchAndSuperiorExistsForwardsToSuperior() {
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN1.getInstance());
        Worker superior = new ConcreteTestWorker(null);
        ArrayList<TicketLevel> superiorLevels = new ArrayList<>();
        superiorLevels.add(TicketN2.getInstance());
        superior.setTicketLevels(superiorLevels);

        concreteWorker.setTicketLevels(levels);
        concreteWorker.setSuperior(superior);

        Ticket ticket = new Ticket(TicketN2.getInstance());
        String result = concreteWorker.attendTicket(ticket);

        assertEquals("Ticket closed by: Test Worker", result);
    }

    @Test
    void attendTicketWhenLevelDoesNotMatchAndNoSuperiorReturnsNotAssigned() {
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN1.getInstance());
        concreteWorker.setTicketLevels(levels);

        Ticket ticket = new Ticket(TicketN2.getInstance());
        String result = concreteWorker.attendTicket(ticket);

        assertEquals("Ticket not assigned", result);
    }

    @Test
    void attendTicketWithNullTicketLevelsReturnsNotAssigned() {
        concreteWorker.setTicketLevels(null);

        Ticket ticket = new Ticket(TicketN1.getInstance());
        String result = concreteWorker.attendTicket(ticket);

        assertEquals("Ticket not assigned", result);
    }

    @Test
    void attendTicketWithEmptyTicketLevelsReturnsNotAssigned() {
        concreteWorker.setTicketLevels(new ArrayList<>());

        Ticket ticket = new Ticket(TicketN1.getInstance());
        String result = concreteWorker.attendTicket(ticket);

        assertEquals("Ticket not assigned", result);
    }

    static class ConcreteTestWorker extends Worker {
        ConcreteTestWorker(Worker superior) {
            super(superior);
        }

        @Override
        public String getJobPosition() {
            return "Test Worker";
        }
    }
}
