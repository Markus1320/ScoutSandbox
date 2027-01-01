package io.github.markus1320.workflow.blocks;

public class Main {

    public static void main(String[] args) {
        Block<String, String> trim = new TrimBlock();
        Block<String, Integer> parse = new ParseNumberBlock();
        Block<String, Integer> workflow = trim.then(parse);

        Result<Integer> numberOutput = Result.runSafe(workflow, " 42 ");
        Result<Integer> letterOutput = Result.runSafe(workflow, "abc ");

        printOutput(numberOutput);
        printOutput(letterOutput);

    }

    public static <T> void printOutput(Result<T> result) {
        String output = switch (result) {
            case Result.Ok<T> r -> r.value().toString();
            case Result.Failure<T> r -> "Block " + r.blockName() + " failed: " + r.error();
        };
        System.out.println(output + "\n");
    }
}
