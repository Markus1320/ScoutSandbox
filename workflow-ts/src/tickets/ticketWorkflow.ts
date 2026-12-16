import {pipe} from "../blocks/pipe";
import {validateInput} from "./blocks/validateInput";
import {assignTeam} from "./blocks/assignTeam";
import {notify} from "./blocks/notify";

const validateAndAssign = pipe(validateInput, assignTeam);
export const ticketWorkflow = pipe(validateAndAssign, notify);