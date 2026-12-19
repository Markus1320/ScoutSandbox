import type {Block} from "../../blocks/block";
import type {Priority, TicketDraft, Team, AssignedTicket} from "../ticket.types";

export function createAssignTeam(config: {escalationThreshold: Priority}): Block<TicketDraft, AssignedTicket> {
    return {
        name: 'assignTeam',
        async run(input: TicketDraft): Promise<AssignedTicket> {
            return {
                ... input,
                team: input.priority < config.escalationThreshold ? "support" : "escalation",
            }
        }
    }
}
