package io.github.markus1320.workflow.blocks;

public class FlakyBlock implements Block<Integer, String>{
    private int iterations = 1;

    @Override
    public String name() {
        return "flaky";
    }

    @Override
    public String run(Integer input) throws Exception {
        if (this.iterations >= input) {
            this.iterations = 1;
            return "Flaky Block succeded";
        }
        this.iterations ++;
        throw new BlockException(this.name(), new Exception());
    }
}
