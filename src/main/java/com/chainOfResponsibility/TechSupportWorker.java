package com.chainOfResponsibility;

import java.util.ArrayList;

public class TechSupportWorker extends Worker {

    public TechSupportWorker(Worker superior) {
        super(superior);
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN2.getInstance());
        setTicketLevels(levels);
    }

    @Override
    public String getJobPosition() {
        return "Tech Support";
    }
}
