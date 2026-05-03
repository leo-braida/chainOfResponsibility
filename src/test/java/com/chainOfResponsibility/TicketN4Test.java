package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketN4Test {

    @Test
    void getInstanceReturnsNonNull() {
        assertNotNull(TicketN4.getInstance());
    }

    @Test
    void getInstanceReturnsSameInstance() {
        TicketN4 instance1 = TicketN4.getInstance();
        TicketN4 instance2 = TicketN4.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    void getInstanceImplementsTicketLevel() {
        assertTrue(TicketN4.getInstance() instanceof TicketLevel);
    }
}
