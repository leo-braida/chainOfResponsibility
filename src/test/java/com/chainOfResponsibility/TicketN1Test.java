package com.chainOfResponsibility;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicketN1Test {

    @Test
    void getInstanceReturnsNonNull() {
        assertNotNull(TicketN1.getInstance());
    }

    @Test
    void getInstanceReturnsSameInstance() {
        TicketN1 instance1 = TicketN1.getInstance();
        TicketN1 instance2 = TicketN1.getInstance();
        assertSame(instance1, instance2);
    }

    @Test
    void getInstanceImplementsTicketLevel() {
        assertTrue(TicketN1.getInstance() instanceof TicketLevel);
    }
}
