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

    default Block<I, O> withRetry(int attempts) {
        if(attempts < 1) {
            throw new IllegalArgumentException("attempts must be at least one");
        }

        Block<I, O> original = this;

        return new Block<I, O>() {
            @Override
            public String name() {
                return original.name();
            }

            @Override
            public O run(I input) throws Exception {
                Exception error = new Exception();

                for(int i = 0; i < attempts; i++) {
                    try {
                        return original.run(input);
                    } catch (Exception e) {
                        error = e;
                    }
                }

                throw new BlockException(original.name(), error);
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
