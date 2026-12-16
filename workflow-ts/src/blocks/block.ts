export interface Block<I, O> {
    name: string;
    run: (input: I) => Promise<O>;
}