package io.github.markus1320.workflow.tickets;

import io.github.markus1320.workflow.blocks.Block;
import io.github.markus1320.workflow.blocks.BlockException;

public class Validate implements Block<RawTicket, TicketDraft> {

    @Override
    public String name() {
        return "validate";
    }

    @Override
    public TicketDraft run(RawTicket ticket) throws Exception {
        String title = ticket.title().trim();
        if (title.isEmpty()) {
            throw new BlockException(this.name(), new IllegalArgumentException("Title is empty."));
        }

        int priority = Integer.parseInt(ticket.priority());
        if(priority < 1 || priority > 5) {
            throw new BlockException(this.name(), new IllegalArgumentException("Invalid priority: " + priority));
        }

        String email = ticket.email();

        return new TicketDraft(title, priority, email);
    }
}
