import type {Priority} from "./ticket.types";

export function isPriority(n: number): n is Priority {
    return Number.isInteger(n) && n >= 1 && n <= 5;
}