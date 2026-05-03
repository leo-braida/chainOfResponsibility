package com.chainOfResponsibility;

import java.util.ArrayList;

public class LeadSupportWorker extends Worker {

    public LeadSupportWorker(Worker superior) {
        super(superior);
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN3.getInstance());
        levels.add(TicketN4.getInstance());
        setTicketLevels(levels);
    }

    @Override
    public String getJobPosition() {
        return "Lead Support";
    }
}
