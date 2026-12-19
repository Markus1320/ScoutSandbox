import type {Block} from "./block";
import {toErrorMessage} from "./error";

export type Result<T> =
    | {ok: true, value: T}
    | {ok: false, error: string, blockName: string};

export async function runSafe<I, O>(block: Block<I, O>, input: I): Promise<Result<O>> {
    try {
        const value = await block.run(input);
        return {ok: true, value: value};
    } catch (error) {
        return {ok: false, error: toErrorMessage(error), blockName: block.name};
    }
}
