package tickets;

import io.github.markus1320.workflow.blocks.Block;
import io.github.markus1320.workflow.blocks.Result;
import io.github.markus1320.workflow.tickets.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ValidateTest {

    @Test
    public void rejectsInvalidPriority() {
        RawTicket rawTicket = new RawTicket("title", "7", "email");

        Block<RawTicket, TicketDraft> validate = new Validate();
        Block<TicketDraft, AssignedTicket> assignTeam = new AssignTeam(3);
        Block<AssignedTicket, AssignedTicket> notify = new Notify();
        Block<RawTicket, AssignedTicket> workflow = validate.then(assignTeam).then(notify);

        Result<AssignedTicket> result = Result.runSafe(workflow, rawTicket);

        Result.Failure<?> failure = assertInstanceOf(Result.Failure.class, result);
        assertEquals("validate", failure.blockName());
    }

}
