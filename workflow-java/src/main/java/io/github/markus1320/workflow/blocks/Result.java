package io.github.markus1320.workflow.blocks;

public sealed interface Result<T> {
    record Ok<T>(T value) implements Result<T> {}
    record Failure<T>(String blockName, String error) implements Result<T> {}

    static <I, O> Result<O> runSafe(Block<I, O> block, I input) {
        try {
            return new Ok<O>(block.run(input));
        } catch (Exception e) {
            return new Failure<O>(block.name(), e.toString());
        }
    }
}
