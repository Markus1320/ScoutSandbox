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
                O intermediate = runStep(first, input);
                return runStep(next, intermediate);
            }
        };
    }

    static <I, O> O runStep(Block<I, O> block, I input) throws BlockException {
        try {
            return block.run(input);
        } catch (BlockException e) {
            throw e;                                   // already has a name
        } catch (Exception e) {
            throw new BlockException(block.name(), e); // e is the cause
        }
    }

}
