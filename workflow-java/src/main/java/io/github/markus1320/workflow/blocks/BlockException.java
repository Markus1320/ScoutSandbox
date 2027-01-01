package io.github.markus1320.workflow.blocks;

public class BlockException extends RuntimeException{
    String blockName;

    public BlockException(String blockName, Exception e) {
        super(e.getMessage(), e);
        this.blockName = blockName;
    }

    public String getBlockName() {
        return this.blockName;
    }
}
