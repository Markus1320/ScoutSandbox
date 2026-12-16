import type {Block} from "../../blocks/block";
import type {Priority, TicketDraft, Team, AssignedTicket} from "../ticket.types";

export const assignTeam: Block<TicketDraft, AssignedTicket> = {
    name: 'assignTeam',
    async run(input: TicketDraft): Promise<AssignedTicket> {
        return {
            title: input.title,
            priority: input.priority,
            email: input.email,
            team: decideTeam(input.priority),
        }
    },
};

function decideTeam(input: Priority): Team {
    if(input >= 4) {
        return "escalation";
    }

    return "supported";
}