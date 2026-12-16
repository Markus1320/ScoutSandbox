import type {Block} from "./block";

export function pipe<A, B, C>(first: Block<A, B>, second: Block<B, C>): Block<A, C> {
    return {
        name: `${first.name}> -> ${second.name}`,
        async run(input: A): Promise<C> {
            const intermediate: B = await first.run(input);
            return await second.run(intermediate);
        },
    };
}