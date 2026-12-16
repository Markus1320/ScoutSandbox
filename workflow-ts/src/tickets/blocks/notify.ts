import type {Block} from "../../blocks/block";
import type {AssignedTicket} from "../ticket.types";

export const notify: Block<AssignedTicket, AssignedTicket> = {
    name: 'notify',
    async run(input: AssignedTicket): Promise<AssignedTicket> {
        await new Promise(resolve => setTimeout(resolve, 100));
        console.log(`Notified ${input.team} about ${input.title}`);
        return input;
    },
};