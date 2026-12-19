import type {Block} from "./block";

export function withRetry<I, O>(block: Block<I, O>, attempts: number): Block<I, O> {
    if (attempts < 1) {
        throw new Error(`attempts must be at least 1, was ${attempts}`);
    }

    return {
        name: block.name + ` (retry x${attempts})`,
        async run(input: I) {
            let lastError: unknown;

            for(let attempt=1; attempt <= attempts; attempt++) {
                try {
                    return await block.run(input);
                } catch (error) {
                    lastError = error;
                    console.log(`${block.name}: attempt ${attempt} of ${attempts} failed.`)
                }
            }

            throw lastError;
        },
    };
}