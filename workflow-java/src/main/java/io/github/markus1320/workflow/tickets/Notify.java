package io.github.markus1320.workflow.tickets;

import io.github.markus1320.workflow.blocks.Block;

public class Notify implements Block<AssignedTicket, AssignedTicket> {
    @Override
    public String name() {
        return "notify";
    }

    @Override
    public AssignedTicket run(AssignedTicket ticket) throws Exception {
        System.out.println("Notified " + ticket.team() + " about: " + ticket.title());
        return ticket;
    }
}
