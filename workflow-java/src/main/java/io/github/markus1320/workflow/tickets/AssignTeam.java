package io.github.markus1320.workflow.tickets;

import io.github.markus1320.workflow.blocks.Block;

public class AssignTeam implements Block<TicketDraft, AssignedTicket> {
    int escalationThreshold;

    public AssignTeam(int escalationThreshold) {
        this.escalationThreshold = escalationThreshold;
    }

    @Override
    public String name() {
        return "assign team";
    }

    @Override
    public AssignedTicket run(TicketDraft ticket) throws Exception {
        Team team;

        if (ticket.priority() >= this.escalationThreshold) {
            team = Team.ESCALATION;
        } else {
            team = Team.SUPPORT;
        }

        return new AssignedTicket(ticket.title(), ticket.priority(), ticket.email(), team);
    }
}
