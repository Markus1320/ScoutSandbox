package io.github.markus1320.workflow.blocks;

public class ParseNumberBlock implements Block<String, Integer> {
    @Override
    public String name() {
        return "parse number";
    }

    @Override
    public Integer run(String input) throws Exception {
        return Integer.parseInt(input);
    }
}
