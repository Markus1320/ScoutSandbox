package io.github.markus1320.workflow.blocks;

public interface Block<I, O> {
    String name();
    O run(I input) throws Exception;

    default <C> Block<I, C> then(Block<O, C> next) {
        Block<I, O> first = this;

        return new Block<I, C>() {
            @Override
            public String name() {
                return first.name() + "->" + next.name();
            }

            @Override
            public C run(I input) throws Exception {
                return next.run(first.run(input));
            }
        };
    }
}
