package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketN3Test {

    @Test
    void getInstanceReturnsNonNull() {
        assertNotNull(TicketN3.getInstance());
    }

    @Test
    void getInstanceReturnsSameInstance() {
        TicketN3 instance1 = TicketN3.getInstance();
        TicketN3 instance2 = TicketN3.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    void getInstanceImplementsTicketLevel() {
        assertTrue(TicketN3.getInstance() instanceof TicketLevel);
    }
}
