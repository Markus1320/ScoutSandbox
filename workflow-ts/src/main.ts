import type {RawTicketInput, AssignedTicket} from "./tickets/ticket.types";
import {ticketWorkflow} from "./tickets/ticketWorkflow";

async function main() {

    const validExampleInput: RawTicketInput = {
        title: " Login Broken ",
        priority: "4",
        email: "Anna@example.com"
    };

    console.log(validExampleInput);

    try {
        const validExampleOutput: AssignedTicket = await ticketWorkflow.run(validExampleInput);
        console.log(validExampleOutput);
    } catch (error) {
        console.error(error instanceof Error ? error.message : error);
    }

    const invalidExampleInput: RawTicketInput = {
        title: " Login Broken ",
        priority: "9",
        email: "Anna@example.com"
    };

    console.log(invalidExampleInput);

    try {
        const invalidExampleOutput: AssignedTicket = await ticketWorkflow.run(invalidExampleInput);
        console.log(invalidExampleOutput);
    } catch (error) {
        console.error(error instanceof Error ? error.message : error);
    }

}

main();
