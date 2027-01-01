package tickets;

import io.github.markus1320.workflow.blocks.Block;
import io.github.markus1320.workflow.tickets.AssignTeam;
import io.github.markus1320.workflow.tickets.AssignedTicket;
import io.github.markus1320.workflow.tickets.Team;
import io.github.markus1320.workflow.tickets.TicketDraft;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AssignTeamTest {

    @Test
    public void assignsCorrectTeam() throws Exception {
        TicketDraft ticketDraft = new TicketDraft("title", 5, "email");
        Block<TicketDraft, AssignedTicket> assignTeamBlock = new AssignTeam(3);

        AssignedTicket result = assignTeamBlock.run(ticketDraft);

        assertEquals(Team.ESCALATION, result.team());
    }
}
