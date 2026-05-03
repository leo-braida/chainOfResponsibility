package com.chainOfResponsibility;

public final class TicketN3 implements TicketLevel {
    private static TicketN3 instance;

    private TicketN3() {}

    public static TicketN3 getInstance() {
        if (instance == null) {
            instance = new TicketN3();
        }
        return instance;
    }
}
