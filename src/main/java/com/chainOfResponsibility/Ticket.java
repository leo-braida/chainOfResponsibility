package com.chainOfResponsibility;

import java.util.ArrayList;

public class Ticket {
    private TicketLevel level;
    private String name;
    private String description;
    private String status;

    public Ticket(TicketLevel level) {
        this.level = level;
        this.status = "opened";
    }

    public void setLevel(TicketLevel level) {
        this.level = level;
    }

    public TicketLevel getLevel() {
        return level;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean setStatus(String status) {
        if ("opened".equals(status) || "attended".equals(status) || "closed".equals(status)) {
            this.status = status;
            return true;
        }
        return false;
    }

    public String getStatus() {
        return status;
    }
}
