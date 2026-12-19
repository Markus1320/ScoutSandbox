import type {Block} from "./blocks/block";
import {runSafe} from "./blocks/result";
import type {AssignedTicket, RawTicketInput} from "./tickets/ticket.types";
import {createTicketWorkflow} from "./tickets/ticketWorkflow";
import {createTicketInCrm} from "./tickets/blocks/createTicketInCrm";
import {withRetry} from "./blocks/retry";

async function main() {

    const strictWorkflow = createTicketWorkflow({escalationThreshold: 3})
    const defaultWorkflow = createTicketWorkflow({escalationThreshold: 4})

    const validExampleInput = {
        title: " Login Broken ",
        priority: "3",
        email: "Anna@example.com"
    };
    const invalidExampleInput = {
        title: " Login Broken ",
        priority: "9",
        email: "Anna@example.com"
    };

    await runTicketExample(validExampleInput, strictWorkflow);
    await runTicketExample(validExampleInput, defaultWorkflow);

    await runTicketExample(invalidExampleInput, strictWorkflow);

    const retryFlakyBlock = withRetry(createTicketInCrm, 3);
    console.log(await retryFlakyBlock.run("Success"));
}

async function runTicketExample(input: RawTicketInput, ticketWorkflow: Block<RawTicketInput, AssignedTicket>): Promise<void> {
    console.log("Input:")
    console.log(input)

    console.log("Output:")
    const result = await runSafe(ticketWorkflow, input);
    if(result.ok) {
        console.log(result.value)
    } else {
        console.error(`Block <${result.blockName}> failed: ${result.error}`);
    }
}

main();
