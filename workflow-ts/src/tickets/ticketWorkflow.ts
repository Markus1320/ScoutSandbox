import type {Priority} from "./ticket.types";
import {pipe} from "../blocks/pipe";
import {validateInput} from "./blocks/validateInput";
import {createAssignTeam} from "./blocks/assignTeam";
import {notify} from "./blocks/notify";

export interface TicketWorkflowConfig {
    escalationThreshold: Priority;
}

export function createTicketWorkflow(config: TicketWorkflowConfig){
    const assignTeam = createAssignTeam(config);
    const validateAndAssign = pipe(validateInput, assignTeam);
    return pipe(validateAndAssign, notify);
}
