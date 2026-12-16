export type Priority = 1 | 2 | 3 | 4 | 5;

export interface RawTicketInput {
    title: string;
    priority: string;
    email: string;
}

export interface TicketDraft {
    title: string;
    priority: Priority;
    email: string;
}

export type Team = "supported" | "escalation";
export type AssignedTicket = TicketDraft & { team: Team };