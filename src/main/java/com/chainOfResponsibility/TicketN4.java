package com.chainOfResponsibility;

public final class TicketN4 implements TicketLevel {
    private static TicketN4 instance;

    private TicketN4() {}

    public static TicketN4 getInstance() {
        if (instance == null) {
            instance = new TicketN4();
        }
        return instance;
    }
}
