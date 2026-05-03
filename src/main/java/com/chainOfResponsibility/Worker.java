package com.chainOfResponsibility;

import java.util.ArrayList;

public abstract class Worker {
    private ArrayList<TicketLevel> ticketLevels;
    private Worker superior;

    public Worker(Worker superior) {
        this.superior = superior;
    }

    public void setTicketLevels(ArrayList<TicketLevel> levels) {
        this.ticketLevels = levels;
    }

    public ArrayList<TicketLevel> getTicketLevels() {
        return ticketLevels;
    }

    public void setSuperior(Worker superior) {
        this.superior = superior;
    }

    public Worker getSuperior() {
        return superior;
    }

    public abstract String getJobPosition();

    public String attendTicket(Ticket ticket) {
        if (ticketLevels != null && ticketLevels.contains(ticket.getLevel())) {
            ticket.setStatus("closed");
            return "Ticket closed by: " + getJobPosition();
        }
        if (superior != null) {
            return superior.attendTicket(ticket);
        }
        return "Ticket not assigned";
    }
}
