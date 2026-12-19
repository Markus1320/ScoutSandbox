// Purely for Testing the retry wrapper

import type {Block} from "../../blocks/block";

let crmCallCount = 0

export const createTicketInCrm: Block<string, string> = {
    name: "flakyBlock",
    async run(input: string): Promise<string> {
        crmCallCount++;
        if (crmCallCount >= 3) {
            return input;
        } else {
            throw new Error(`counter below 3: ${crmCallCount}`);
        }
    }
}