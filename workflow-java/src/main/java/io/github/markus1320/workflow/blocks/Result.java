package io.github.markus1320.workflow.blocks;
import static io.github.markus1320.workflow.blocks.Block.runStep;

public sealed interface Result<T> {
    record Ok<T>(T value) implements Result<T> {}
    record Failure<T>(String blockName, String error) implements Result<T> {}

    static <I, O> Result<O> runSafe(Block<I, O> block, I input) {
        try {
            return new Ok<O>(runStep(block, input));
        } catch (BlockException e) {
            return new Failure<O>(e.getBlockName(), e.getMessage());
        }
    }
}
