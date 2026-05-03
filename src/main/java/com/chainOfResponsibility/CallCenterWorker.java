package com.chainOfResponsibility;

import java.util.ArrayList;

public class CallCenterWorker extends Worker {

    public CallCenterWorker(Worker superior) {
        super(superior);
        ArrayList<TicketLevel> levels = new ArrayList<>();
        levels.add(TicketN1.getInstance());
        setTicketLevels(levels);
    }

    @Override
    public String getJobPosition() {
        return "Call Center Worker";
    }
}
