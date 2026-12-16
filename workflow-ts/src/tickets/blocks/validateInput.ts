import type {Block} from "../../blocks/block";
import type {Priority, RawTicketInput, TicketDraft} from "../ticket.types";
import {isPriority} from "../priority";

export const validateInput: Block<RawTicketInput, TicketDraft> = {
    name: 'validateInput',
    async run(input: RawTicketInput): Promise<TicketDraft> {
        return {
            title: parseTitle(input.title),
            priority: parsePriority(input.priority),
            email: parseEmail(input.email),
        };
    },
};

function parseTitle(inputTitle: string): string {
    const title: string = inputTitle.trim();

    if(title.length === 0) {
        throw new Error('Title is empty');
    }

    return title;
}

function parsePriority(inputPriority: string): Priority {
    const priority: number = Number(inputPriority);

    if (!isPriority(priority)) {
        throw new Error(`Invalid priority: ${inputPriority}`);
    }

    return priority;
}

function parseEmail(inputEmail: string): string {
    const email: string = inputEmail.trim().toLowerCase();

    if (!email.includes('@')) {
        throw new Error(`Invalid email: ${email}`);
    }

    return email;
}