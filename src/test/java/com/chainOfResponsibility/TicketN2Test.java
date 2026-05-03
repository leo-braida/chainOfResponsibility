package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketN2Test {

    @Test
    void getInstanceReturnsNonNull() {
        assertNotNull(TicketN2.getInstance());
    }

    @Test
    void getInstanceReturnsSameInstance() {
        TicketN2 instance1 = TicketN2.getInstance();
        TicketN2 instance2 = TicketN2.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    void getInstanceImplementsTicketLevel() {
        assertTrue(TicketN2.getInstance() instanceof TicketLevel);
    }
}
