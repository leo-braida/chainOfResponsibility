package com.chainOfResponsibility;

public final class TicketN1 implements TicketLevel {
    private static TicketN1 instance;

    private TicketN1() {}

    public static TicketN1 getInstance() {
        if (instance == null) {
            instance = new TicketN1();
        }
        return instance;
    }
}
