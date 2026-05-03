package com.chainOfResponsibility;

public final class TicketN2 implements TicketLevel {
    private static TicketN2 instance;

    private TicketN2() {}

    public static TicketN2 getInstance() {
        if (instance == null) {
            instance = new TicketN2();
        }
        return instance;
    }
}
