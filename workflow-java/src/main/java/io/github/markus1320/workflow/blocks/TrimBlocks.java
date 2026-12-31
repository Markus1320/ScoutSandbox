package io.github.markus1320.workflow.blocks;

public class TrimBlocks implements Block<String, String> {

    @Override
    public String name() {
        return "trim";
    }

    @Override
    public String run(String input) throws Exception {
        return input.trim();
    }
}
